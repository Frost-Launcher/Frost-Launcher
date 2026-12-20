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
import androidx.compose.ui.window.Dialog
import com.frost.launcher.R
import com.frost.launcher.auth.AuthManager
import com.frost.launcher.auth.MinecraftAccount

private val IceBlue = Color(0xFF00DFFF)
private val DarkBlue = Color(0xE6091B35)
private val LightBlue = Color(0xFF9CEBFF)

@Composable
fun FrostLauncherScreen(
    onLaunchGame: (MinecraftAccount, String, String, Int) -> Unit,
    onOpenMicrosoftWebView: (String) -> Unit
) {
    val auth = remember { AuthManager() }

    var username by remember { mutableStateOf("") }
    var account by remember { mutableStateOf<MinecraftAccount?>(null) }
    var version by remember { mutableStateOf("1.21.10") }
    var loader by remember { mutableStateOf("Fabric") }
    var ram by remember { mutableFloatStateOf(2048f) }
    var error by remember { mutableStateOf<String?>(null) }
    var showMods by remember { mutableStateOf(false) }
    var showVersions by remember { mutableStateOf(false) }

    val versions = listOf(
        "1.21.10", "1.21.4", "1.20.4",
        "1.20.1", "1.19.4", "1.16.5", "1.8.9"
    )

    val loaders = listOf("OptiFine", "Forge", "NeoForge", "Fabric")

    Box(Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.bg_miku_frost),
            contentDescription = "Frost arka plan",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            Modifier.fillMaxSize().background(
                Brush.horizontalGradient(
                    listOf(Color(0xCC031329), Color(0x55102040))
                )
            )
        )

        Row(Modifier.fillMaxSize()) {

            // SOL HESAP VE AYAR PANELİ
            Column(
                Modifier
                    .width(225.dp)
                    .fillMaxHeight()
                    .background(DarkBlue)
                    .border(1.dp, IceBlue.copy(alpha = 0.5f))
                    .padding(14.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(13.dp)) {
                    Text(
                        "❄ FROST",
                        color = IceBlue,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        "LAUNCHER",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    HorizontalDivider(color = IceBlue)

                    Text("HESAPLAR", color = LightBlue, fontWeight = FontWeight.Bold)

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
                                auth.loginOffline(username)
                                    .onSuccess {
                                        account = it
                                        error = null
                                    }
                                    .onFailure {
                                        error = it.message
                                    }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Hesap Ekle")
                        }

                        OutlinedButton(
                            onClick = {
                                onOpenMicrosoftWebView(
                                    auth.getMicrosoftLoginUrl()
                                )
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Microsoft ile Giriş")
                        }
                    } else {
                        Text(
                            account!!.username,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            if (account!!.isMicrosoft) "Microsoft" else "Offline Hesap",
                            color = LightBlue
                        )
                        TextButton(onClick = { account = null }) {
                            Text("Hesap Değiştir")
                        }
                    }

                    error?.let {
                        Text(it, color = Color.Red, fontSize = 12.sp)
                    }

                    HorizontalDivider(color = IceBlue)

                    Text("AYARLAR", color = LightBlue, fontWeight = FontWeight.Bold)
                    Text("⚙ Genel Ayarlar", color = Color.White)
                    Text("▣ RAM Ayarı", color = Color.White)
                    Text("↓ İndirmeler", color = Color.White)

                    Text(
                        "RAM: ${ram.toInt()} MB",
                        color = Color.White
                    )
                    Slider(
                        value = ram,
                        onValueChange = { ram = it },
                        valueRange = 1024f..4096f
                    )
                }

                Text(
                    "❄ Frost Launcher\nv1.0.0",
                    color = IceBlue,
                    fontWeight = FontWeight.Bold
                )
            }

            // SAĞ ANA EKRAN
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(22.dp)
            ) {
                Column(
                    Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    // SAĞ ÜST MOD YÜKLE
                    Button(
                        onClick = { showMods = true },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DarkBlue
                        ),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp, IceBlue
                        )
                    ) {
                        Text("⬇ MOD YÜKLE", color = IceBlue)
                    }

                    // LOGO VE SÜRÜM
                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        Text(
                            "FROST",
                            color = IceBlue,
                            fontSize = 54.sp,
                            fontWeight = FontWeight.Black
                        )
                        Text(
                            "LAUNCHER ❄",
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Box {
                            OutlinedButton(
                                onClick = { showVersions = true }
                            ) {
                                Text(
                                    "Minecraft $version ▼",
                                    color = Color.White
                                )
                            }

                            DropdownMenu(
                                expanded = showVersions,
                                onDismissRequest = { showVersions = false }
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

                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            loaders.forEach {
                                FilterChip(
                                    selected = loader == it,
                                    onClick = { loader = it },
                                    label = { Text(it) }
                                )
                            }
                        }

                        Button(
                            onClick = {
                                account?.let {
                                    onLaunchGame(
                                        it, version, loader, ram.toInt()
                                    )
                                } ?: run {
                                    error = "Önce giriş yapmalısın!"
                                }
                            },
                            modifier = Modifier
                                .width(390.dp)
                                .height(76.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = IceBlue
                            ),
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Text(
                                "▶ BAŞLAT",
                                color = Color.Black,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Black
                            )
                        }
                    }

                    Spacer(Modifier.height(4.dp))
                }
            }
        }
    }

    // MOD YÜKLE PENCERESİ
    if (showMods) {
        var category by remember { mutableStateOf("Modlar") }
        var search by remember { mutableStateOf("") }

        Dialog(onDismissRequest = { showMods = false }) {
            Surface(
                color = DarkBlue,
                shape = RoundedCornerShape(20.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, IceBlue)
            ) {
                Column(
                    Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "⬇ MOD YÜKLE",
                            color = IceBlue,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold
                        )
                        TextButton(onClick = { showMods = false }) {
                            Text("✕", color = Color.White)
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        listOf("Modlar", "Texture", "Shader", "Haritalar")
                            .forEach {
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
                        label = { Text("Ara...") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        "$category bölümü",
                        color = LightBlue,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        "Burada uyumlu içerikler listelenecek. " +
                        "İndirme ve dosya yükleme sistemi sonraki aşamada bağlanacak.",
                        color = Color.White,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}
