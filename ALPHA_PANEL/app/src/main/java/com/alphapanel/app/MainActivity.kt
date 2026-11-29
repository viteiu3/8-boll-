package com.alphapanel.app

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

private val Bg = Color(0xFF090909)
private val Panel = Color(0xFF171717)
private val Red = Color(0xFFFF3038)
private val Muted = Color(0xFF9A9A9A)
private val White = Color(0xFFF4F4F4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("alpha_panel", Context.MODE_PRIVATE)
        setContent { AlphaApp(prefs) }
    }
}

@Composable
fun AlphaApp(prefs: android.content.SharedPreferences) {
    var page by remember { mutableStateOf("INÍCIO") }
    var billiardAngle by remember { mutableFloatStateOf(0f) }
    var billiardForce by remember { mutableFloatStateOf(70f) }
    var cueLevel by remember { mutableIntStateOf(5) }
    var sensitivity by remember { mutableFloatStateOf(prefs.getFloat("sens", 85f)) }
    var general by remember { mutableFloatStateOf(prefs.getFloat("general", 95f)) }
    var redDot by remember { mutableFloatStateOf(prefs.getFloat("red", 90f)) }
    var scope2 by remember { mutableFloatStateOf(prefs.getFloat("scope2", 82f)) }
    var scope4 by remember { mutableFloatStateOf(prefs.getFloat("scope4", 78f)) }
    var dpi by remember { mutableIntStateOf(prefs.getInt("dpi",  defaultValue = 480)) }
    var profile by remember { mutableStateOf(prefs.getString("profile", "Equilibrado") ?: "Equilibrado") }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Red, background = Bg, surface = Panel,
        onPrimary = White, onBackground = White, onSurface = White
    )) {
        Column(Modifier.fillMaxSize().background(Bg)) {
            Column(Modifier.padding(horizontal = 20.dp, vertical = 18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(10.dp).background(Red, CircleShape))
                    Spacer(Modifier.width(9.dp))
                    Text("ALPHA", color = White, fontSize = 25.sp, fontWeight = FontWeight.Black)
                    Text(" PANEL", color = Red, fontSize = 25.sp, fontWeight = FontWeight.Black)
                    Spacer(Modifier.weight(1f))
                    Text("ANDROID", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)
                }
                Text("CENTRAL DE TREINAMENTO", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)
            }
            Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("INÍCIO", "MIRA", "BILHAR", "HUD", "PERFIS").forEach { item ->
                    val selected = page == item
                    Text(item, modifier = Modifier.weight(1f).background(if (selected) Red else Panel, RoundedCornerShape(10.dp))
                        .clickable { page = item }.padding(vertical = 12.dp),
                        color = if (selected) White else Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                }
            }
            when (page) {
                "INÍCIO" -> HomePage(profile)
                "MIRA" -> AimPage(
                    general, { general = it; prefs.edit().putFloat("general", it).apply() },
                    redDot, { redDot = it; prefs.edit().putFloat("red", it).apply() },
                    scope2, { scope2 = it; prefs.edit().putFloat("scope2", it).apply() },
                    scope4, { scope4 = it; prefs.edit().putFloat("scope4", it).apply() },
                    sensitivity, { sensitivity = it; prefs.edit().putFloat("sens", it).apply() },
                    dpi, { dpi = it; prefs.edit().putInt("dpi", it).apply() }
                )
                "BILHAR" -> BilliardPage(billiardAngle, { billiardAngle = it }, billiardForce, { billiardForce = it }, cueLevel, { cueLevel = it })
                "HUD" -> HudPage()
                else -> ProfilePage(profile) {
                    profile = it
                    prefs.edit().putString("profile", it).apply()
                    when (it) {
                        "Precisão" -> { general = 100f; redDot = 95f; scope2 = 85f; scope4 = 80f }
                        "Rápido" -> { general = 92f; redDot = 88f; scope2 = 78f; scope4 = 70f }
                        else -> { general = 95f; redDot = 90f; scope2 = 82f; scope4 = 78f }
                    }
                    prefs.edit().putFloat("general", general).putFloat("red", redDot)
                        .putFloat("scope2", scope2).putFloat("scope4", scope4).apply()
                }
            }
            Spacer(Modifier.weight(1f))
            Text("ALPHA PANEL  •  FERRAMENTA INDEPENDENTE DE TREINO",
                Modifier.fillMaxWidth().padding(12.dp), color = Color(0xFF666666),
                fontSize = 9.sp, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
        }
    }
}

@Composable
fun HomePage(profile: String) {
    LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        item {
            Box(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(18.dp)) {
                Column {
                    Text("BEM-VINDO AO", color = Muted, fontSize = 11.sp, letterSpacing = 2.sp)
                    Text("ALPHA PANEL", color = Red, fontSize = 27.sp, fontWeight = FontWeight.Black)
                    Text("Seu espaço de configuração e evolução.", color = White, fontSize = 13.sp)
                    Spacer(Modifier.height(16.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(8.dp).background(Color(0xFF48D597), CircleShape))
                        Spacer(Modifier.width(7.dp))
                        Text("PAINEL PRONTO", color = Color(0xFF48D597), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        item { StatCard("PERFIL ATIVO", profile, "Configurações locais salvas no aparelho") }
        item { StatCard("MODO DE USO", "TREINAMENTO", "Ajustes e simulador independentes do jogo") }
        item { TrainingGame() }
        item {
            Text("LEMBRETE", color = Red, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Text("Os valores são referências para personalização manual. O app não altera o Free Fire nem controla a mira dentro do jogo.",
                color = Muted, fontSize = 12.sp)
        }
    }
}

@Composable
fun StatCard(title: String, value: String, subtitle: String) {
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(16.dp)) {
        Text(title, color = Muted, fontSize = 10.sp, letterSpacing = 1.5.sp)
        Text(value, color = White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Muted, fontSize = 11.sp)
    }
}

@Composable
fun AimPage(general: Float, onGeneral: (Float)->Unit, red: Float, onRed: (Float)->Unit,
            s2: Float, onS2: (Float)->Unit, s4: Float, onS4: (Float)->Unit,
            sens: Float, onSens: (Float)->Unit, dpi: Int, onDpi: (Int)->Unit) {
    LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Text("AJUSTES DE SENSIBILIDADE", color = White, fontSize = 17.sp, fontWeight = FontWeight.Bold) }
        item { SliderSetting("Geral", general, onGeneral) }
        item { SliderSetting("Ponto vermelho", red, onRed) }
        item { SliderSetting("Mira 2x", s2, onS2) }
        item { SliderSetting("Mira 4x", s4, onS4) }
        item { SliderSetting("Sensibilidade de treino", sens, onSens) }
        item {
            Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(15.dp)) {
                Text("DPI DE REFERÊNCIA", color = Muted, fontSize = 10.sp)
                Text("$dpi", color = Red, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Slider(value = dpi.toFloat(), onValueChange = { onDpi(it.toInt()) }, valueRange = 320f..600f)
                Text("Ajuste o DPI nas configurações do Android somente se souber como restaurá-lo.",
                    color = Muted, fontSize = 10.sp)
            }
        }
        item {
            Text("As barras são anotações locais: não aplicam alterações automaticamente ao Free Fire.",
                color = Muted, fontSize = 11.sp)
        }
    }
}

@Composable
fun SliderSetting(label: String, value: Float, onChange: (Float)->Unit) {
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(horizontal = 15.dp, vertical = 10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(label, color = White, fontSize = 13.sp)
            Spacer(Modifier.weight(1f))
            Text(value.toInt().toString(), color = Red, fontWeight = FontWeight.Bold)
        }
        Slider(value = value, onValueChange = onChange, valueRange = 0f..100f)
    }
}

@Composable
fun HudPage() {
    var size by remember { mutableFloatStateOf(55f) }
    var opacity by remember { mutableFloatStateOf(80f) }
    LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { Text("ORGANIZADOR DE HUD", color = White, fontSize = 17.sp, fontWeight = FontWeight.Bold) }
        item {
            Box(Modifier.fillMaxWidth().height(245.dp).background(Color(0xFF202020), RoundedCornerShape(16.dp))) {
                Text("PRÉVIA ILUSTRATIVA", Modifier.align(Alignment.TopCenter).padding(10.dp),
                    color = Muted, fontSize = 9.sp)
                Box(Modifier.align(Alignment.Center).size((size * 1.25f).dp)
                    .background(Red.copy(alpha = opacity / 100f), CircleShape),
                    contentAlignment = Alignment.Center) {
                    Text("FIRE", color = White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
                Text("MOVIMENTO", Modifier.align(Alignment.BottomStart).padding(14.dp), color = Muted, fontSize = 9.sp)
                Text("AÇÃO", Modifier.align(Alignment.BottomEnd).padding(14.dp), color = Muted, fontSize = 9.sp)
            }
        }
        item { SliderSetting("Tamanho do botão (prévia)", size, { size = it }) }
        item { SliderSetting("Opacidade (prévia)", opacity, { opacity = it }) }
        item { Text("Use a prévia como referência para organizar manualmente os controles dentro do jogo.",
            color = Muted, fontSize = 11.sp) }
    }
}

@Composable
fun ProfilePage(current: String, onSelect: (String)->Unit) {
    Column(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("SELECIONE UM PERFIL", color = White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        listOf("Equilibrado", "Precisão", "Rápido").forEach { p ->
            Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp))
                .clickable { onSelect(p) }.padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(p, color = White, fontWeight = FontWeight.Bold)
                    Text(when(p) {
                        "Precisão" -> "Valores de referência mais altos"
                        "Rápido" -> "Referência para movimentos ágeis"
                        else -> "Ponto de partida geral"
                    }, color = Muted, fontSize = 11.sp)
                }
                if (current == p) Text("ATIVO", color = Red, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
        }
        Text("Os perfis alteram apenas os valores exibidos neste aplicativo.", color = Muted, fontSize = 11.sp)
    }
}

@Composable
fun TrainingGame() {
    var target by remember { mutableStateOf(Offset(0.5f, 0.5f)) }
    var hits by remember { mutableIntStateOf(0) }
    var shots by remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(14.dp)) {
        Text("MINI TREINO DE PRECISÃO", color = White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
        Text("Toque no alvo vermelho para treinar reflexo.", color = Muted, fontSize = 10.sp)
        Spacer(Modifier.height(10.dp))
        Canvas(Modifier.fillMaxWidth().height(190.dp).background(Color(0xFF101010), RoundedCornerShape(12.dp))
            .clickable {
                shots++
                hits++
                target = Offset(Random.nextFloat().coerceIn(0.12f, 0.88f), Random.nextFloat().coerceIn(0.12f, 0.88f))
            }) {
            drawCircle(Color(0xFF333333), radius = 22f, center = Offset(size.width * target.x, size.height * target.y))
            drawCircle(Red, radius = 13f, center = Offset(size.width * target.x, size.height * target.y))
            drawCircle(White, radius = 3f, center = Offset(size.width * target.x, size.height * target.y))
        }
        Spacer(Modifier.height(9.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("TOQUES: $shots", color = Muted, fontSize = 11.sp)
            Spacer(Modifier.weight(1f))
            Text("ALVOS: $hits", color = Red, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(12.dp))
            Text("REINICIAR", color = White, fontSize = 10.sp, modifier = Modifier.clickable { hits = 0; shots = 0; target = Offset(.5f,.5f) })
        }
    }
}


@Composable
fun BilliardPage(
    angle: Float,
    onAngle: (Float) -> Unit,
    force: Float,
    onForce: (Float) -> Unit,
    cueLevel: Int,
    onCueLevel: (Int) -> Unit
) {
    val radians = Math.toRadians(angle.toDouble())
    val dx = kotlin.math.cos(radians).toFloat()
    val dy = kotlin.math.sin(radians).toFloat()
    // Modelo ilustrativo: potência e nível do taco alteram o alcance estimado.
    val cuePower = 0.65f + cueLevel * 0.07f
    val travel = (force / 100f) * cuePower
    val objectTravel = (travel * 0.82f).coerceIn(0.12f, 0.88f)

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("8 BALL • LINHA DE MIRA", color = White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Text("Simulador independente de trajetória — não se conecta ao jogo.",
                color = Muted, fontSize = 10.sp)
        }
        item {
            Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(16.dp)).padding(12.dp)) {
                Canvas(Modifier.fillMaxWidth().height(250.dp)) {
                    val left = size.width * 0.07f
                    val top = size.height * 0.10f
                    val tableW = size.width * 0.86f
                    val tableH = size.height * 0.80f
                    drawRoundRect(
                        color = Color(0xFF14583E),
                        topLeft = Offset(left, top),
                        size = androidx.compose.ui.geometry.Size(tableW, tableH),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(18f)
                    )
                    val start = Offset(left + tableW * 0.22f, top + tableH * 0.52f)
                    val target = Offset(left + tableW * 0.58f, top + tableH * 0.52f)
                    val aimEnd = Offset(
                        start.x + dx * tableW * (0.25f + travel * 0.60f),
                        start.y + dy * tableH * (0.25f + travel * 0.60f)
                    )
                    val hitEnd = Offset(
                        target.x + dx * tableW * objectTravel,
                        target.y + dy * tableH * objectTravel
                    )
                    // Linha branca: trajetória prevista da bola branca até o contato.
                    drawLine(Color.White.copy(alpha = 0.95f), start, target, strokeWidth = 3.5f)
                    // Linha vermelha: direção estimada da bola alvo após a colisão.
                    drawLine(Red, target, hitEnd, strokeWidth = 3.5f)
                    // Extensão pontilhada da mira para visualização de ângulo.
                    drawLine(
                        Color.White.copy(alpha = 0.55f), start, aimEnd,
                        strokeWidth = 1.5f,
                        pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(9f, 8f))
                    )
                    drawCircle(Color.White, radius = 11f, center = start)
                    drawCircle(Color(0xFFFFD54F), radius = 11f, center = target)
                    drawCircle(Color(0xFF171717), radius = 4f, center = start)
                    drawCircle(Color(0xFF171717), radius = 4f, center = target)
                    // Bolsas ilustrativas
                    listOf(
                        Offset(left, top), Offset(left + tableW / 2, top), Offset(left + tableW, top),
                        Offset(left, top + tableH), Offset(left + tableW / 2, top + tableH),
                        Offset(left + tableW, top + tableH)
                    ).forEach { drawCircle(Color.Black, radius = 10f, center = it) }
                }
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(9.dp).background(Color.White, CircleShape))
                    Spacer(Modifier.width(6.dp))
                    Text("Bola branca", color = Muted, fontSize = 10.sp)
                    Spacer(Modifier.width(14.dp))
                    Box(Modifier.size(9.dp).background(Red, CircleShape))
                    Spacer(Modifier.width(6.dp))
                    Text("Projeção da bola alvo", color = Muted, fontSize = 10.sp)
                }
            }
        }
        item {
            SliderSetting("Ângulo da tacada: ${angle.toInt()}°", angle + 45f, { onAngle(it - 45f) })
        }
        item {
            SliderSetting("Força da tacada: ${force.toInt()}%", force, onForce)
        }
        item {
            Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(15.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("NÍVEL DO TACO", color = White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.weight(1f))
                    Text("$cueLevel / 10", color = Red, fontWeight = FontWeight.Bold)
                }
                Slider(value = cueLevel.toFloat(), onValueChange = { onCueLevel(it.toInt().coerceIn(1, 10)) },
                    valueRange = 1f..10f, steps = 8)
            }
        }
        item {
            Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(15.dp)) {
                Text("PREVISÃO DO MODELO", color = Red, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text("Alcance estimado: ${(travel * 100).toInt()}% da escala",
                    color = White, fontSize = 13.sp)
                Text("A força e o nível do taco alteram a distância simulada. Colisões, efeito, atrito e tabelas reais do jogo não são reproduzidos com precisão.",
                    color = Muted, fontSize = 10.sp)
            }
        }
    }
}
