package com.example.s411452002

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.s411452002.ui.theme.S411452002Theme
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            S411452002Theme {
                Scaffold(Modifier.fillMaxSize()) { padding ->
                    ExamScreen(Modifier.padding(padding))
                }
            }
        }
    }
}

private data class Animal(val image: Int, val name: String, val answer: String)
private val animals = listOf(
    Animal(R.drawable.fish, "幸福魚", "fish"),
    Animal(R.drawable.sheep, "喜樂羊", "sheep"),
    Animal(R.drawable.dove, "平安鴿", "dove")
)
private const val hint = "請在畫布塗鴉，再按「辨識」"
private data class Dot(val pos: Offset, val time: Long)

@Composable
fun ExamScreen(modifier: Modifier = Modifier) {
    var prompt by remember { mutableStateOf("上下捲動，點選動物") }
    var message by remember { mutableStateOf(hint) }
    val lines = remember { mutableStateListOf<List<Dot>>() }
    Row(modifier.fillMaxSize().padding(8.dp)) {
        Column(Modifier.fillMaxHeight().fillMaxWidth(0.25f)) {
            Text("動物塗鴉 (蔡承諺)")
            Spacer(Modifier.height(20.dp))
            Text(prompt)
            Spacer(Modifier.height(12.dp))
            Column(Modifier.weight(1f)
                .verticalScroll(rememberScrollState())
            ) {
                for (animal in animals) {
                    Image(
                        painterResource(animal.image),
                        contentDescription = animal.name,
                        modifier = Modifier.size(150.dp)
                            .clickable {
                                prompt = "請畫出 ${animal.name} (${animal.answer})"
                                message = hint
                            }
                    )
                }
            }
        }
        Column(Modifier.weight(1f).fillMaxHeight()) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = {
                    if (lines.isEmpty()) message = "請先塗鴉"
                }) { Text("辨識") }
                Button(onClick = {
                    lines.clear()
                    message = hint
                }) { Text("清除") }
                Text(message, Modifier.weight(1f).padding(top = 6.dp))
            }
            Canvas(
                Modifier.fillMaxWidth().weight(1f).border(2.dp, Color.Blue)
                    .clipToBounds()
                    .pointerInput(Unit) {
                        awaitEachGesture {
                            val down = awaitFirstDown()
                            down.consume()
                            message = hint
                            val line = mutableStateListOf(Dot(down.position, down.uptimeMillis))
                            lines.add(line)
                            while (true) {
                                val point = awaitPointerEvent().changes.firstOrNull { it.id == down.id }
                                    ?: break
                                if (point.position != line.last().pos) {
                                    line.add(Dot(point.position, point.uptimeMillis))
                                }
                                point.consume()
                                if (!point.pressed) break
                            }
                        }
                    }
            ) {
                val width = 3.dp.toPx()
                for (line in lines) {
                    drawCircle(Color.Black, width / 2, line.first().pos)
                    for (i in 1 until line.size) {
                        drawLine(Color.Black, line[i - 1].pos, line[i].pos, width)
                        drawCircle(Color.Black, width / 2, line[i].pos)
                    }
                }
            }
        }
    }
}
