plugins {
    alias(libs.plugins.tidal.android.library)
    alias(libs.plugins.metro)
}

android {
    namespace = "com.tidal.sdk.player"

    sourceSets {
        getByName("androidTest")
            .java
            .srcDirs("events/src/androidTest/kotlin", "events/src/testext/kotlin")
    }
}

dependencies {
    api(project(":player:common"))
    api(project(":player:playback-engine"))
    api(project(":player:events"))
    api(libs.okhttp.okhttp)
    api(libs.tidal.sdk.auth)
    api(libs.tidal.sdk.eventproducer)

    implementation(project(":player:common-android"))
    implementation(libs.kotlinxCoroutinesCore)
    implementation(libs.okhttp.loggingInterceptor)
    implementation(libs.gson)
    implementation(project(":player:streaming-privileges"))

    testImplementation(libs.test.assertk)
    testImplementation(libs.test.junit5Params)
    testImplementation(project(":player:testutil"))
    testImplementation(libs.test.mockito.kotlin)
    testImplementation(libs.okhttp.mockwebserver)

    androidTestImplementation(libs.test.assertk)
    androidTestImplementation(libs.test.androidx.junit)
    androidTestImplementation(libs.test.androidx.espresso.core)
    androidTestImplementation(libs.okhttp.mockwebserver)
    androidTestImplementation(project(":player:testutil"))
    androidTestImplementation(libs.test.mockito.kotlin)
    androidTestImplementation(libs.test.mockito.android)
    androidTestImplementation(libs.kotlinx.coroutines.test)
}
