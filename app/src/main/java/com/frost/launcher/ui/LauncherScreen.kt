package com.frost.launcher.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.compose.ui.window.Dialog
import com.frost.launcher.R
import com.frost.launcher.auth.AuthManager
import com.frost.launcher.auth.MinecraftAccount

private val Ice = Color(0xFF00DFFF)
private val DeepBlue = Color(0xFF03152E)
private val FrostPanel = Color(0xDD031329)
private val LightIce = Color(0xFF9CEBFF)

@Composable
fun FrostLauncherScreen(
    onLaunchGame: (MinecraftAccount, String, String, Int) -> Unit,
    onOpenMicrosoftWebView: (String) -> Unit
) {
    val auth = remember { AuthManager() }

    var username by remember { mutableStateOf("") }
    var account by remember { mutableStateOf<MinecraftAccount?>(null) }
    var version by remember { mutableStateOf("1.21.10") }
    var loader by remember { mutableStateOf("OptiFine") }
    var ram by remember { mutableFloatStateOf(2048f) }
    var error by remember { mutableStateOf<String?>(null) }

    var showVersions by remember { mutableStateOf(false) }
    var showMods by remember { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }
    var showAbout by remember { mutableStateOf(false) }

    var category by remember { mutableStateOf("Modlar") }
    var search by remember { mutableStateOf("") }

    val versions = listOf(
        "1.21.11", "1.21.10", "1.21.4",
        "1.20.4", "1.20.1", "1.19.4",
        "1.16.5", "1.8.9"
    )

    val loaders = listOf(
        "OptiFine", "Forge", "NeoForge", "Fabric"
    )

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
    ) {
        val sidebarWidth = 190.dp

        // ARKA PLAN
        Image(
            painter = painterResource(R.drawable.bg_miku_frost),
            contentDescription = "Frost Miku",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            Modifier
                .fillMaxSize()
                .background(Color(0x55001435))
        )

        Row(Modifier.fillMaxSize()) {

            // SOL MENÜ
            Column(
                modifier = Modifier
                    .width(sidebarWidth)
                    .fillMaxHeight()
                    .background(FrostPanel)
                    .border(
                        1.dp,
                        Ice.copy(alpha = 0.65f)
                    )
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {

                Column(
                    verticalArrangement = Arrangement.spacedBy(15.dp)
                ) {

                    Text(
                        "❄",
                        color = Ice,
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Black
                    )

                    Text(
                        "FROST\nLAUNCHER",
                        color = Ice,
                        fontSize = 23.sp,
                        lineHeight = 25.sp,
                        fontWeight = FontWeight.Black
                    )

                    HorizontalDivider(color = Ice.copy(alpha = 0.5f))

                    // HESAP
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .background(
                                DeepBlue,
                                RoundedCornerShape(14.dp)
                            )
                            .border(
                                1.dp,
                                Ice.copy(alpha = 0.5f),
                                RoundedCornerShape(14.dp)
                            )
                            .padding(9.dp)
                    ) {
                        Text(
                            account?.username ?: "Misafir Oyuncu",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            if (account?.isMicrosoft == true)
                                "Premium"
                            else
                                "Offline",
                            color = Ice,
                            fontSize = 12.sp
                        )
                    }

                    if (account == null) {

                        OutlinedTextField(
                            value = username,
                            onValueChange = { username = it },
                            label = { Text("Oyuncu adı") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Button(
                            onClick = {
                                if (username.isBlank()) {
                                    error = "Oyuncu adını gir!"
                                } else {
                                    auth.loginOffline(username.trim())
                                        .onSuccess {
                                            account = it
                                            error = null
                                        }
                                        .onFailure {
                                            error = it.message
                                                ?: "Giriş başarısız"
                                        }
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Ice
                            )
                        ) {
                            Text(
                                "Hesap Ekle",
                                color = Color.Black
                            )
                        }

                        OutlinedButton(
                            onClick = {
                                onOpenMicrosoftWebView(
                                    auth.getMicrosoftLoginUrl()
                                )
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                "Microsoft ile Giriş",
                                color = LightIce,
                                fontSize = 11.sp
                            )
                        }

                    } else {
                        TextButton(
                            onClick = {
                                account = null
                                error = null
                            }
                        ) {
                            Text(
                                "Hesap Değiştir",
                                color = LightIce
                            )
                        }
                    }

                    error?.let {
                        Text(
                            it,
                            color = Color.Red,
                            fontSize = 11.sp
                        )
                    }

                    HorizontalDivider(color = Ice.copy(alpha = 0.5f))

                    TextButton(
                        onClick = { showSettings = true }
                    ) {
                        Text("⚙ Ayarlar", color = Color.White)
                    }

                    TextButton(
                        onClick = { showAbout = true }
                    ) {
                        Text("ⓘ Hakkında", color = Color.White)
                    }
                }

                Column {
                    Text(
                        "👑 Frost Launcher",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "v1.0.0",
                        color = Ice
                    )
                }
            }

            // SAĞ ANA EKRAN
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(
                        horizontal = 18.dp,
                        vertical = 14.dp
                    )
            ) {

                // MOD YÜKLE BUTONU
                Button(
                    onClick = { showMods = true },
                    modifier = Modifier
                        .align(Alignment.TopEnd),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DeepBlue
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        "⬇  Mod Yükle  ⌄",
                        color = Ice,
                        fontWeight = FontWeight.Bold
                    )
                }

                // LOGO VE OYUN AYARLARI
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(17.dp)
                ) {

                    Text(
                        "❄ FROST",
                        color = Ice,
                        fontSize = if (maxWidth > 650.dp) 62.sp else 40.sp,
                        fontWeight = FontWeight.Black
                    )

                    Text(
                        "LAUNCHER",
                        color = Color.White,
                        fontSize = if (maxWidth > 650.dp) 35.sp else 25.sp,
                        fontWeight = FontWeight.Black
                    )

                    Spacer(Modifier.height(12.dp))

                    // SÜRÜM VE LOADER
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(
                                rememberScrollState()
                            ),
                        horizontalArrangement = Arrangement.spacedBy(7.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box {
                            OutlinedButton(
                                onClick = {
                                    showVersions = true
                                },
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = DeepBlue
                                )
                            ) {
                                Text(
                                    "Minecraft $version ▼",
                                    color = Color.White
                                )
                            }

                            DropdownMenu(
                                expanded = showVersions,
                                onDismissRequest = {
                                    showVersions = false
                                }
                            ) {
                                versions.forEach {
                                    DropdownMenuItem(
                                        text = { Text(it) },
                                        onClick = {
                                            version = it
                                            showVersions = false
                                        }
                                    )
                                }
                            }
                        }

                        loaders.forEach {
                            FilterChip(
                                selected = loader == it,
                                onClick = { loader = it },
                                label = { Text(it) }
                            )
                        }
                    }

                    Spacer(Modifier.height(8.dp))

                    // BÜYÜK BAŞLAT BUTONU
                    Button(
                        onClick = {
                            if (account == null) {
                                error = "Önce giriş yapmalısın!"
                            } else {
                                onLaunchGame(
                                    account!!,
                                    version,
                                    loader,
                                    ram.toInt()
                                )
                                error = null
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 560.dp)
                            .height(92.dp)
                            .border(
                                3.dp,
                                LightIce,
                                RoundedCornerShape(22.dp)
                            ),
                        shape = RoundedCornerShape(22.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF00BFFF)
                        )
                    ) {
                        Text(
                            "▶  BAŞLAT",
                            color = Color.Black,
                            fontSize = 35.sp,
                            fontWeight = FontWeight.Black
                        )
                    }

                    error?.let {
                        Text(
                            it,
                            color = Color.Red,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        }

        // MOD PENCERESİ
        if (showMods) {
            Dialog(
                onDismissRequest = { showMods = false }
            ) {
                Surface(
                    color = DeepBlue,
                    shape = RoundedCornerShape(20.dp),
                    border = androidx.compose.foundation.BorderStroke(
                        2.dp,
                        Ice
                    )
                ) {
                    Column(
                        Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            "❄ MOD YÜKLE",
                            color = Ice,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf(
                                "Modlar",
                                "Texture",
                                "Shader",
                                "Haritalar"
                            ).forEach {
                                FilterChip(
                                    selected = category == it,
                                    onClick = { category = it },
                                    label = { Text(it) }
                                )
                            }
                        }

                        OutlinedTextField(
                            value = search,
                            onValueChange = { search = it },
                            label = { Text("Ara...") }
                        )

                        Text(
                            "$category bölümü",
                            color = LightIce
                        )

                        Text(
                            "Mod indirme sistemi henüz bağlanmadı.",
                            color = Color.LightGray,
                            fontSize = 12.sp
                        )

                        TextButton(
                            onClick = { showMods = false }
                        ) {
                            Text("Kapat", color = Ice)
                        }
                    }
                }
            }
        }

        // RAM AYARLARI
        if (showSettings) {
            AlertDialog(
                onDismissRequest = { showSettings = false },
                containerColor = DeepBlue,
                title = {
                    Text("Frost Ayarları", color = Ice)
                },
                text = {
                    Column {
                        Text(
                            "RAM: ${ram.toInt()} MB",
                            color = Color.White
                        )
                        Slider(
                            value = ram,
                            onValueChange = { ram = it },
                            valueRange = 1024f..4096f,
                            steps = 5
                        )
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = { showSettings = false }
                    ) {
                        Text("Tamam", color = Ice)
                    }
                }
            )
        }

        // HAKKINDA
        if (showAbout) {
            AlertDialog(
                onDismissRequest = { showAbout = false },
                containerColor = DeepBlue,
                title = {
                    Text("Frost Launcher", color = Ice)
                },
                text = {
                    Text(
                        "Frost Launcher v1.0.0\nMinecraft Java Launcher",
                        color = Color.White
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = { showAbout = false }
                    ) {
                        Text("Kapat", color = Ice)
                    }
                }
            )
        }
    }
}
