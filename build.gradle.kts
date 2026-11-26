// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose) apply false

    // New - Enable lib.plugins.ksp
    alias {libs.plugins.ksp} apply false
}