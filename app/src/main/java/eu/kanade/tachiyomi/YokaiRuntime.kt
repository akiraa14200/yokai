package eu.kanade.tachiyomi

import android.app.Application
import yokai.core.di.appModule
import yokai.core.di.domainModule
import yokai.core.di.initExpensiveComponents
import yokai.core.di.preferenceModule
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

        startKoin {
            modules(
                preferenceModule(application, isDevFlavor, isDebug),
                appModule(application, isDebug),
                domainModule(),
            )
        }
        initExpensiveComponents(application)
        initialized = true
    }
}
