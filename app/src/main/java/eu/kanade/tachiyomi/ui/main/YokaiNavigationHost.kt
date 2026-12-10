package eu.kanade.tachiyomi.ui.main

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup
import com.bluelinelabs.conductor.Conductor
import com.bluelinelabs.conductor.Controller
import com.bluelinelabs.conductor.Router
import eu.kanade.tachiyomi.util.view.withFadeInTransaction

/**
 * Owns Yōkai's Conductor router independently of MainActivity.
 *
 * This is the reusable navigation seam for an embedded host. The host supplies
 * its Activity, container and saved state; Yōkai controllers remain unchanged.
 */
class YokaiNavigationHost(
    activity: Activity,
    container: ViewGroup,
    savedInstanceState: Bundle?,
) {
    val router: Router = Conductor.attachRouter(activity, container, savedInstanceState)

    fun setRoot(controller: Controller, tabId: Int) {
        router.setRoot(controller.withFadeInTransaction().tag(tabId.toString()))
    }
}
