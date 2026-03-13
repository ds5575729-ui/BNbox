
package com.MainActivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier


class MainActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HomeScreen()
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun HomeScreen() {
        var expend by remember { mutableStateOf(false) }
        var showName by remember { mutableStateOf("") }
        var list = listOf<String>("Deepak", "Mukesh", "Abhishek", "Rajat ")
        Box(
            Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            ExposedDropdownMenuBox(
                expanded = expend,
                onExpandedChange = {
                    expend = !expend
                }
            ) {
                OutlinedTextField(
                    value = showName,
                    onValueChange = { },
                    singleLine = true,
                    readOnly = true,
                    label = {
                        Text("Select Name")
                    },
                    modifier = Modifier.fillMaxWidth().menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = expend,
                    onDismissRequest = { expend = false }
                ) {
                    list.forEach { item ->
                        DropdownMenuItem(
                            text = {
                                Text(item)
                            },
                            onClick = {
                                showName = item
                                expend = false
                            }
                        )
                    }
                }

            }
        }
    }

    @Composable
    fun ProfileScreen() {
        Box(
            Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Profile, Screen")
        }

    }

    @Composable
    fun SettingScreen() {
        Box(
            Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Setting Screen")
        }

    }
}
