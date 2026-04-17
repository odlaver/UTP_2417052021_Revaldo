package com.example.utp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.utp.ui.theme.AppBackground
import com.example.utp.ui.theme.PinkCard
import com.example.utp.ui.theme.Pinky
import com.example.utp.ui.theme.TextDark
import com.example.utp.ui.theme.TextSoft
import com.example.utp.ui.theme.UTPTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UTPTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TugasScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

data class Tugas(
    val nama: String,
    val deskripsi: String,
    val imageRes: Int
)

object TugasSource {
    val tugasItem = listOf(
        Tugas("Pemrograman Web", "Mendesain UI/UX web dan menghubungkan backend dengan database.", R.drawable.web),
        Tugas("Logika", "Memahami gerbang logika, tabel kebenaran, dan algoritma dasar.", R.drawable.logika),
        Tugas("Teknologi Aplikasi Mobile", "Mempelajari dasar Jetpack Compose dan navigasi antar layar.", R.drawable.tam),
        Tugas("Dasar Pemrograman (C++)", "Memahami konsep pointer, array, dan struktur memori.", R.drawable.ddp)
    )
}

@Composable
fun TugasScreen(modifier: Modifier = Modifier) {
    var tugasTerpilih by remember { mutableStateOf<Tugas?>(null) }

    if (tugasTerpilih == null) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(AppBackground)
        ) {
            TugasHeader(
                totalTugas = TugasSource.tugasItem.size,
                selesai = 0
            )

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                items(TugasSource.tugasItem) { tugas ->
                    TugasCard(
                        tugas = tugas,
                        onClick = { tugasTerpilih = tugas }
                    )
                }
            }
        }
    } else {
        DetailTugasScreen(
            tugas = tugasTerpilih!!,
            onBackClick = { tugasTerpilih = null },
            onSelesaiClick = { tugasTerpilih = null }
        )
    }
}

@Composable
fun TugasHeader(totalTugas: Int, selesai: Int) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Pinky)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Check",
                    tint = Pinky
                )
            }

            Column(modifier = Modifier.padding(start = 12.dp)) {
                Text(
                    text = "Daftar Tugas Kuliah",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "6 tugas belum selesai",
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun TugasCard(
    tugas: Tugas,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = PinkCard),
        onClick = onClick
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Image(
                painter = painterResource(id = tugas.imageRes),
                contentDescription = tugas.nama,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .background(Color.White)
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = tugas.nama,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = tugas.deskripsi,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSoft,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Pinky)
            ) {
                Text(
                    text = "Tandai Sudah Selesai",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
fun DetailTugasScreen(
    tugas: Tugas,
    onBackClick: () -> Unit,
    onSelesaiClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppBackground)
            .padding(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Pinky)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "<",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(end = 12.dp)
                )

                Column {
                    Text(
                        text = "Detail Tugas",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = tugas.nama,
                        color = Color.White,
                        fontSize = 16.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
        ) {
            Image(
                painter = painterResource(id = tugas.imageRes),
                contentDescription = tugas.nama,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = tugas.nama,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = TextDark
        )

        Spacer(modifier = Modifier)

        Text(
            text = "Status = Belum Selesai",
        )

        Spacer(modifier = Modifier.height(20.dp))
            Column(modifier = Modifier) {
                Text(
                    text = "Deskripsi Tugas",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = tugas.deskripsi,
                    color = TextSoft,
                    fontSize = 15.sp,
                    lineHeight = 22.sp
                )
            }


        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = onBackClick,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = PinkCard),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Kembali",
                    color = Pinky
                )
            }

            Button(
                onClick = onSelesaiClick,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Pinky),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Tandai Selesai",
                    color = Color.White
                )
            }
        }
    }
}
