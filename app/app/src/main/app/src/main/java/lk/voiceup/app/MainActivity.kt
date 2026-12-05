
package lk.voiceup.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF10243A)
private val Gold = Color(0xFFE5B84B)
private val PageBackground = Color(0xFFF4F6FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VoiceUpApp()
        }
    }
}

@Composable
fun VoiceUpApp() {
    var selectedPage by remember { mutableStateOf("මුල් පිටුව") }

    MaterialTheme {
        Scaffold(
            containerColor = PageBackground,
            bottomBar = {
                NavigationBar(
                    containerColor = Color.White
                ) {
                    listOf("මුල් පිටුව", "පැමිණිල්ල", "තොරතුරු").forEach { page ->
                        NavigationBarItem(
                            selected = selectedPage == page,
                            onClick = { selectedPage = page },
                            icon = {
                                Text(
                                    when (page) {
                                        "මුල් පිටුව" -> "⌂"
                                        "පැමිණිල්ල" -> "✉"
                                        else -> "ℹ"
                                    },
                                    fontSize = 21.sp
                                )
                            },
                            label = { Text(page) }
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Navy)
                        .padding(22.dp)
                ) {
                    Text(
                        "VOICE UP",
                        color = Gold,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "ඔබේ හඬ අපට කියන්න",
                        color = Color.White,
                        fontSize = 15.sp
                    )
                }

                when (selectedPage) {
                    "මුල් පිටුව" -> HomePage(
                        onComplaint = { selectedPage = "පැමිණිල්ල" }
                    )
                    "පැමිණිල්ල" -> ComplaintPage()
                    else -> InfoPage()
                }
            }
        }
    }
}

@Composable
fun HomePage(onComplaint: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "VOICE UP සේවාව වෙත ඔබව සාදරයෙන් පිළිගනිමු!",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Navy
        )

        Text(
            "ඔබගේ ගැටලු, යෝජනා සහ අදහස් අප වෙත ඉදිරිපත් කරන්න.",
            fontSize = 15.sp,
            color = Color.DarkGray
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Navy),
            shape = RoundedCornerShape(18.dp)
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    "ඔබේ හඬට වටිනාකමක්!",
                    color = Gold,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "ඔබගේ අදහස් සහ ගැටලු නිවැරදි බලධාරීන් වෙත යොමු කිරීමට VOICE UP සහාය වේ.",
                    color = Color.White,
                    fontSize = 15.sp
                )
            }
        }

        Button(
            onClick = onComplaint,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Gold
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                "පැමිණිල්ලක් ඉදිරිපත් කරන්න",
                color = Navy,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ComplaintPage() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            "පැමිණිල්ලක් ඉදිරිපත් කරන්න",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Navy
        )

        Text(
            "මෙය මූලික ආදර්ශ තිරයකි. දත්ත යැවීමේ පහසුකම ඊළඟ අදියරේදී සම්බන්ධ කරමු.",
            fontSize = 14.sp
        )

        var name by remember { mutableStateOf("") }
        var complaint by remember { mutableStateOf("") }

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("ඔබගේ නම") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = complaint,
            onValueChange = { complaint = it },
            label = { Text("ඔබගේ පැමිණිල්ල") },
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
        )

        Button(
            onClick = { },
            enabled = name.isNotBlank() && complaint.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("ඉදිරිපත් කරන්න")
        }
    }
}

@Composable
fun InfoPage() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Text(
            "VOICE UP\n\nඔබේ හඬ අපට කියන්න\n\nමහජන අදහස් සහ පැමිණිලි ඉදිරිපත් කිරීමේ සේවාව.",
            fontSize = 18.sp,
            color = Navy,
            textAlign = TextAlign.Center
        )
    }
}
