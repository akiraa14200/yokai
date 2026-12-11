package eu.kanade.tachiyomi.ui.main

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup
import com.bluelinelabs.conductor.Conductor
import com.bluelinelabs.conductor.Controller
import com.bluelinelabs.conductor.Router
import eu.kanade.tachiyomi.util.view.withFadeInTransaction
import eu.kanade.tachiyomi.util.view.withFadeTransaction

/**
 * Owns Yōkai's Conductor router independently of MainActivity.
 *
 * The embedding host supplies its Activity, container and saved state.
 * Yōkai controllers remain the real controllers used by the standalone app.
 */
class YokaiNavigationHost(
    activity: Activity,
    container: ViewGroup,
    savedInstanceState: Bundle?,
) {
    val router: Router = Conductor.attachRouter(activity, container, savedInstanceState)

    val canGoBack: Boolean
        get() = router.backstackSize > 1

    fun setRoot(controller: Controller, tabId: Int) {
        router.setRoot(controller.withFadeInTransaction().tag(tabId.toString()))
    }

    fun push(controller: Controller) {
        router.pushController(controller.withFadeTransaction())
    }

    fun pop(): Boolean = router.popCurrentController()

    fun popToRoot(): Boolean = router.popToRoot()

    fun handleBack(): Boolean = router.handleBack()
}
