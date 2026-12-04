package com.lab.practicacomposedlr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Tema personalizado con tonos grises
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF495057),
                    onPrimary = Color.White,
                    primaryContainer = Color(0xFFE9ECEF),
                    onPrimaryContainer = Color(0xFF212529),
                    surface = Color(0xFFF8F9FA),
                    onSurface = Color(0xFF212529),
                    background = Color(0xFFFFFFFF),
                    onBackground = Color(0xFF212529)
                )
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PantallaPerfil()
                }
            }
        }
    }
}

// Paso 3: Componente Text estilizado
@Composable
fun TextoEstilizado() {
    Text(
        text = "Mi primera app con Compose",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        fontStyle = FontStyle.Italic,
        color = Color(0xFF495057)
    )
}

// Paso 4: Organizar con Column, Row y Box
@Composable
fun Distribucion() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Elemento 1")
        Text("Elemento 2")
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("A")
            Text("B")
            Text("C")
        }
        Box(contentAlignment = Alignment.Center) {
            Text("Fondo", fontSize = 40.sp, color = Color.LightGray)
            Text("Frente", color = Color.DarkGray)
        }
    }
}

// Paso 5: Modifier: ajustar tamaño, margen y fondo
@Composable
fun ConModifier() {
    Text(
        text = "Texto con fondo",
        modifier = Modifier
            .padding(16.dp)
            .background(Color.LightGray)
            .padding(12.dp)
    )
}

// Paso 6: Button y estado ("Boton que cuenta" y botón de reinicio)
@Composable
fun Contador() {
    var cuenta by remember { mutableStateOf(0) }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Cuenta: $cuenta", fontSize = 18.sp, fontWeight = FontWeight.Medium, color = Color(0xFF343A40))
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(top = 4.dp)
        ) {
            Button(
                onClick = { cuenta++ },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF495057))
            ) {
                Text("Boton que cuenta")
            }
            Button(
                onClick = { cuenta = 0 },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6C757D))
            ) {
                Text("Reiniciar")
            }
        }
    }
}

// Paso 7: TextField: capturar texto (con validación isNotBlank)
@Composable
fun FormularioNombre() {
    var nombre by remember { mutableStateOf("") }
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Escribe tu comentario o estado") },
            modifier = Modifier.fillMaxWidth()
        )
        if (nombre.isNotBlank()) {
            Text("Comentario: $nombre", modifier = Modifier.padding(top = 8.dp), fontStyle = FontStyle.Italic, color = Color(0xFF495057))
        }
    }
}

// Paso 8: Image (foto de perfil circular usando Fotodeperfil.jpg)
@Composable
fun FotoPerfil() {
    Image(
        painter = painterResource(id = R.drawable.fotodeperfil),
        contentDescription = "Foto de perfil",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(100.dp)
            .clip(CircleShape)
            .background(Color(0xFFE9ECEF))
    )
}

// Paso 9: Card: agrupar contenido
@Composable
fun TarjetaInfo(titulo: String, descripcion: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FA)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(titulo, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF212529))
            Text(descripcion, fontSize = 14.sp, color = Color(0xFF6C757D))
        }
    }
}

// Paso 10: LazyColumn con las materias indicadas en la práctica (Programación, Bases de datos, Redes, Matemáticas, Inglés)
@Composable
fun ListaMaterias() {
    val materias = listOf("Programación", "Bases de datos", "Redes", "Matemáticas", "Inglés")
    
    Column(modifier = Modifier.fillMaxWidth()) {
        Text("Materias:", fontWeight = FontWeight.Bold, color = Color(0xFF343A40), modifier = Modifier.padding(bottom = 4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(materias) { materia ->
                    TarjetaInfo(titulo = materia, descripcion = "Materia del semestre")
                }
            }
        }
    }
}

// Reto Final: Pantalla de perfil
@Composable
fun PantallaPerfil() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        FotoPerfil()
        Text("Yes", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF212529))
        
        FormularioNombre()
        
        Contador()
        
        ListaMaterias()
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaPerfilPreview() {
    MaterialTheme {
        PantallaPerfil()
    }
}
