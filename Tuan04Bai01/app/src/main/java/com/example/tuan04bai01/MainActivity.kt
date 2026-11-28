@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.tuan04bai01   // TODO: giữ nguyên dòng package mà Android Studio đã tạo cho project của bạn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import coil.compose.AsyncImage
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.math.cos
import kotlin.math.sin

// ======================= MÀU SẮC =======================
private val Blue = Color(0xFF2196F3)
private val CardBlue = Color(0xFFBBDEFB)
private val CardRed = Color(0xFFF8B4B4)
private val BlockLight = Color(0xFF9DB8F2)
private val BlockDark = Color(0xFF4A86F0)

// ======================= DỮ LIỆU CÁC THÀNH PHẦN =======================
private data class Comp(val id: String, val title: String, val desc: String, val group: String)

private val allComponents = listOf(
    Comp("text", "Text", "Displays text", "Display"),
    Comp("image", "Image", "Displays an image", "Display"),
    Comp("textfield", "TextField", "Input field for text", "Input"),
    Comp("password", "PasswordField", "Input field for passwords", "Input"),
    Comp("toggle", "Toggle", "On/off switch", "Input"),
    Comp("slider", "Slider", "Selects a value from a range", "Input"),
    Comp("datepicker", "DatePicker", "Selects a date and time", "Input"),
    Comp("button", "Button", "Triggers an action when tapped", "Selection"),
    Comp("checkbox", "Checkbox", "Selects one or multiple options", "Selection"),
    Comp("radio", "RadioButton", "Selects a single option", "Selection"),
    Comp("picker", "Picker", "Selects a value from a list", "Selection"),
    Comp("navview", "NavigationView", "Navigation container with title and back button", "Navigation"),
    Comp("tabbar", "TabBar", "Switches between main sections", "Navigation"),
    Comp("menu", "Menu", "Shows a menu with multiple actions", "Navigation"),
    Comp("list", "List", "Displays a list of items", "Content"),
    Comp("card", "Card", "Container with content and style", "Content"),
    Comp("divider", "Divider", "Separates content into sections", "Content"),
    Comp("column", "Column", "Arranges elements vertically", "Layout"),
    Comp("row", "Row", "Arranges elements horizontally", "Layout"),
)

// Màn hình "UI Components List" chỉ hiện một số mục như trong thiết kế
private val listGroups = listOf(
    "Display" to listOf("text", "image"),
    "Input" to listOf("textfield", "password"),
    "Layout" to listOf("column", "row"),
)

private const val IMAGE_URL =
    "https://giaothongvantaitphcm.edu.vn/wp-content/uploads/2025/01/Logo-GTVT.png"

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

// ======================= NAVIGATIO~N =======================
@Composable
fun AppNav() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "welcome") {
        composable("welcome") {
            WelcomeScreen(onReady = { nav.navigate("list") })
        }
        composable("list") {
            ListScreen(
                onOpen = { nav.navigate("detail/$it") },
                onExplore = { nav.navigate("explore") }
            )
        }
        composable("explore") {
            ExploreScreen(
                onBack = { nav.popBackStack() },
                onOpen = { nav.navigate("detail/$it") }
            )
        }
        composable(
            route = "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { entry ->
            val id = entry.arguments?.getString("id") ?: ""
            DetailScreen(id = id, onBack = { nav.popBackStack() })
        }
    }
}

// ======================= THÀNH PHẦN DÙNG CHUNG =======================
    @Composable
private fun TopBar(title: String, onBack: (() -> Unit)?) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        if (onBack != null) {
            IconButton(onClick = onBack, modifier = Modifier.align(Alignment.CenterStart)) {
                Text("←", color = Blue, fontSize = 24.sp)
            }
        }
        Text(title, color = Blue, fontSize = 20.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun GroupHeader(text: String) {
    Text(
        text = text,
        fontWeight = FontWeight.Medium,
        modifier = Modifier.padding(top = 16.dp, bottom = 6.dp)
    )
}

@Composable
private fun ItemCard(title: String, desc: String, color: Color = CardBlue, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(color)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp)
    ) {
        Text(title, fontWeight = FontWeight.SemiBold)
        Text(desc, fontSize = 13.sp)
    }
}

@Composable
private fun Block(color: Color, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .height(52.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(color)
    )
}

// ======================= MÀN HÌNH 1: WELCOME =======================
@Composable
fun WelcomeScreen(onReady: () -> Unit) {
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
            Spacer(Modifier.height(32.dp))
            Text("Jetpack Compose", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Spacer(Modifier.height(12.dp))
            Text(
                text = "Jetpack Compose is a modern UI toolkit for building native Android " +
                        "applications using a declarative programming approach.",
                fontSize = 13.sp,
                textAlign = TextAlign.Center,
                color = Color.DarkGray
            )
        }
        Button(
            onClick = onReady,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(26.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Blue)
        ) {
            Text("I'm ready", fontSize = 16.sp, fontWeight = FontWeight.Medium)
        }
    }
}

/** Logo lục giác vẽ bằng Canvas (mô phỏng logo Jetpack Compose). */
@Composable
private fun ComposeLogo() {
    Canvas(modifier = Modifier.size(130.dp)) {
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

// ======================= MÀN HÌNH 2: UI COMPONENTS LIST =======================
@Composable
fun ListScreen(onOpen: (String) -> Unit, onExplore: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        TopBar("UI Components List", null)
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 16.dp)
        ) {
            listGroups.forEach { (group, ids) ->
                GroupHeader(group)
                ids.forEach { id ->
                    val c = allComponents.first { it.id == id }
                    ItemCard(c.title, c.desc) { onOpen(c.id) }
                }
            }
            Spacer(Modifier.height(12.dp))
            ItemCard("Tự tìm hiểu", "Tìm ra tất cả các thành phần UI Cơ bản", CardRed, onExplore)
            Spacer(Modifier.height(16.dp))
        }
    }
}

// ======================= MÀN HÌNH: TỰ TÌM HIỂU (TẤT CẢ THÀNH PHẦN) =======================
@Composable
fun ExploreScreen(onBack: () -> Unit, onOpen: (String) -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        TopBar("Tất cả thành phần UI", onBack)
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 16.dp)
        ) {
            allComponents.groupBy { it.group }.forEach { (group, items) ->
                GroupHeader(group)
                items.forEach { c -> ItemCard(c.title, c.desc) { onOpen(c.id) } }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

// ======================= MÀN HÌNH 3: CHI TIẾT =======================
@Composable
fun DetailScreen(id: String, onBack: () -> Unit) {
    val comp = allComponents.firstOrNull { it.id == id }
    val title = when (id) {
        "text" -> "Text Detail"
        "image" -> "Images"
        "row" -> "Row Layout"
        "column" -> "Column Layout"
        else -> comp?.title ?: "Detail"
    }
    Column(modifier = Modifier.fillMaxSize()) {
        TopBar(title, onBack)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            when (id) {
                "text" -> TextDemo()
                "image" -> ImageDemo()
                "textfield" -> TextFieldDemo()
                "password" -> PasswordDemo()
                "toggle" -> ToggleDemo()
                "slider" -> SliderDemo()
                "datepicker" -> DatePickerDemo()
                "button" -> ButtonDemo()
                "checkbox" -> CheckboxDemo()
                "radio" -> RadioDemo()
                "picker" -> PickerDemo()
                "navview" -> NavViewDemo()
                "tabbar" -> TabBarDemo()
                "menu" -> MenuDemo()
                "list" -> ListDemo()
                "card" -> CardDemo()
                "divider" -> DividerDemo()
                "column" -> ColumnDemo()
                "row" -> RowDemo()
            }
        }
    }
}

// ---------- Text ----------
@Composable
private fun TextDemo() {
    val styled = buildAnnotatedString {
        append("The ")
        withStyle(SpanStyle(textDecoration = TextDecoration.LineThrough)) { append("quick") }
        append(" ")
        withStyle(SpanStyle(color = Color(0xFFD2780A), fontSize = 38.sp)) { append("Brown") }
        append("\nfox ")
        withStyle(SpanStyle(letterSpacing = 6.sp)) { append("jumps") }
        append(" ")
        withStyle(SpanStyle(fontWeight = FontWeight.Bold, fontStyle = FontStyle.Italic)) { append("over") }
        append("\n")
        withStyle(SpanStyle(textDecoration = TextDecoration.Underline)) { append("the") }
        append(" ")
        withStyle(SpanStyle(fontFamily = FontFamily.Cursive, fontStyle = FontStyle.Italic)) { append("lazy") }
        append(" dog.")
    }
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Text(styled, fontSize = 28.sp, lineHeight = 46.sp)
        Spacer(Modifier.height(16.dp))
        HorizontalDivider()
    }
}

// ---------- Image ----------
@Composable
private fun ImageDemo() {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        PhotoCard(R.drawable.anh_utii)
        Spacer(Modifier.height(8.dp))
        Text(IMAGE_URL, fontSize = 11.sp, textAlign = TextAlign.Center,
            textDecoration = TextDecoration.Underline)
        Spacer(Modifier.height(24.dp))
        PhotoCard(R.drawable.anh_cityview)
        Spacer(Modifier.height(8.dp))
        Text("In app", fontSize = 12.sp)
    }
}

@Composable
private fun PhotoCard(id: Int) {
    Image(
        painter = painterResource(id),
        contentDescription = null,
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)),
        contentScale = ContentScale.FillWidth   // giữ đúng tỉ lệ ảnh
    )
}

// ---------- TextField ----------
@Composable
private fun TextFieldDemo() {
    var text by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Thông tin nhập") },
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )
        Spacer(Modifier.height(10.dp))
        // Tự động cập nhật theo nội dung TextField
        Text(
            text = if (text.isEmpty()) "Tự động cập nhật dữ liệu theo textfield" else text,
            color = Color.Red,
            fontSize = 13.sp,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
    }
}

// ---------- PasswordField ----------
@Composable
private fun PasswordDemo() {
    var pass by remember { mutableStateOf("") }
    var show by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        OutlinedTextField(
            value = pass,
            onValueChange = { pass = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Nhập mật khẩu") },
            shape = RoundedCornerShape(12.dp),
            singleLine = true,
            visualTransformation = if (show) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                TextButton(onClick = { show = !show }) { Text(if (show) "Ẩn" else "Hiện") }
            }
        )
        Spacer(Modifier.height(10.dp))
        Text("Độ dài mật khẩu: ${pass.length} ký tự", fontSize = 13.sp, color = Color.Gray)
    }
}

// ---------- Toggle ----------
@Composable
private fun ToggleDemo() {
    var on by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(checked = on, onCheckedChange = { on = it })
            Spacer(Modifier.size(12.dp))
            Text(if (on) "Đang BẬT" else "Đang TẮT", fontSize = 18.sp)
        }
    }
}

// ---------- Slider ----------
@Composable
private fun SliderDemo() {
    var value by remember { mutableStateOf(30f) }
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Text("Giá trị: ${value.toInt()}", fontSize = 18.sp)
        Slider(value = value, onValueChange = { value = it }, valueRange = 0f..100f)
    }
}

// ---------- DatePicker ----------
@Composable
private fun DatePickerDemo() {
    val state = rememberDatePickerState()
    val fmt = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }
    Column(Modifier.verticalScroll(rememberScrollState())) {
        DatePicker(state = state)
        val picked = state.selectedDateMillis?.let { fmt.format(Date(it)) } ?: "Chưa chọn"
        Text("Ngày đã chọn: $picked", fontSize = 16.sp, modifier = Modifier.padding(16.dp))
    }
}

// ---------- Button ----------
@Composable
private fun ButtonDemo() {
    var count by remember { mutableIntStateOf(0) }
    Column(
        Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { count++ }) { Text("Button") }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = { count++ }) { Text("OutlinedButton") }
        Spacer(Modifier.height(8.dp))
        TextButton(onClick = { count++ }) { Text("TextButton") }
        Spacer(Modifier.height(16.dp))
        Text("Đã bấm: $count lần", fontSize = 18.sp)
    }
}

// ---------- Checkbox ----------
@Composable
private fun CheckboxDemo() {
    val names = listOf("Kotlin", "Java", "Dart")
    val checked = remember { mutableStateListOf(false, false, false) }
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        names.forEachIndexed { i, name ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = checked[i], onCheckedChange = { checked[i] = it })
                Text(name, fontSize = 18.sp)
            }
        }
        Spacer(Modifier.height(12.dp))
        val chosen = names.filterIndexed { i, _ -> checked[i] }
        Text("Đã chọn: ${if (chosen.isEmpty()) "(chưa chọn)" else chosen.joinToString(", ")}")
    }
}

// ---------- RadioButton ----------
@Composable
private fun RadioDemo() {
    val options = listOf("Nam", "Nữ", "Khác")
    var selected by remember { mutableStateOf(options[0]) }
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        options.forEach { opt ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = selected == opt, onClick = { selected = opt })
                Text(opt, fontSize = 18.sp)
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("Đã chọn: $selected")
    }
}

// ---------- Picker ----------
@Composable
private fun PickerDemo() {
    val cities = listOf("TP. Hồ Chí Minh", "Hà Nội", "Đà Nẵng", "Cần Thơ")
    var expanded by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf(cities[0]) }
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Text("Chọn thành phố:")
        Box {
            OutlinedButton(onClick = { expanded = true }) { Text(selected) }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                cities.forEach { city ->
                    DropdownMenuItem(
                        text = { Text(city) },
                        onClick = { selected = city; expanded = false }
                    )
                }
            }
        }
    }
}

// ---------- NavigationView ----------
@Composable
private fun NavViewDemo() {
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Text(
            "Chính màn hình này là ví dụ của NavigationView: có thanh tiêu đề phía trên " +
                    "và nút Back (mũi tên) để quay lại màn hình trước, được tạo bằng " +
                    "NavHost + NavController.",
            fontSize = 16.sp,
            lineHeight = 24.sp
        )
    }
}

// ---------- TabBar ----------
@Composable
private fun TabBarDemo() {
    val tabs = listOf("Trang chủ", "Tìm kiếm", "Cá nhân")
    var selected by remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = selected) {
            tabs.forEachIndexed { i, t ->
                Tab(selected = selected == i, onClick = { selected = i }, text = { Text(t) })
            }
        }
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Nội dung tab: ${tabs[selected]}", fontSize = 18.sp)
        }
    }
}

// ---------- Menu ----------
@Composable
private fun MenuDemo() {
    val actions = listOf("Sao chép", "Chia sẻ", "Xóa")
    var expanded by remember { mutableStateOf(false) }
    var last by remember { mutableStateOf("(chưa chọn)") }
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Box {
            Button(onClick = { expanded = true }) { Text("Mở Menu") }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                actions.forEach { a ->
                    DropdownMenuItem(text = { Text(a) }, onClick = { last = a; expanded = false })
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Text("Hành động vừa chọn: $last")
    }
}

// ---------- List ----------
@Composable
private fun ListDemo() {
    LazyColumn(Modifier.fillMaxSize()) {
        items(30) { i ->
            Text("Mục số ${i + 1}", modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp))
            HorizontalDivider()
        }
    }
}

// ---------- Card ----------
@Composable
private fun CardDemo() {
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("Tiêu đề Card", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(Modifier.height(6.dp))
                Text("Card là khung chứa nội dung có bo góc và nền riêng.")
            }
        }
    }
}

// ---------- Divider ----------
@Composable
private fun DividerDemo() {
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center) {
        Text("Phần 1", fontSize = 18.sp)
        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
        Text("Phần 2", fontSize = 18.sp)
    }
}

// ---------- Column ----------
@Composable
private fun ColumnDemo() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Block(BlockLight, Modifier.fillMaxWidth())
        Block(BlockDark, Modifier.fillMaxWidth())
        Block(BlockLight, Modifier.fillMaxWidth())
        Block(BlockDark, Modifier.fillMaxWidth())
    }
}

// ---------- Row (lưới 4 hàng x 3 cột như thiết kế) ----------
@Composable
private fun RowDemo() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        repeat(4) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Block(BlockLight, Modifier.weight(1f))
                Block(BlockDark, Modifier.weight(1f))
                Block(BlockLight, Modifier.weight(1f))
            }
        }
    }
}
