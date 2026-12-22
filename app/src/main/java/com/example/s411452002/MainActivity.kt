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

@Composable
fun ExamScreen(modifier: Modifier = Modifier) {
    var prompt by remember { mutableStateOf("上下捲動，點選動物") }
    var message by remember { mutableStateOf(hint) }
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
                }) { Text("辨識") }
                Button(onClick = {
                }) { Text("清除") }
                Text(message, Modifier.weight(1f).padding(top = 6.dp))
            }
            Canvas(
                Modifier.fillMaxWidth().weight(1f).border(2.dp, Color.Blue)
            ) {
            }
        }
    }
}
