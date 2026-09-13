package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                InformacionPersonal()
            }
        }
    }
}

@Composable
fun InformacionPersonal(modifier: Modifier = Modifier) {
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(R.drawable.foto),
            contentDescription = "Foto de perfil",
            modifier = Modifier
                .size(140.dp)
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            text = "Vielka Borja Roldán",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        Text(
            text = "Estudiante de Software - ULEAM",
            fontSize = 16.sp,
        )

        Spacer(
            modifier = Modifier.height(90.dp)
        )

        InformacionContacto()
    }
}

@Composable
fun InformacionContacto() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.phone_svgrepo_com),
                contentDescription = "Número de teléfono",
                modifier = Modifier.size(24.dp),
                tint = Color(0xFF3F51B5)
            )

            Spacer(
                modifier = Modifier.size(12.dp)
            )

            Text(
                text = "0960795115",
                fontSize = 16.sp
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.mail_svgrepo_com),
                contentDescription = "Coreeo Institucional",
                modifier = Modifier.size(24.dp),
                tint = Color(0xFF3F51B5)
            )

            Spacer(
                modifier = Modifier.size(12.dp)
            )

            Text(
                text = "e1314387265@live.uleam.edu.ec",
                fontSize = 16.sp
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.github_svgrepo_com),
                contentDescription = "GitHub",
                modifier = Modifier.size(24.dp),
                tint = Color(0xFF3F51B5)
            )

            Spacer(
                modifier = Modifier.size(12.dp)
            )

            Text(
                text = "vielkab",
                fontSize = 16.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        InformacionPersonal()
    }
}