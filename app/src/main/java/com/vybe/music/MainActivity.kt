package com.vybe.music

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF09080F)
private val Panel = Color(0xFF171421)
private val Violet = Color(0xFFB78CFF)
private val Muted = Color(0xFF9993A8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { VybeApp() }
    }
}

@Composable
private fun VybeApp() {
    var tab by remember { mutableStateOf("Home") }
    var playing by remember { mutableStateOf(false) }
    var language by remember { mutableStateOf("Русский") }
    var theme by remember { mutableStateOf("AMOLED") }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Night, surface = Panel, primary = Violet,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(
            containerColor = Night,
            bottomBar = {
                NavigationBar(containerColor = Panel) {
                    listOf("Home" to Icons.Rounded.Home, "Search" to Icons.Rounded.Search,
                        "Library" to Icons.Rounded.LibraryMusic, "Settings" to Icons.Rounded.Settings).forEach { (name, icon) ->
                        NavigationBarItem(
                            selected = tab == name,
                            onClick = { tab = name },
                            icon = { Icon(icon, contentDescription = name) },
                            label = { Text(when(name) { "Home" -> "Главная"; "Search" -> "Поиск"; "Library" -> "Медиатека"; else -> "Настройки" }) },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Violet, indicatorColor = Violet.copy(alpha=.15f))
                        )
                    }
                }
            },
            bottomBar = {
                Column {
                    Row(
                        Modifier.fillMaxWidth().background(Panel).clickable { playing = !playing }.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(Modifier.size(42.dp).background(Brush.linearGradient(listOf(Violet, Color(0xFF50317C))), RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) {
                            Icon(Icons.Rounded.GraphicEq, null, tint = Color.White)
                        }
                        Column(Modifier.weight(1f).padding(start = 12.dp)) {
                            Text("Выберите композицию", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                            Text("VYBE • Музыка рядом", color = Muted, fontSize = 11.sp)
                        }
                        IconButton(onClick = { playing = !playing }) {
                            Icon(if (playing) Icons.Rounded.Pause else Icons.Rounded.PlayArrow, null, tint = Violet)
                        }
                    }
                    NavigationBar(containerColor = Panel) {
                        listOf("Home" to Icons.Rounded.Home, "Search" to Icons.Rounded.Search,
                            "Library" to Icons.Rounded.LibraryMusic, "Settings" to Icons.Rounded.Settings).forEach { (name, icon) ->
                            NavigationBarItem(selected = tab == name, onClick = { tab = name },
                                icon = { Icon(icon, null) },
                                label = { Text(when(name) { "Home" -> "Главная"; "Search" -> "Поиск"; "Library" -> "Медиатека"; else -> "Настройки" }) },
                                colors = NavigationBarItemDefaults.colors(selectedIconColor = Violet, indicatorColor = Violet.copy(alpha=.15f)))
                        }
                    }
                }
            }
        ) { padding ->
            LazyColumn(Modifier.fillMaxSize().padding(padding).padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(18.dp)) {
                item {
                    Spacer(Modifier.height(18.dp))
                    Text("VYBE", color = Violet, fontSize = 30.sp, fontWeight = FontWeight.Black, letterSpacing = 4.sp)
                    Text(when(tab) { "Home" -> "Твоя музыка. Твой ритм."; "Search" -> "Найди своё звучание"; "Library" -> "Твоя медиатека"; else -> "Персонализация" }, color = Muted)
                }
                when(tab) {
                    "Home" -> {
                        item {
                            Box(Modifier.fillMaxWidth().height(190.dp).background(
                                Brush.linearGradient(listOf(Color(0xFF30204B), Color(0xFF171421), Color(0xFF111019))),
                                RoundedCornerShape(24.dp)).padding(20.dp), contentAlignment = Alignment.BottomStart) {
                                Column {
                                    Text("WELCOME TO YOUR VYBE", color = Violet, fontSize = 11.sp, letterSpacing = 2.sp)
                                    Spacer(Modifier.height(8.dp))
                                    Text("Звук, который
чувствуешь.", fontSize = 27.sp, fontWeight = FontWeight.Bold, lineHeight = 32.sp)
                                    Text("Подключи музыкальный источник, чтобы начать.", color = Muted, fontSize = 12.sp)
                                }
                            }
                        }
                        item { SectionTitle("Быстрый доступ") }
                        item { FeatureRow(Icons.Rounded.MusicNote, "Мои плейлисты", "Плейлисты подключённого аккаунта") }
                        item { FeatureRow(Icons.Rounded.Favorite, "Избранное", "Сохраняй любимые композиции") }
                        item { FeatureRow(Icons.Rounded.OfflinePin, "Офлайн", "Доступные для офлайн-прослушивания треки") }
                    }
                    "Search" -> item { FeatureRow(Icons.Rounded.Search, "Поиск музыки", "Поиск станет доступен после подключения источника") }
                    "Library" -> {
                        item { SectionTitle("Моя коллекция") }
                        item { FeatureRow(Icons.Rounded.QueueMusic, "Плейлисты VK", "Здесь появятся доступные плейлисты") }
                        item { FeatureRow(Icons.Rounded.History, "Недавно прослушанное", "История воспроизведения") }
                    }
                    else -> {
                        item { SectionTitle("Внешний вид") }
                        item {
                            SettingRow("Тема", theme) { theme = if (theme == "AMOLED") "Тёмная" else "AMOLED" }
                        }
                        item { SettingRow("Язык", language) { language = if (language == "Русский") "English" else "Русский" } }
                        item { SectionTitle("Хранилище") }
                        item { FeatureRow(Icons.Rounded.Storage, "Кэш музыки", "Управление кэшем появится вместе с загрузками") }
                        item { FeatureRow(Icons.Rounded.AccountCircle, "Музыкальный аккаунт", "Подключение VK будет добавлено через поддерживаемую авторизацию") }
                    }
                }
                item { Spacer(Modifier.height(18.dp)) }
            }
        }
    }
}

@Composable private fun SectionTitle(text: String) {
    Text(text, fontSize = 18.sp, fontWeight = FontWeight.Bold)
}
@Composable private fun FeatureRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String) {
    Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = Violet, modifier = Modifier.size(24.dp))
        Column(Modifier.padding(start = 14.dp)) {
            Text(title, fontWeight = FontWeight.SemiBold)
            Text(subtitle, color = Muted, fontSize = 12.sp)
        }
    }
}
@Composable private fun SettingRow(title: String, value: String, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).clickable(onClick = onClick).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(title, Modifier.weight(1f))
        Text(value, color = Violet)
        Icon(Icons.Rounded.ChevronRight, null, tint = Muted)
    }
}
