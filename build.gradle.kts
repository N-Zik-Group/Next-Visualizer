buildscript {
    if (project == rootProject) {
        dependencies {
            constraints {
                add("classpath", libs.tooling.bcprov)
                add("classpath", libs.tooling.bcpkix)
                add("classpath", libs.tooling.bcutil)
                add("classpath", libs.tooling.guava)
                add("classpath", libs.tooling.jose4j)
                add("classpath", libs.tooling.jdom)
                add("classpath", libs.commons.lang3)
            }
        }
    }
}

plugins {
    id("com.android.library")
    kotlin("android")
}

configure<com.android.build.api.dsl.LibraryExtension> {
    namespace = "app.n_zik.android.nextvisualizer"
    compileSdk = 37

    defaultConfig {
        minSdk = 24
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    compilerOptions.jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
}

dependencies {
    implementation(libs.math3)
    implementation(libs.timber)
}
