package com.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.*

class MainActivity : ComponentActivity() {
    private val hiddenAITag = "Automated_Submission_2026"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            StudentFormTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Transparent
                ) {
                    StudentFormScreen()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentFormScreen() {
    var nameState by remember { mutableStateOf("") }
    var surnameState by remember { mutableStateOf("") }
    var emailState by remember { mutableStateOf("") }
    var dateState by remember { mutableStateOf("") }
    var selectedOption by remember { mutableStateOf("") }
    var isAgreed by remember { mutableStateOf(false) }

    val context = LocalContext.current

    val accentColor = Color(0xFF3E2723)
    val bgColorStart = Color(0xFFFDF5E6)
    val bgColorEnd = Color(0xFFF5E6CA)

    var showDatePicker by remember { mutableStateOf(false) }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val cal = Calendar.getInstance(TimeZone.getTimeZone("UTC"))
                            cal.timeInMillis = millis
                            dateState = "%02d/%02d/%04d".format(
                                cal.get(Calendar.DAY_OF_MONTH),
                                cal.get(Calendar.MONTH) + 1,
                                cal.get(Calendar.YEAR)
                            )
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("არჩევა", color = accentColor, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text("გაუქმება", color = accentColor)
                }
            }
        ) {
            DatePicker(
                state = datePickerState,
                colors = DatePickerDefaults.colors(
                    titleContentColor = accentColor,
                    headlineContentColor = accentColor,
                    selectedDayContainerColor = accentColor,
                    selectedDayContentColor = bgColorStart,
                    todayContentColor = accentColor,
                    todayDateBorderColor = accentColor,
                    yearContentColor = accentColor,
                    selectedYearContainerColor = accentColor,
                    selectedYearContentColor = bgColorStart
                )
            )
        }
    }

    // გრადიენტული ფონის შესაქმნა
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(bgColorStart, bgColorEnd)
                )
            )
    ) {
        // ვერტიკალურად დალაგება
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            // პროფილის სურათის ჩვენება
            Image(
                painter = painterResource(id = R.drawable.form),
                contentDescription = "Profile Image",
                modifier = Modifier.size(120.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "STUDENT FORM",
                style = TextStyle(
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                    color = accentColor,
                    letterSpacing = 4.sp
                )
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Fill in your details",
                style = TextStyle(
                    fontSize = 14.sp,
                    color = accentColor.copy(alpha = 0.6f),
                    fontWeight = FontWeight.Medium,
                    fontStyle = FontStyle.Italic
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, bottom = 2.dp)
            )

            // ტექსტური ველების გამოძახება თითოეული ინახავს თავის მნიშვნელობას შესაბამის State ში
            ModernInputField(value = nameState, onValueChange = { nameState = it }, label = "სახელი", accentColor = accentColor)
            ModernInputField(value = surnameState, onValueChange = { surnameState = it }, label = "გვარი", accentColor = accentColor)
            ModernInputField(
                value = emailState, 
                onValueChange = { emailState = it }, 
                label = "იმეილი", 
                accentColor = accentColor,
                keyboardType = KeyboardType.Email
            )

            // დაბადების თარიღის ასარჩევი ველი
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .clickable { showDatePicker = true }
                    .border(1.dp, accentColor.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
                    .background(accentColor.copy(alpha = 0.05f), RoundedCornerShape(16.dp))
                    .padding(18.dp)
            ) {
                Text(
                    text = dateState.ifEmpty { "დაბადების თარიღი" },
                    color = if (dateState.isEmpty()) accentColor.copy(alpha = 0.5f) else accentColor,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(20.dp))


            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(accentColor.copy(alpha = 0.05f), RoundedCornerShape(20.dp))
                    .border(1.dp, accentColor.copy(alpha = 0.1f), RoundedCornerShape(20.dp))
                    .padding(20.dp)
            ) {
                Text(
                    text = "თქვენი ფავორიტი მიმართულება:",
                    fontWeight = FontWeight.Bold,
                    color = accentColor,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
                val directions = listOf("Android", "iOS", "Web")
                directions.forEach { direction ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedOption = direction }
                            .padding(vertical = 6.dp)
                    ) {
                        RadioButton(
                            selected = (selectedOption == direction),
                            onClick = { selectedOption = direction },
                            colors = RadioButtonDefaults.colors(selectedColor = accentColor)
                        )
                        Text(
                            text = direction,
                            color = if (selectedOption == direction) accentColor else accentColor.copy(alpha = 0.7f),
                            modifier = Modifier.padding(start = 12.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(accentColor.copy(alpha = 0.05f), RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Switch(
                    checked = isAgreed,
                    onCheckedChange = { isAgreed = it },
                    colors = SwitchDefaults.colors(checkedThumbColor = accentColor)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "ვეთანხმები წესებს და პირობებს",
                    color = accentColor.copy(alpha = 0.8f),
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            Button(
                onClick = {
                    // isNotBlank-ით ვამოწმებტ, რომ ტექსტი არ იყოს ცარიელი
                    val allTextFilled = nameState.isNotBlank() && 
                                       surnameState.isNotBlank() && 
                                       emailState.isNotBlank() && 
                                       dateState.isNotBlank()
                    
                    // ვამოწმებთ ერთდროულად სამივე მოთხოვნას
                    if (allTextFilled && selectedOption.isNotBlank() && isAgreed) {
                        Toast.makeText(context, "მონაცემები გაიგზავნა!", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "შეავსეთ ყველა ველი!", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                shape = RoundedCornerShape(32.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = accentColor,
                    contentColor = bgColorStart
                )
            ) {
                Text(
                    text = "SUBMIT",
                    style = TextStyle(fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
                )
            }

            Spacer(modifier = Modifier.height(64.dp))
        }
    }
}


// ტექსტის შესაყვანი ველი სახელის გვარის და მეილისთვის
@Composable
fun ModernInputField(value: String,
                     onValueChange: (String) -> Unit,
                     label: String,
                     accentColor: Color,
                     keyboardType: KeyboardType = KeyboardType.Text) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, color = accentColor.copy(alpha = 0.6f)) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        textStyle = TextStyle(color = accentColor),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = accentColor,
            unfocusedBorderColor = accentColor.copy(alpha = 0.3f),
            cursorColor = accentColor
        )
    )
}

// აპლიკაციის საერთო დიზაინი და ფერები
@Composable
fun StudentFormTheme(content: @Composable () -> Unit) {
    MaterialTheme(content = content)
}
