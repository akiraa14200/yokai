plugins {
    id("yokai.android.library")
    kotlin("android")
}

android {
    namespace = "eu.kanade.tachiyomi.embedded.host"
}

dependencies {
    api(libs.material)
    api(libs.conductor)
}
