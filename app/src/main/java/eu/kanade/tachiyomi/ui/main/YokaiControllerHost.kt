package eu.kanade.tachiyomi.ui.main

/**
 * Host contract used by Yōkai controllers when they need to update shared
 * navigation chrome. Embedding hosts can implement this without inheriting
 * from Yōkai's concrete MainActivity.
 */
interface YokaiControllerHost {
    var searchTitle: String?
}
