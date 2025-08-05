package com.example.studentsemester_registration

import android.media.tv.TvContract.Programs
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    RegistrationForm()
                }
            }
        }
    }
}

@Composable
fun RegistrationForm() {
    // Input state variables
    var name by remember { mutableStateOf("") }
    var studentId by remember { mutableStateOf("") }

    val years = listOf("1st Year", "2nd Year", "3rd Year", "4th Year","5th Year")
    var selectedYear by remember { mutableStateOf(years[0]) }
    var yearExpanded by remember { mutableStateOf(false) }

    val semesters = listOf("Semester I", "Semester II")
    var selectedSemester by remember { mutableStateOf(semesters[0]) }
    var semesterExpanded by remember { mutableStateOf(false) }

    val Programs = listOf("BE IT", "BE WRE", "BE Civil", "BE ICE")
    var selectedCourse by remember { mutableStateOf(Programs[0]) }
    var courseExpanded by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(WindowInsets.safeDrawing.asPaddingValues())
            .padding(24.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Student Semester Registration",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Student Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = studentId,
            onValueChange = { studentId = it },
            label = { Text("Student ID") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Year Dropdown
        Text("Select Year")
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(onClick = { yearExpanded = true }, modifier = Modifier.fillMaxWidth()) {
                Text(selectedYear)
            }

            DropdownMenu(
                expanded = yearExpanded,
                onDismissRequest = { yearExpanded = false }
            ) {
                years.forEach { year ->
                    DropdownMenuItem(
                        text = { Text(year) },
                        onClick = {
                            selectedYear = year
                            yearExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Semester Dropdown
        Text("Select Semester")
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(onClick = { semesterExpanded = true }, modifier = Modifier.fillMaxWidth()) {
                Text(selectedSemester)
            }

            DropdownMenu(
                expanded = semesterExpanded,
                onDismissRequest = { semesterExpanded = false }
            ) {
                semesters.forEach { semester ->
                    DropdownMenuItem(
                        text = { Text(semester) },
                        onClick = {
                            selectedSemester = semester
                            semesterExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Course Dropdown
        Text("Select Course")
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(onClick = { courseExpanded = true }, modifier = Modifier.fillMaxWidth()) {
                Text(selectedCourse)
            }

            DropdownMenu(
                expanded = courseExpanded,
                onDismissRequest = { courseExpanded = false }
            ) {
                Programs.forEach { course ->
                    DropdownMenuItem(
                        text = { Text(course) },
                        onClick = {
                            selectedCourse = course
                            courseExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = {
                // Submit logic
            }) {
                Text("Submit")
            }

            Button(onClick = {
                // Reset logic
                name = ""
                studentId = ""
                selectedYear = years[0]
                selectedSemester = semesters[0]
                selectedCourse = Programs[0]
            }) {
                Text("Reset")
            }

            Button(onClick = {
                // Cancel logic
            }) {
                Text("Cancel")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistrationFormPreview() {
    MaterialTheme {
        RegistrationForm()
    }
}
