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

    fun setUndoSnackBar(snackBar: Snackbar?, extraViewToCheck: View? = null)

    fun setLegacyAppBarVisible(visible: Boolean)

    fun onYokaiContentReady() {}

    fun requestYokaiNotificationPermission() {}

    fun reEnableYokaiBackNavigation() {}

    fun setLibraryCategoriesExpanded(expanded: Boolean, mainRecycler: View) {}

    fun setBrowseExtensionsExpanded(expanded: Boolean) {}

    fun expandYokaiSearch() {}
}
