package com.example.tuan04th   // TODO: giữ nguyên dòng package mà Android Studio đã tạo cho project của bạn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

// ======================= CẤU HÌNH =======================
// Số lượng item theo đề bài. Với "Column" thường, 1.000.000 item sẽ làm app đứng/crash
// (đó chính là điểm khác biệt với LazyColumn). Muốn thử an toàn hãy đổi thành 5_000.
private const val ITEM_COUNT = 1_000_000

private val Blue = Color(0xFF2196F3)
private val CardBlue = Color(0xFFBBDEFB)
private val Green = Color(0xFF4CAF50)
private val Orange = Color(0xFFFF9800)

// Dữ liệu "ngẫu nhiên": mỗi vị trí luôn ra cùng một câu trích dẫn
private val quotes = listOf(
    "The only way to do great work is to love what you do." to "Steve Jobs",
    "Stay hungry, stay foolish." to "Steve Jobs",
    "The best way to predict the future is to invent it." to "Alan Kay",
    "Whether you think you can or you think you can't, you're right." to "Henry Ford",
    "Well done is better than well said." to "Benjamin Franklin",
)

private fun quoteOf(index: Int): Pair<String, String> =
    quotes[Random(index).nextInt(quotes.size)]

/** 7 -> "07", 1000000 -> "1.000.000" */
private fun formatIndex(i: Int): String =
    if (i < 100) "%02d".format(i)
    else i.toString().reversed().chunked(3).joinToString(".").reversed()

// ======================= ACTIVITY =======================
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
                    AppNav()
                }
            }
        }
    }
}

// ======================= NAVIGATION =======================
// Root -> List(Lazy) -> Detail
// Detail -> List -> Root   (nút Back 2 lần)
// Detail -> Root           (nút BACK TO ROOT)
@Composable
fun AppNav() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "root") {

        composable("root") {
            RootScreen(
                onPush = { nav.navigate("list/true") },        // Thực hành 1
                onPractice2 = { nav.navigate("choose") }       // Thực hành 2
            )
        }

        composable("choose") {
            ChooseListTypeScreen(
                onColumn = { nav.navigate("list/false") },
                onLazy = { nav.navigate("list/true") }
            )
        }

        composable(
            route = "list/{lazy}",
            arguments = listOf(navArgument("lazy") { type = NavType.BoolType })
        ) { entry ->
            val lazy = entry.arguments?.getBoolean("lazy") ?: true
            ListScreen(
                useLazy = lazy,
                onBack = { nav.popBackStack() },
                onOpen = { index -> nav.navigate("detail/$index") }
            )
        }

        composable(
            route = "detail/{index}",
            arguments = listOf(navArgument("index") { type = NavType.IntType })
        ) { entry ->
            val index = entry.arguments?.getInt("index") ?: 1
            DetailScreen(
                index = index,
                onBack = { nav.popBackStack() },                 // Detail -> List
                onBackToRoot = { nav.popBackStack("root", false) } // Detail -> Root
            )
        }
    }
}

// ======================= THÀNH PHẦN DÙNG CHUNG =======================
@Composable
private fun BackButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(36.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Blue)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text("‹", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun TopBar(title: String, onBack: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        BackButton(onClick = onBack, modifier = Modifier.align(Alignment.CenterStart))
        Text(title, color = Blue, fontSize = 18.sp, fontWeight = FontWeight.Medium)
    }
}

/** Logo lục giác vẽ bằng Canvas (mô phỏng logo Jetpack Compose). */
@Composable
private fun ComposeLogo() {
    Canvas(modifier = Modifier.size(120.dp)) {
        val c = center
        fun hex(radius: Float, color: Color) {
            val p = Path()
            for (i in 0 until 6) {
                val a = Math.toRadians((60 * i - 90).toDouble())
                val x = c.x + radius * cos(a).toFloat()
                val y = c.y + radius * sin(a).toFloat()
                if (i == 0) p.moveTo(x, y) else p.lineTo(x, y)
            }
            p.close()
            drawPath(p, color)
        }
        val r = size.minDimension / 2
        hex(r, Color(0xFF3DDC84))
        hex(r * 0.82f, Color(0xFF4285F4))
        hex(r * 0.62f, Color(0xFF073042))
        hex(r * 0.36f, Color(0xFFD7F1FA))
    }
}

// ======================= MÀN HÌNH 1: ROOT =======================
@Composable
fun RootScreen(onPush: () -> Unit, onPractice2: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            ComposeLogo()
            Spacer(Modifier.height(28.dp))
            Text("Navigation", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Spacer(Modifier.height(12.dp))
            Text(
                text = "is a framework that simplifies the implementation of navigation " +
                        "between different UI components (activities, fragments, or " +
                        "composables) in an app",
                fontSize = 13.sp,
                textAlign = TextAlign.Center,
                color = Color.DarkGray
            )
        }
        Button(
            onClick = onPush,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(26.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Blue)
        ) {
            Text("PUSH", fontSize = 16.sp, fontWeight = FontWeight.Medium)
        }
        Spacer(Modifier.height(10.dp))
        OutlinedButton(
            onClick = onPractice2,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(24.dp)
        ) {
            Text("THỰC HÀNH 2: CHOOSE LIST TYPE", color = Blue, fontSize = 14.sp)
        }
    }
}

// ======================= THỰC HÀNH 2: CHOOSE LIST TYPE =======================
@Composable
fun ChooseListTypeScreen(onColumn: () -> Unit, onLazy: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        // Thanh tiêu đề xanh như thiết kế
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Blue)
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 18.dp)
        ) {
            Text("Choose List Type", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Medium)
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = onColumn,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Green)
            ) { Text("Column (1,000,000 items)") }

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = onLazy,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Orange)
            ) { Text("LazyColumn (1,000,000 items)") }
        }
    }
}

// ======================= MÀN HÌNH 2: LIST (LAZY) =======================
@Composable
fun ListScreen(useLazy: Boolean, onBack: () -> Unit, onOpen: (Int) -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        TopBar(if (useLazy) "LazyColumn" else "Column", onBack)

        if (useLazy) {
            // LazyColumn: chỉ tạo các item đang hiển thị trên màn hình -> mượt dù 1.000.000 item
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .navigationBarsPadding(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(ITEM_COUNT) { i ->
                    QuoteRow(index = i + 1, onClick = { onOpen(i + 1) })
                }
            }
        } else {
            // Column thường: tạo TẤT CẢ item cùng lúc -> rất nặng với 1.000.000 item
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .navigationBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                repeat(ITEM_COUNT) { i ->
                    QuoteRow(index = i + 1, onClick = { onOpen(i + 1) })
                }
            }
        }
    }
}

@Composable
private fun QuoteRow(index: Int, onClick: () -> Unit) {
    val (text, _) = quoteOf(index)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(CardBlue)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "${formatIndex(index)} | $text",
            fontSize = 12.sp,
            modifier = Modifier.weight(1f)
        )
        Spacer(Modifier.size(8.dp))
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            Text("›", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

// ======================= MÀN HÌNH 3: DETAIL =======================
@Composable
fun DetailScreen(index: Int, onBack: () -> Unit, onBackToRoot: () -> Unit) {
    val (text, author) = quoteOf(index)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding()
    ) {
        TopBar("Detail", onBack)

        Text(
            text = "\"$text\"",
            fontSize = 11.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 8.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 12.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Brush.verticalGradient(listOf(Color(0xFFA5D8FF), Blue)))
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "\"$text\"",
                fontSize = 26.sp,
                lineHeight = 36.sp,
                fontFamily = FontFamily.Monospace,
                textAlign = TextAlign.Center,
                color = Color(0xFF0D2B45)
            )
            Spacer(Modifier.height(12.dp))
            Text(author, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text("Mục số ${formatIndex(index)}", fontSize = 10.sp)
        }

        Button(
            onClick = onBackToRoot,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 12.dp)
                .height(52.dp),
            shape = RoundedCornerShape(26.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Blue)
        ) {
            Text("BACK TO ROOT", fontSize = 15.sp, fontWeight = FontWeight.Medium)
        }
    }
}
