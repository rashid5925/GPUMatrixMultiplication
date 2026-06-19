package com.roding.gpumatrixmultiplication

import android.content.res.AssetManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.roding.gpumatrixmultiplication.ui.theme.GPUMatrixMultiplicationTheme
import kotlin.system.measureTimeMillis

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val assetManager = this.assets

        setContent {
            GPUMatrixMultiplicationTheme {
                var listMatrix by remember { mutableStateOf<List<List<Float>>>(emptyList()) }
                var executionTimeText by remember { mutableStateOf("") }
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Button(onClick = {
                            var textFromCpp = ""
                            val jniTime = measureTimeMillis {
                                textFromCpp = stringFromJNI(assetManager)
                            }

                            val totalTime = measureTimeMillis {
                                listMatrix = parseMatrixString(textFromCpp)
                            } + jniTime

                            executionTimeText = "JNI Call: ${jniTime}ms | Total Time: ${totalTime}ms"
                        }) {
                            Text(text = "Compute Matrix Multiplication")
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        if (executionTimeText.isNotEmpty()) {
                            Text(
                                text = executionTimeText,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.DarkGray
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        if (listMatrix.isNotEmpty()) {
                            ShowMatrix(matrix = listMatrix)
                        } else {
                            Text(text = "No data computed yet", fontSize = 16.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }

    }

    private fun parseMatrixString(text: String): List<List<Float>> {
        val listArray = text.split("\n")
        val listMatrix = mutableListOf<List<Float>>()
        for (i in listArray.indices) {
            if (listArray[i].isBlank()) continue
            val list = listArray[i].split(",")
            val listFloat = mutableListOf<Float>()
            for (j in list.indices) {
                listFloat.add(list[j].toFloatOrNull() ?: 0.0f)
            }
            listMatrix.add(listFloat)
        }
        return listMatrix
    }

    external fun stringFromJNI(assetManager: AssetManager): String

    companion object {
      init {
         System.loadLibrary("gpumatrixmultiplication")
      }
    }
}

@Composable
fun ShowMatrix(matrix: List<List<Float>>, modifier: Modifier = Modifier) {
    val verticalScrollState = rememberScrollState()
    val horizontalScrollState = rememberScrollState()
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .border(2.dp, Color.Black)
                .padding(8.dp)
                .verticalScroll(verticalScrollState)
                .horizontalScroll(horizontalScrollState),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            matrix.forEach { row ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    row.forEach { cell ->
                        Text(
                            text = cell.toString(),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.width(72.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GPUMatrixMultiplicationTheme {
        ShowMatrix(mutableListOf<List<Float>>())
    }
}