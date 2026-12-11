package eu.kanade.tachiyomi.ui.main

import android.view.View
import com.google.android.material.snackbar.Snackbar

/**
 * Host contract shared by Yōkai's controllers and an embedding application.
 * Kept in a standalone Android library so hosts do not depend on Yōkai's app module.
 */
interface YokaiControllerHost {
    var searchTitle: String?
    val yokaiHingeGapSize: Int get() = 0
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
