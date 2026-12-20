package com.frost.launcher.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.frost.launcher.R
import com.frost.launcher.auth.AuthManager
import com.frost.launcher.auth.MinecraftAccount

val FrostCyan = Color(0xFF00F0FF)
val MikuTeal = Color(0xFF39C5BB)
val FrostDarkBg = Color(0xCC0B101B)

@Composable
fun FrostLauncherScreen(
    onLaunchGame: (account: MinecraftAccount, version: String, loader: String, ramMb: Int) -> Unit,
    onOpenMicrosoftWebView: (url: String) -> Unit
) {
    val authManager = remember { AuthManager() }
    var usernameInput by remember { mutableStateOf("") }
    var activeAccount by remember { mutableStateOf<MinecraftAccount?>(null) }
    var selectedVersion by remember { mutableStateOf("1.21.11") }
    var selectedLoader by remember { mutableStateOf("Fabric") }
    var ramMb by remember { mutableFloatStateOf(4096f) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var versionMenuExpanded by remember { mutableStateOf(false) }

    val availableVersions = listOf("1.21.11", "1.21.10", "1.21.4", "1.20.4", "1.16.5", "1.8.9")

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.bg_miku_frost),
            contentDescription = "Miku Frost Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(Color(0xD9070B14), Color(0x66070B14))
                    )
                )
        )

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier
                    .width(340.dp)
                    .fillMaxHeight()
                    .background(FrostDarkBg, RoundedCornerShape(16.dp))
                    .border(1.5.dp, FrostCyan, RoundedCornerShape(16.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "FROST LAUNCHER",
                        color = FrostCyan,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "JAVA MOBILE EDITION",
                        color = MikuTeal,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    if (activeAccount == null) {
                        OutlinedTextField(
                            value = usernameInput,
                            onValueChange = { usernameInput = it },
                            label = { Text("Oyuncu İsmi (Offline)", color = Color.LightGray) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(
                            onClick = {
                                authManager.loginOffline(usernameInput)
                                    .onSuccess { activeAccount = it; errorMessage = null }
                                    .onFailure { errorMessage = it.message }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = MikuTeal),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("İSİM İLE GİRİŞ YAP", color = Color.Black, fontWeight = FontWeight.Bold)
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedButton(
                            onClick = { onOpenMicrosoftWebView(authManager.getMicrosoftLoginUrl()) },
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("MICROSOFT İLE GİRİŞ", color = FrostCyan, fontWeight = FontWeight.Bold)
                        }

                        errorMessage?.let {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(text = it, color = Color(0xFFFF5252), fontSize = 12.sp)
                        }
                    } else {
                        Text("Aktif Oyuncu:", color = Color.Gray, fontSize = 12.sp)
                        Text(
                            text = activeAccount!!.username,
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (activeAccount!!.isMicrosoft) "Microsoft Hesabı (Orijinal)" else "Offline Hesap",
                            color = MikuTeal,
                            fontSize = 12.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        TextButton(onClick = { activeAccount = null }) {
                            Text("Hesap Değiştir", color = Color(0xFFFF6B6B))
                        }
                    }
                }

                Column {
                    Text("RAM Tahsisi: ${ramMb.toInt()} MB", color = Color.White, fontSize = 13.sp)
                    Slider(
                        value = ramMb,
                        onValueChange = { ramMb = it },
                        valueRange = 1024f..8192f,
                        steps = 6
                    )
                }
            }

            Column(
                modifier = Modifier.fillMaxHeight(),
                verticalArrangement = Arrangement.Bottom,
                horizontalAlignment = Alignment.End
            ) {
                Box {
                    OutlinedButton(
                        onClick = { versionMenuExpanded = true },
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Sürüm: $selectedVersion ▼", color = Color.White)
                    }
                    DropdownMenu(
                        expanded = versionMenuExpanded,
                        onDismissRequest = { versionMenuExpanded = false }
                    ) {
                        availableVersions.forEach { version ->
                            DropdownMenuItem(
                                text = { Text(version) },
                                onClick = {
                                    selectedVersion = version
                                    versionMenuExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Vanilla", "Fabric").forEach { loader ->
                        FilterChip(
                            selected = selectedLoader == loader,
                            onClick = { selectedLoader = loader },
                            label = { Text(loader) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        activeAccount?.let {
                            onLaunchGame(it, selectedVersion, selectedLoader, ramMb.toInt())
                        } ?: run {
                            errorMessage = "Lütfen önce giriş yapın!"
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = FrostCyan),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .width(260.dp)
                        .height(64.dp)
                ) {
                    Text(
                        text = "OYNA ($selectedVersion)",
                        color = Color.Black,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black
                    )
                }
            }
        }
    }
}
