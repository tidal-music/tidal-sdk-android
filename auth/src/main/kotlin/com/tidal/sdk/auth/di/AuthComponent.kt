package com.tidal.sdk.auth.di

import android.content.Context
import com.tidal.sdk.auth.TidalAuth
import com.tidal.sdk.auth.model.AuthConfig
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import kotlinx.coroutines.sync.Mutex
import okhttp3.OkHttpClient

@DependencyGraph(
    AppScope::class,
    bindingContainers =
        [
            AuthModule::class,
            StorageModule::class,
            LoginModule::class,
            NetworkModule::class,
            CredentialsModule::class,
        ],
)
internal interface AuthComponent {

    fun inject(tidalAuth: TidalAuth)

    @DependencyGraph.Factory
    interface Factory {

        fun create(
            @Provides context: Context,
            @Provides config: AuthConfig,
            @Provides okHttpClientCustomizer: (OkHttpClient.Builder) -> Unit = {},
            @Provides mutex: Mutex = Mutex(),
        ): AuthComponent
    }
}
