package yokai.embedded.runtime

import org.koin.core.context.GlobalContext
import org.koin.core.context.loadKoinModules
import org.koin.core.context.startKoin
import org.koin.core.module.Module

/**
 * Installs Yōkai's dependency definitions into the host process.
 *
 * The embedding app supplies the application-specific modules, so this
 * runtime module does not depend on Yōkai's standalone Application class
 * or its generated BuildConfig.
 */
object YokaiRuntime {
    @Volatile
    private var initialized = false

    @Synchronized
    fun initialize(
        definitions: List<Module>,
        afterInitialize: () -> Unit = {},
    ) {
        if (initialized) return

        if (GlobalContext.getOrNull() == null) {
            startKoin {
                modules(definitions)
            }
        } else {
            loadKoinModules(definitions)
        }

        afterInitialize()
        initialized = true
    }
}
