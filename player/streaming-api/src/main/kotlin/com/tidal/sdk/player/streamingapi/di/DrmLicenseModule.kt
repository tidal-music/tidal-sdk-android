package com.tidal.sdk.player.streamingapi.di

import com.tidal.sdk.player.streamingapi.drm.api.DrmLicenseService
import com.tidal.sdk.player.streamingapi.drm.repository.DrmLicenseRepository
import com.tidal.sdk.player.streamingapi.drm.repository.DrmLicenseRepositoryDefault
import com.tidal.sdk.player.streamingapi.playbackinfo.mapper.ApiErrorMapper
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.Provides

@BindingContainer
internal object DrmLicenseModule {

    @Provides
    fun provideDrmLicenseRepository(
        drmLicenseService: DrmLicenseService,
        apiErrorMapperLazy: Lazy<ApiErrorMapper>,
    ): DrmLicenseRepository {
        return DrmLicenseRepositoryDefault(drmLicenseService, apiErrorMapperLazy)
    }
}
