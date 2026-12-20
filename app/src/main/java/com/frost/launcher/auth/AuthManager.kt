package com.frost.launcher.auth

import java.nio.charset.StandardCharsets
import java.util.UUID

data class MinecraftAccount(
    val username: String,
    val uuid: String,
    val accessToken: String,
    val isMicrosoft: Boolean
)

class AuthManager {

    fun loginOffline(username: String): Result<MinecraftAccount> {
        val cleanName = username.trim()
        if (cleanName.length !in 3..16 || !cleanName.matches(Regex("^[a-zA-Z0-9_]+$"))) {
            return Result.failure(Exception("Geçersiz oyuncu adı (3-16 karakter, harf/rakam/_)"))
        }
        val offlineUuid = UUID.nameUUIDFromBytes(
            "OfflinePlayer:$cleanName".toByteArray(StandardCharsets.UTF_8)
        ).toString()

        return Result.success(
            MinecraftAccount(
                username = cleanName,
                uuid = offlineUuid,
                accessToken = "0",
                isMicrosoft = false
            )
        )
    }

    fun getMicrosoftLoginUrl(): String {
        val clientId = "00000000402b5328"
        val redirectUri = "https://live.com"
        return "https://live.com" +
                "?client_id=$clientId" +
                "&response_type=code" +
                "&redirect_uri=$redirectUri" +
                "&scope=XboxLive.signin%20offline_access"
    }
}
