package com.tidal.sdk.auth

import com.tidal.sdk.auth.login.LoginRepository
import com.tidal.sdk.auth.model.DeviceAuthorizationResponse
import com.tidal.sdk.auth.model.LoginResponse
import com.tidal.sdk.auth.model.success
import com.tidal.sdk.auth.util.CapturedLogs
import com.tidal.sdk.util.makeCredentials
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test

class AuthTest {

    private val loginRepository = mockk<LoginRepository>(relaxed = true)
    private val auth = Auth(loginRepository)

    @Test
    fun `setCredentials logs the user ID and refresh token presence but no credential values`() =
        runTest {
            // given
            val accessToken = "fake-access-token"
            val refreshToken = "fake-refresh-token"
            CapturedLogs.clear()

            // when
            auth.setCredentials(
                makeCredentials(userId = "fake-user", token = accessToken, isExpired = false),
                refreshToken,
            )

            // then
            assert(
                CapturedLogs.messages.any { "fake-user" in it && "hasRefreshToken: true" in it }
            ) {
                "setCredentials should log the user ID and whether a refresh token is present"
            }
            assert(CapturedLogs.messages.none { accessToken in it || refreshToken in it }) {
                "setCredentials should not log the access token or the refresh token"
            }
        }

    @Test
    fun `finalizeLogin does not log the login response query or the resulting credentials`() =
        runTest {
            // given
            val query = "code=fake-auth-code&state=fake-state"
            coEvery { loginRepository.getCredentialsFromLoginCode(query) } returns
                success(
                    LoginResponse(
                        "fake-access-token",
                        "clientName",
                        0,
                        "fake-refresh-token",
                        "type",
                        "",
                        1,
                    )
                )
            CapturedLogs.clear()

            // when
            auth.finalizeLogin(query)

            // then
            assert(CapturedLogs.messages.any { "finalizeLogin" in it }) {
                "The finalizeLogin result should be logged"
            }
            assert(
                CapturedLogs.messages.none { "fake-auth-code" in it || "fake-access-token" in it }
            ) {
                "finalizeLogin should not log the authorization code or the access token"
            }
        }

    @Test
    fun `initializeDeviceLogin does not log the device code`() = runTest {
        // given
        val deviceCode = "fake-device-code"
        coEvery { loginRepository.initializeDeviceLogin() } returns
            success(
                DeviceAuthorizationResponse(
                    deviceCode,
                    "fake-user-code",
                    "https://example.invalid/device",
                    null,
                    300,
                    5,
                )
            )
        CapturedLogs.clear()

        // when
        auth.initializeDeviceLogin()

        // then
        assert(CapturedLogs.messages.any { "initializeDeviceLogin" in it }) {
            "The initializeDeviceLogin result should be logged"
        }
        assert(CapturedLogs.messages.none { deviceCode in it || "fake-user-code" in it }) {
            "initializeDeviceLogin should not log the device code or the user code"
        }
    }
}
