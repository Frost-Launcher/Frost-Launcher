package com.frost.launcher.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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

val FrostCyan = Color(0xFF00F0FF)
val MikuTeal = Color(0xFF39C5BB)
val FrostDarkBg = Color(0xCC0B101B)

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
    var category by remember { mutableStateOf("Modlar") }
    var search by remember { mutableStateOf("") }

    val versions = listOf(
        "1.21.11", "1.21.10", "1.21.4",
        "1.20.4", "1.20.1", "1.19.4",
        "1.16.5", "1.8.9"
    )

    val loaders = listOf(
        "Vanilla", "OptiFine", "Forge", "NeoForge", "Fabric"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.bg_miku_frost),
            contentDescription = "Frost arka plan",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xCC031329),
                            Color(0x55102040)
                        )
                    )
                )
        )

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Column(
                modifier = Modifier
                    .width(225.dp)
                    .fillMaxHeight()
                    .background(DarkBlue, RoundedCornerShape(16.dp))
                    .border(1.dp, IceBlue.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
                    .padding(14.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(13.dp)
            ) {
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
                            if (username.isBlank()) {
                                error = "Oyuncu adını gir!"
                            } else {
                                auth.loginOffline(username.trim())
                                    .onSuccess {
                                        account = it
                                        error = null
                                    }
                                    .onFailure {
                                        error = it.message ?: "Giriş başarısız."
                                    }
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MikuTeal
                        )
                    ) {
                        Text("HESAP EKLE", color = Color.Black, fontWeight = FontWeight.Bold)
                    }

                    OutlinedButton(
                        onClick = {
                            onOpenMicrosoftWebView(auth.getMicrosoftLoginUrl())
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Microsoft ile Giriş", color = FrostCyan)
                    }
                } else {
                    Text("Aktif Oyuncu:", color = Color.Gray, fontSize = 12.sp)
                    Text(
                        account!!.username,
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        if (account!!.isMicrosoft) "Microsoft Hesabı" else "Offline Hesap",
                        color = LightBlue
                    )

                    TextButton(
                        onClick = {
                            account = null
                            error = null
                        }
                    ) {
                        Text("Hesap Değiştir", color = Color(0xFFFF6B6B))
                    }
                }

                error?.let {
                    Text(it, color = Color.Red, fontSize = 12.sp)
                }

                HorizontalDivider(color = IceBlue)

                Text("AYARLAR", color = LightBlue, fontWeight = FontWeight.Bold)
                Text("⚙ Genel Ayarlar", color = Color.White)
                Text("▣ RAM Ayarı", color = Color.White)
                Text("RAM: ${ram.toInt()} MB", color = Color.White)

                Slider(
                    value = ram,
                    onValueChange = { ram = it },
                    valueRange = 1024f..4096f,
                    steps = 5
                )

                Text(
                    "❄ Frost Launcher\nv1.0.0",
                    color = IceBlue,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(8.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = { showMods = true },
                    colors = ButtonDefaults.buttonColors(containerColor = DarkBlue),
                    modifier = Modifier.border(1.dp, IceBlue, RoundedCornerShape(10.dp))
                ) {
                    Text("⬇ MOD YÜKLE", color = IceBlue)
                }

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        "FROST",
                        color = IceBlue,
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Black
                    )

                    Text(
                        "LAUNCHER ❄",
                        color = Color.White,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Box {
                        OutlinedButton(onClick = { showVersions = true }) {
                            Text("Minecraft $version ▼", color = Color.White)
                        }

                        DropdownMenu(
                            expanded = showVersions,
                            onDismissRequest = { showVersions = false }
                        ) {
                            versions.forEach { item ->
                                DropdownMenuItem(
                                    text = { Text(item) },
                                    onClick = {
                                        version = item
                                        showVersions = false
                                    }
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        loaders.forEach { item ->
                            FilterChip(
                                selected = loader == item,
                                onClick = { loader = item },
                                label = { Text(item) }
                            )
                        }
                    }

                    Button(
                        onClick = {
                            val currentAccount = account
                            if (currentAccount != null) {
                                onLaunchGame(
                                    currentAccount,
                                    version,
                                    loader,
                                    ram.toInt()
                                )
                                error = null
                            } else {
                                error = "Önce giriş yapmalısın!"
                            }
                        },
                        modifier = Modifier
                            .width(240.dp)
                            .height(68.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = IceBlue
                        ),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Text(
                            "▶ BAŞLAT",
                            color = Color.Black,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Black
                        )
                    }

                    error?.let {
                        Text(it, color = Color.Red, fontSize = 12.sp)
                    }
                }

                Text(
                    "FROST LAUNCHER • JAVA EDITION",
                    color = LightBlue,
                    fontSize = 10.sp
                )
            }
        }

        if (showMods) {
            Dialog(onDismissRequest = { showMods = false }) {
                Surface(
                    color = DarkBlue,
                    shape = RoundedCornerShape(20.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, IceBlue)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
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

                        HorizontalDivider(color = IceBlue)

                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf("Modlar", "Texture", "Shader", "Haritalar").forEach { item ->
                                FilterChip(
                                    selected = category == item,
                                    onClick = { category = item },
                                    label = { Text(item) }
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

                        Text("$category bölümü", color = LightBlue, fontWeight = FontWeight.Bold)
                        Text("Arama: $search", color = Color.LightGray, fontSize = 12.sp)
                        Text(
                            "İçerik yükleme sistemi henüz bağlanmadı.",
                            color = Color.Gray,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}
