plugins {
    kotlin("multiplatform") version "2.0.20" apply false
    kotlin("android") version "2.2.10" apply false
    kotlin("plugin.serialization") version "2.0.20" apply false
    id("com.android.application") version "9.4.1" apply false
    id("com.android.library") version "9.4.1" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.10" apply false
    id("co.touchlab.skie") version "0.10.16" apply false
}

tasks.register("clean", Delete::class) {
    delete(rootProject.layout.buildDirectory)
}
