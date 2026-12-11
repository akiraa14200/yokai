plugins {
    id("yokai.android.library")
}

android {
    namespace = "eu.kanade.tachiyomi.embedded.host"
}

dependencies {
    api(libs.material)
    api(libs.conductor)
}
