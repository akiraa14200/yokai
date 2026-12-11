package eu.kanade.tachiyomi

import android.app.Application
import yokai.core.di.appModule
import yokai.core.di.domainModule
import yokai.core.di.initExpensiveComponents
import yokai.core.di.preferenceModule
import org.koin.core.context.GlobalContext
import org.koin.core.context.loadKoinModules
import org.koin.core.context.startKoin

/**
 * Owns Yōkai's process-wide dependency graph.
 *
 * Kept separate from [App] so an embedding application can initialize the
 * original Yōkai services without declaring Yōkai's Application subclass.
 */
object YokaiRuntime {
    @Volatile
    private var initialized = false

    @Synchronized
    fun initialize(
        application: Application,
        isDebug: Boolean = BuildConfig.DEBUG,
        isDevFlavor: Boolean = BuildConfig.FLAVOR == "dev",
    ) {
        if (initialized) return

        val yokaiModules = listOf(
            preferenceModule(application, isDevFlavor, isDebug),
            appModule(application, isDebug),
            domainModule(),
        )

        // A host may already own the process-wide Koin context. In that case,
        // add Yōkai's definitions to the existing context instead of attempting
        // to start a second global Koin instance.
        if (GlobalContext.getOrNull() == null) {
            startKoin {
                modules(yokaiModules)
            }
        } else {
            loadKoinModules(yokaiModules)
        }

        initExpensiveComponents(application)
        initialized = true
    }
}
