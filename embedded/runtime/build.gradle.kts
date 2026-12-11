plugins {
    id("yokai.android.library")
    kotlin("android")
}

android {
    namespace = "yokai.embedded.runtime"
}

dependencies {
    implementation(projects.data)
    api(platform(libs.koin.bom))
    api(libs.koin.core)
}
