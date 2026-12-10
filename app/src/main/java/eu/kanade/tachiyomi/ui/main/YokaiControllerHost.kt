package eu.kanade.tachiyomi.ui.main

import android.view.View
import com.google.android.material.snackbar.Snackbar

/**
 * Host contract used by Yōkai controllers when they need to update shared
 * navigation chrome or display host-owned transient UI.
 *
 * Embedding hosts can implement this without inheriting from Yōkai's
 * concrete MainActivity.
 */
interface YokaiControllerHost {
    var searchTitle: String?

    /** Width of a folding-device hinge, or zero when no separating hinge is present. */
    val yokaiHingeGapSize: Int get() = 0

    /** Whether the host currently routes toolbar actions through Yōkai's search toolbar. */
    val isYokaiSearchToolbarActive: Boolean get() = false

    fun setUndoSnackBar(snackBar: Snackbar?, extraViewToCheck: View? = null)

    fun setLegacyAppBarVisible(visible: Boolean)

    fun onYokaiContentReady() {}

    fun requestYokaiNotificationPermission() {}

    fun reEnableYokaiBackNavigation() {}

    fun setLibraryCategoriesExpanded(expanded: Boolean, mainRecycler: View) {}

    fun setBrowseExtensionsExpanded(expanded: Boolean) {}

    fun expandYokaiSearch() {}

    fun setRecentsDownloadsExpanded(expanded: Boolean) {}

    fun showYokaiTabBar(show: Boolean, animate: Boolean = true) {}
}
