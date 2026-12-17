plugins {
    alias(libs.plugins.tidal.android.library)
    alias(libs.plugins.metro)
}

android { namespace = "com.tidal.sdk.player.streamingapi" }

dependencies {
    implementation(libs.androidx.annotations)

    implementation(libs.gson)
    implementation(libs.kotlinxCoroutinesCore)
    implementation(libs.okhttp.okhttp)
    implementation(libs.retrofit.converter.gson)
    api(libs.retrofit)
    implementation(project(":player:common"))
    api(project(":tidalapi"))

    testImplementation(libs.kotlin.reflect)
    testImplementation(libs.kotlinxCoroutinesCore)
    testImplementation(libs.test.assertk)
    testImplementation(libs.test.junit5Params)
    testImplementation(libs.test.mockito.kotlin)
    testImplementation(libs.okhttp.mockwebserver) {
        exclude(group = "com.squareup.okhttp3", module = "okhttp")
    }
    testImplementation(project(":player:testutil"))

    testRuntimeOnly(libs.test.junit5Engine)
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
