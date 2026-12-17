plugins {
    alias(libs.plugins.tidal.android.library)
    alias(libs.plugins.metro)
}

android {
    namespace = "com.tidal.sdk.player.playbackengine"

    sourceSets {
        getByName("androidTest").java.srcDirs("src/testext/kotlin")
        getByName("test").java.srcDirs("src/testext/kotlin")
    }
}

dependencies {
    compileOnly(libs.androidx.annotations)

    implementation(project(":player:common"))
    implementation(project(":player:common-android"))
    implementation(project(":player:events"))
    api(project(":player:streaming-api"))
    implementation(project(":player:streaming-privileges"))
    implementation(libs.gson)
    constraints {
        implementation(libs.guava) {
            because("media3 1.5.0 pulls in guava 33.3.1-android, affected by CVE-2026-102554")
        }
    }
    implementation(libs.kotlin.reflect)
    implementation(libs.kotlinxCoroutinesCore)
    implementation(libs.okhttp.loggingInterceptor)
    implementation(libs.okhttp.okhttp)
    api(libs.tidal.exoPlayer.core)
    implementation(libs.tidal.exoPlayer.dash)
    implementation(libs.tidal.exoPlayer.hls)
    implementation(libs.tidal.exoPlayer.extension.okhttp)

    testImplementation(libs.test.assertk)
    testImplementation(libs.test.mockito.kotlin)
    testImplementation(libs.test.junit5Params)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(project(":player:testutil"))

    androidTestRuntimeOnly(libs.test.mockito.android)
    androidTestImplementation(libs.test.mockito.kotlin)
    androidTestImplementation(libs.test.androidx.junit)
    androidTestImplementation(libs.test.androidx.espresso.core)
    androidTestImplementation(libs.test.assertk)
    androidTestImplementation(project(":player:testutil"))
}
