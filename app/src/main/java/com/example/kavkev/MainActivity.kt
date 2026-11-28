package com.example.kavkev

import android.os.Bundle
import android.content.ContentValues
import android.content.Intent
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.widget.Toast
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.DecimalFormat

data class Product(val name: String, val unit: String, val price: Double, val category: String)

private val products = listOf(
    // Основные позиции ассортимента — в порядке накладной
    Product("Классика", "шт", 85.0, "Сэндвичи и фастфуд"),
    Product("Ассорти", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("Сэндвич Майонез", "шт", 85.0, "Сэндвичи и фастфуд"),
    Product("Сэндвич Кетчуп", "шт", 85.0, "Сэндвичи и фастфуд"),
    Product("Chicken гриль", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("Хот-дог", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("Сэндвич Искендер", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("Сэндвич с курицей", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("Сэндвич Чеддер", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("Сэндвич с говяжьей котлетой", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("Сэндвич с куриной котлетой", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("Сэндвич Цезарь", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("KAV бургер", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("KEB бургер", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("Сэндвич кебаб", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("Сэндвич кебаб острый", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("CHICKEN BURGER", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("CHICKEN BURGER острый", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("Шеф бургер", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("Шаверма (курица)", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("Шаверма (котлета)", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("Шаверма (мясо)", "шт", 100.0, "Сэндвичи и фастфуд"),
    Product("Панини (курицей)", "шт", 100.0, "Сэндвичи и фастфуд"),

    Product("Яйцо фасованное", "уп", 140.0, "Яйца, сметана и масло"),
    Product("Яйцо 1 категория", "шт", 13.0, "Яйца, сметана и масло"),
    Product("Яйцо 2 категория (белое)", "шт", 11.5, "Яйца, сметана и масло"),
    Product("Яйцо гигант", "шт", 13.5, "Яйца, сметана и масло"),
    Product("Яйцо 3 категория (40–50 г)", "шт", 10.0, "Яйца, сметана и масло"),
    Product("Яйцо 2 категория (крем)", "шт", 12.0, "Яйца, сметана и масло"),
    Product("Сметана 15% (450 г)", "шт", 60.0, "Яйца, сметана и масло"),
    Product("Сметана 20% (450 г)", "шт", 65.0, "Яйца, сметана и масло"),
    Product("Сметана 15% (180 г)", "шт", 40.0, "Яйца, сметана и масло"),
    Product("Сметана пакет", "шт", 35.0, "Яйца, сметана и масло"),
    Product("Масло сливочное (банка)", "шт", 150.0, "Яйца, сметана и масло"),
    Product("Масло сливочное", "кг", 690.0, "Яйца, сметана и масло"),

    Product("Чечел в ассортименте", "кг", 850.0, "Сыры"),
    Product("Сыр колбасный", "кг", 550.0, "Сыры"),
    Product("Сыр колбасный вакуум", "кг", 570.0, "Сыры"),
    Product("Сыр диетический", "кг", 730.0, "Сыры"),
    Product("Сыр Fitness", "кг", 730.0, "Сыры"),
    Product("Сыр сулугуни", "кг", 760.0, "Сыры"),
    Product("Голландский сливочный Чуйский", "кг", 780.0, "Сыры"),
    Product("Сыр гр. сл. кр. желтый", "кг", 840.0, "Сыры"),
    Product("Сыр Голландский Особый", "кг", 760.0, "Сыры"),
    Product("Голландский сливочный Премиум", "кг", 860.0, "Сыры"),
    Product("Сыр Ландберг", "кг", 870.0, "Сыры")
)

private fun money(value: Double): String = DecimalFormat("#,##0.##").format(value)


private fun exportPriceList(
    context: android.content.Context,
    quantities: Map<String, String>,
    storeName: String,
    customerName: String,
    phone: String,
    paymentMethod: String
): String {
    val purchased = products.mapNotNull { product ->
        val quantity = quantities[product.name]?.toDoubleOrNull() ?: 0.0
        if (quantity > 0.0) Triple(product, quantity, quantity * product.price) else null
    }
    if (purchased.isEmpty()) {
        throw IllegalStateException("Сначала добавьте количество хотя бы одного товара")
    }

    val now = Date()
    val timestamp = SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.getDefault()).format(now)
    val displayDate = SimpleDateFormat("dd.MM.yyyy HH:mm:ss", Locale.getDefault()).format(now)
    val fileName = "KAV_KEV_Order_$timestamp.pdf"
    val document = PdfDocument()
    val pageWidth = 595
    val pageHeight = 842
    val margin = 36f
    val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 19f
        typeface = android.graphics.Typeface.create("sans-serif", android.graphics.Typeface.BOLD)
    }
    val headingPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 12f
        typeface = android.graphics.Typeface.create("sans-serif", android.graphics.Typeface.BOLD)
    }
    val bodyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { textSize = 9.5f }
    val smallPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { textSize = 8.5f }
    val totalPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = 13f
        typeface = android.graphics.Typeface.create("sans-serif", android.graphics.Typeface.BOLD)
    }
    val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        strokeWidth = 0.7f
        color = android.graphics.Color.LTGRAY
    }

    var pageNumber = 0
    var page: PdfDocument.Page? = null
    var canvas: android.graphics.Canvas? = null
    var y = 0f

    fun startPage() {
        pageNumber++
        page = document.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create())
        canvas = page!!.canvas
        y = 42f
        if (pageNumber == 1) {
            canvas!!.drawText("KAV&KEV — СОСТАВ ЗАКАЗА", margin, y, titlePaint)
            y += 22f
            if (storeName.isNotBlank()) {
                val safeStoreName = if (storeName.length > 65) storeName.take(62) + "..." else storeName
                canvas!!.drawText("Магазин: $safeStoreName", margin, y, headingPaint)
                y += 18f
            }
            canvas!!.drawText("Дата и время: $displayDate", margin, y, smallPaint)
            y += 15f
            canvas!!.drawText("Клиент: $customerName", margin, y, smallPaint)
            y += 15f
            canvas!!.drawText("Телефон: $phone", margin, y, smallPaint)
            y += 15f
            canvas!!.drawText("Способ оплаты: $paymentMethod", margin, y, smallPaint)
            y += 18f
        } else {
            canvas!!.drawText("KAV&KEV — СОСТАВ ЗАКАЗА (продолжение)", margin, y, headingPaint)
            y += 22f
        }
        canvas!!.drawText("Товар", margin, y, headingPaint)
        canvas!!.drawText("Кол-во", 330f, y, headingPaint)
        canvas!!.drawText("Цена", 405f, y, headingPaint)
        canvas!!.drawText("Сумма", 490f, y, headingPaint)
        y += 8f
        canvas!!.drawLine(margin, y, pageWidth - margin, y, linePaint)
        y += 15f
    }

    fun finishPage() {
        page?.let { document.finishPage(it) }
        page = null
        canvas = null
    }

    try {
        startPage()
        val groups = listOf("Сэндвичи и фастфуд", "Яйца, сметана и масло", "Сыры")
        groups.forEach { group ->
            val groupItems = purchased.filter { it.first.category == group }
            if (groupItems.isNotEmpty()) {
                if (y > pageHeight - 75) {
                    finishPage()
                    startPage()
                }
                canvas!!.drawText(group, margin, y, headingPaint)
                y += 18f

                groupItems.forEach { (product, quantity, lineTotal) ->
                    if (y > pageHeight - 55) {
                        finishPage()
                        startPage()
                    }
                    val qtyText = money(quantity) + " " + product.unit
                    val namePaint = Paint(bodyPaint).apply { textSize = 8.5f }
                    val availableNameWidth = 205f
                    val nameLines = mutableListOf<String>()
                    var remaining = product.name
                    while (remaining.isNotEmpty()) {
                        val count = namePaint.breakText(remaining, true, availableNameWidth, null)
                        val safeCount = count.coerceAtLeast(1)
                        nameLines.add(remaining.substring(0, safeCount))
                        remaining = remaining.substring(safeCount)
                    }
                    nameLines.forEachIndexed { index, line ->
                        canvas!!.drawText(line, margin, y + index * 11f, namePaint)
                    }
                    canvas!!.drawText(qtyText, 330f, y, bodyPaint)
                    canvas!!.drawText(money(product.price), 405f, y, bodyPaint)
                    canvas!!.drawText(money(lineTotal), 490f, y, bodyPaint)
                    y += maxOf(17f, nameLines.size * 11f + 5f)
                    canvas!!.drawLine(margin, y - 5f, pageWidth - margin, y - 5f, linePaint)
                }
                y += 10f
            }
        }

        val orderTotal = purchased.sumOf { it.third }
        if (y > pageHeight - 65) {
            finishPage()
            startPage()
        }
        y += 6f
        canvas!!.drawText("Позиций: ${purchased.size}", margin, y, bodyPaint)
        y += 22f
        canvas!!.drawText("ИТОГО: ${money(orderTotal)} сом", margin, y, totalPaint)
        canvas!!.drawText("Сформировано приложением KAV&KEV", margin, pageHeight - 25f, smallPaint)
        finishPage()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val values = ContentValues().apply {
                put(MediaStore.Downloads.DISPLAY_NAME, fileName)
                put(MediaStore.Downloads.MIME_TYPE, "application/pdf")
                put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/KAVKEV")
            }
            val uri = context.contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
                ?: throw IllegalStateException("Не удалось создать файл")
            context.contentResolver.openOutputStream(uri)?.use { document.writeTo(it) }
                ?: throw IllegalStateException("Не удалось записать файл")
            return "Заказ сохранён в Загрузки/KAVKEV/$fileName"
        } else {
            val dir = File(context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "KAVKEV")
            if (!dir.exists()) dir.mkdirs()
            val file = File(dir, fileName)
            FileOutputStream(file).use { document.writeTo(it) }
            return "Заказ сохранён: ${file.absolutePath}"
        }
    } finally {
        document.close()
    }
}


private fun shareOrder(
    context: android.content.Context,
    quantities: Map<String, String>,
    storeName: String,
    customerName: String,
    phone: String
) {
    val purchased = products.mapNotNull { product ->
        val quantity = quantities[product.name]?.toDoubleOrNull() ?: 0.0
        if (quantity > 0.0) Triple(product, quantity, quantity * product.price) else null
    }
    if (purchased.isEmpty()) {
        Toast.makeText(context, "Добавьте товары в заказ", Toast.LENGTH_SHORT).show()
        return
    }
    val date = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(Date())
    val message = buildString {
        appendLine("ЗАКАЗ")
        if (storeName.isNotBlank()) appendLine("Магазин: $storeName")
        appendLine("Дата и время: $date")
        appendLine("Клиент: $customerName")
        appendLine("Телефон: $phone")
        appendLine()
        purchased.forEach { (product, quantity, lineTotal) ->
            appendLine("${product.name} — ${money(quantity)} ${product.unit} × ${money(product.price)} = ${money(lineTotal)} сом")
        }
        appendLine()
        append("ИТОГО: ${money(purchased.sumOf { it.third })} сом")
    }
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, message)
    }
    context.startActivity(Intent.createChooser(intent, "Поделиться заказом"))
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { CalculatorScreen() } }
    }
}

@Composable
fun CalculatorScreen() {
    val quantities = remember { mutableStateMapOf<String, String>() }
    var storeName by remember { mutableStateOf("") }
    val context = androidx.compose.ui.platform.LocalContext.current
    val focusManager = LocalFocusManager.current
    val preferences = remember { context.getSharedPreferences("kavkev_profile", android.content.Context.MODE_PRIVATE) }
    var customerName by remember { mutableStateOf(preferences.getString("customer_name", "") ?: "") }
    var phone by remember { mutableStateOf(preferences.getString("phone", "") ?: "") }
    var showProfileDialog by remember { mutableStateOf(customerName.isBlank() || phone.isBlank()) }
    var showPaymentDialog by remember { mutableStateOf(false) }
    var paymentMethod by remember { mutableStateOf("Наличка") }
    val categories = listOf("Сэндвичи и фастфуд", "Яйца, сметана и масло", "Сыры")
    val expanded = remember {
        mutableStateMapOf(
            "Сэндвичи и фастфуд" to true,
            "Яйца, сметана и масло" to true,
            "Сыры" to true
        )
    }
    val total = products.sumOf { p -> (quantities[p.name]?.toDoubleOrNull() ?: 0.0) * p.price }

    Scaffold(
        bottomBar = {
            Surface(shadowElevation = 8.dp, color = MaterialTheme.colorScheme.surface) {
                Column(Modifier.fillMaxWidth().padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("ИТОГО", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text("${money(total)} сом", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    }
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = {
                            shareOrder(context, quantities.toMap(), storeName.trim(), customerName, phone)
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Поделиться заказом")
                    }
                    Spacer(Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(onClick = { quantities.clear() }, modifier = Modifier.weight(1f)) {
                            Text("Очистить")
                        }
                        Button(onClick = {
                            if (customerName.isBlank() || phone.isBlank()) {
                                showProfileDialog = true
                            } else if (total <= 0.0) {
                                Toast.makeText(context, "Добавьте товары в заказ", Toast.LENGTH_SHORT).show()
                            } else {
                                showPaymentDialog = true
                            }
                        }, modifier = Modifier.weight(1f)) {
                            Text("Заказать")
                        }
                    }
                }
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            OutlinedTextField(
                value = storeName, onValueChange = { storeName = it },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
                label = { Text("Название магазина") },
                placeholder = { Text("Введите название магазина") },
                singleLine = true
            )
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 8.dp, bottom = 12.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                items(categories, key = { it }) { group ->
                    val groupProducts = products.filter {
                        it.category == group
                    }
                    if (groupProducts.isNotEmpty()) {
                        val isExpanded = expanded[group] ?: true
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth()
                                    .clickable { expanded[group] = !isExpanded }
                                    .padding(horizontal = 12.dp, vertical = 9.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(Modifier.weight(1f)) {
                                    Text(group, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                                    Text("${groupProducts.size} товаров", fontSize = 12.sp, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = .75f))
                                }
                                if (group == "Сэндвичи и фастфуд" && !isExpanded) {
                                    val assortQty = quantities["Ассорти"] ?: ""
                                    val assortCount = assortQty.toIntOrNull() ?: 0
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text("Ассорти", fontSize = 12.sp, fontWeight = FontWeight.Medium)
                                        FilledTonalButton(
                                            onClick = { quantities["Ассорти"] = (assortCount - 1).coerceAtLeast(0).let { if (it == 0) "" else it.toString() } },
                                            contentPadding = PaddingValues(horizontal = 8.dp),
                                            modifier = Modifier.height(34.dp)
                                        ) { Text("−") }
                                        Text(assortQty.ifEmpty { "0" }, modifier = Modifier.padding(horizontal = 7.dp), fontWeight = FontWeight.Bold)
                                        FilledTonalButton(
                                            onClick = { quantities["Ассорти"] = (assortCount + 1).toString() },
                                            contentPadding = PaddingValues(horizontal = 8.dp),
                                            modifier = Modifier.height(34.dp)
                                        ) { Text("+") }
                                    }
                                }
                                Text(if (isExpanded) "⌄" else "›", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                            }
                        }
                        if (isExpanded) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                groupProducts.forEach { product ->
                                    val qty = quantities[product.name] ?: ""
                                    val count = qty.toDoubleOrNull() ?: 0.0
                                    Card(
                                        shape = RoundedCornerShape(14.dp),
                                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                                    ) {
                                        Column(Modifier.fillMaxWidth().padding(horizontal = 9.dp, vertical = 6.dp)) {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Column(Modifier.weight(1f)) {
                                                    Text(product.name, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                                                    Text("${money(product.price)} сом / ${product.unit}", color = MaterialTheme.colorScheme.primary, fontSize = 13.sp)
                                                }
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    FilledTonalButton(
                                                        onClick = {
                                                            val next = (count - 1.0).coerceAtLeast(0.0)
                                                            quantities[product.name] = if (next == 0.0) "" else next.toString().removeSuffix(".0")
                                                        },
                                                        contentPadding = PaddingValues(horizontal = 12.dp),
                                                        modifier = Modifier.height(38.dp)
                                                    ) { Text("−", fontSize = 20.sp) }
                                                    BasicTextField(
                                                        value = qty,
                                                        onValueChange = { value ->
                                                            val isSandwich = product.category == "Сэндвичи и фастфуд"
                                                            val valid = if (isSandwich) value.matches(Regex("\\d*"))
                                                                        else value.matches(Regex("\\d*(\\.\\d*)?"))
                                                            if (valid) quantities[product.name] = value
                                                        },
                                                        modifier = Modifier.width(48.dp).padding(horizontal = 5.dp),
                                                        singleLine = true,
                                                        keyboardOptions = KeyboardOptions(
                                                            keyboardType = KeyboardType.Number,
                                                            imeAction = ImeAction.Next
                                                        ),
                                                        keyboardActions = KeyboardActions(
                                                            onNext = { focusManager.moveFocus(FocusDirection.Down) }
                                                        ),
                                                        decorationBox = { inner ->
                                                            Box(contentAlignment = Alignment.Center) {
                                                                if (qty.isEmpty()) Text("0", color = MaterialTheme.colorScheme.onSurfaceVariant)
                                                                inner()
                                                            }
                                                        }
                                                    )
                                                    FilledTonalButton(
                                                        onClick = { quantities[product.name] = (count + 1.0).toString().removeSuffix(".0") },
                                                        contentPadding = PaddingValues(horizontal = 12.dp),
                                                        modifier = Modifier.height(38.dp)
                                                    ) { Text("+", fontSize = 20.sp) }
                                                }
                                            }
                                            if (count > 0) {
                                                Spacer(Modifier.height(3.dp))
                                                Text(
                                                    "Сумма: ${money(count * product.price)} сом",
                                                    fontWeight = FontWeight.Medium,
                                                    modifier = Modifier.align(Alignment.End)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showProfileDialog) {
        AlertDialog(
            onDismissRequest = { if (customerName.isNotBlank() && phone.isNotBlank()) showProfileDialog = false },
            title = { Text("Данные клиента") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = customerName, onValueChange = { customerName = it }, label = { Text("Имя и фамилия") }, singleLine = true)
                    OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Номер телефона") }, singleLine = true)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (customerName.isNotBlank() && phone.isNotBlank()) {
                        preferences.edit().putString("customer_name", customerName.trim()).putString("phone", phone.trim()).apply()
                        customerName = customerName.trim()
                        phone = phone.trim()
                        showProfileDialog = false
                    } else Toast.makeText(context, "Заполните имя и номер телефона", Toast.LENGTH_SHORT).show()
                }) { Text("Сохранить") }
            }
        )
    }

    if (showPaymentDialog) {
        AlertDialog(
            onDismissRequest = { showPaymentDialog = false },
            title = { Text("Способ оплаты") },
            text = {
                Column {
                    listOf("Долг", "Оптима", "Наличка").forEach { option ->
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().clickable { paymentMethod = option }.padding(vertical = 5.dp)) {
                            RadioButton(selected = paymentMethod == option, onClick = { paymentMethod = option })
                            Text(option)
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    try {
                        val message = exportPriceList(
                            context = context,
                            quantities = quantities.toMap(),
                            storeName = storeName.trim(),
                            customerName = customerName,
                            phone = phone,
                            paymentMethod = paymentMethod
                        )
                        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                        showPaymentDialog = false
                        quantities.clear()
                    } catch (e: Exception) {
                        Toast.makeText(context, "Не удалось оформить заказ: ${e.message}", Toast.LENGTH_LONG).show()
                    }
                }) { Text("Подтвердить заказ") }
            },
            dismissButton = { TextButton(onClick = { showPaymentDialog = false }) { Text("Отмена") } }
        )
    }
}
