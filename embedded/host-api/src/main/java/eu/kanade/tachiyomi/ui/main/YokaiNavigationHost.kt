package eu.kanade.tachiyomi.ui.main

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup
import com.bluelinelabs.conductor.Conductor
import com.bluelinelabs.conductor.Controller
import com.bluelinelabs.conductor.Router
import com.bluelinelabs.conductor.RouterTransaction
import com.bluelinelabs.conductor.changehandler.FadeChangeHandler

/**
 * Owns Yōkai's Conductor router independently of MainActivity.
 *
 * This host lives in the embeddable host API module so an embedding application
 * can attach and control the real Yōkai controllers without depending on the
 * standalone Yōkai application module.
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
        router.setRoot(transaction(controller).tag(tabId.toString()))
    }

    fun push(controller: Controller) {
        router.pushController(transaction(controller))
    }

    fun pop(): Boolean = router.popCurrentController()

    fun popToRoot(): Boolean = router.popToRoot()

    fun handleBack(): Boolean = router.handleBack()

    private fun transaction(controller: Controller): RouterTransaction =
        RouterTransaction.with(controller)
            .pushChangeHandler(FadeChangeHandler())
            .popChangeHandler(FadeChangeHandler())
}
