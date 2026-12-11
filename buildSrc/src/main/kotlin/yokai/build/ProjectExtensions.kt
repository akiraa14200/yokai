package yokai.build

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.accessors.dm.LibrariesForAndroidx
import org.gradle.accessors.dm.LibrariesForCompose
import org.gradle.accessors.dm.LibrariesForKotlinx
import org.gradle.accessors.dm.LibrariesForLibs
import org.gradle.api.Project
import org.gradle.api.tasks.testing.Test
import org.gradle.api.tasks.testing.logging.TestLogEvent
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.provideDelegate
import org.gradle.kotlin.dsl.the
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.compose.compiler.gradle.ComposeCompilerGradlePluginExtension
import org.jetbrains.kotlin.compose.compiler.gradle.ComposeFeatureFlag
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.io.File

val Project.androidx get() = the<LibrariesForAndroidx>()
val Project.compose get() = the<LibrariesForCompose>()
val Project.kotlinx get() = the<LibrariesForKotlinx>()
val Project.libs get() = the<LibrariesForLibs>()

val Project.generatedBuildDir: File get() = project.layout.buildDirectory.asFile.get().resolve("generated/yokai")

internal fun Project.configureAndroid(extension: ApplicationExtension) {
    extension.compileSdk = AndroidConfig.COMPILE_SDK
    extension.defaultConfig {
        minSdk = AndroidConfig.MIN_SDK
        ndk {
            version = AndroidConfig.NDK
        }
    }
    extension.compileOptions {
        sourceCompatibility = AndroidConfig.JavaVersion
        targetCompatibility = AndroidConfig.JavaVersion
        isCoreLibraryDesugaringEnabled = true
    }
    configureKotlinCompilation()
    dependencies {
        "coreLibraryDesugaring"(libs.desugar)
    }
}

internal fun Project.configureAndroid(extension: LibraryExtension) {
    extension.compileSdk = AndroidConfig.COMPILE_SDK
    extension.defaultConfig {
        minSdk = AndroidConfig.MIN_SDK
        ndk {
            version = AndroidConfig.NDK
        }
    }
    extension.compileOptions {
        sourceCompatibility = AndroidConfig.JavaVersion
        targetCompatibility = AndroidConfig.JavaVersion
        isCoreLibraryDesugaringEnabled = true
    }
    configureKotlinCompilation()
    dependencies {
        "coreLibraryDesugaring"(libs.desugar)
    }
}

private fun Project.configureKotlinCompilation() {
    tasks.withType<KotlinCompile>().configureEach {
        compilerOptions {
            jvmTarget.set(JvmTarget.fromTarget(AndroidConfig.JavaVersion.toString()))
        }
    }
}

internal fun Project.configureCompose(extension: ApplicationExtension) {
    configureComposeCompiler()
    extension.buildFeatures.compose = true
    dependencies {
        "implementation"(platform(compose.bom))
    }
}

internal fun Project.configureCompose(extension: LibraryExtension) {
    configureComposeCompiler()
    extension.buildFeatures.compose = true
    dependencies {
        "implementation"(platform(compose.bom))
    }
}

private fun Project.configureComposeCompiler() {
    pluginManager.apply(kotlinx.plugins.compose.compiler.get().pluginId)

    extensions.configure<ComposeCompilerGradlePluginExtension> {
        featureFlags.set(setOf(ComposeFeatureFlag.OptimizeNonSkippingGroups))

        val enableMetrics = project.providers.gradleProperty("enableComposeCompilerMetrics").orNull.toBoolean()
        val enableReports = project.providers.gradleProperty("enableComposeCompilerReports").orNull.toBoolean()

        val rootBuildDir = rootProject.layout.buildDirectory.asFile.get()
        val relativePath = projectDir.relativeTo(rootDir)

        if (enableMetrics) {
            rootBuildDir.resolve("compose-metrics").resolve(relativePath).let(metricsDestination::set)
        }

        if (enableReports) {
            rootBuildDir.resolve("compose-reports").resolve(relativePath).let(reportsDestination::set)
        }
    }
}

internal fun Project.configureTest() {
    tasks.withType<Test> {
        useJUnitPlatform()
        testLogging {
            events(TestLogEvent.PASSED, TestLogEvent.SKIPPED, TestLogEvent.FAILED)
        }
    }
}
