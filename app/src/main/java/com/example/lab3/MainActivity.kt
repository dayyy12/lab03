package com.example.lab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import com.example.lab3.ui.theme.Lab3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab3Theme {
                // Usamos Scaffold para estructurar la pantalla y permitir el TopAppBar
                DemoScreenScaffold()
            }
        }
    }
}

@Composable
fun DemoSurfaceContenedor() {
    Surface(
        modifier = Modifier.padding(8.dp),
        color = Color(0xFFE0E0E0), // Gris claro para distinguir
        shape = RoundedCornerShape(4.dp)
    ) {
        Text("Contenedor: Surface", modifier = Modifier.padding(8.dp))
    }
}

@Composable
fun DemoLazyColumnContenedor() {
    Text("Contenedor: Lazy Column (Solo demo de texto)", modifier = Modifier.padding(horizontal = 8.dp))
}

@Composable
fun DemoScaffoldContenedor() {
    Text("Contenedor: Scaffold (Usado en el layout principal)", modifier = Modifier.padding(horizontal = 8.dp))
}

@Composable
fun DemoChipContenedor() {
    Text("Contenedor: Chip (Solo demo de texto)", modifier = Modifier.padding(horizontal = 8.dp))
}

@Composable
fun DemoAlertDialogControl() {
    var openDialog by remember { mutableStateOf(false) }

    Button(onClick = { openDialog = true }) {
        Text("Control: AlertDialog")
    }

    if (openDialog) {
        AlertDialog(
            onDismissRequest = { openDialog = false },
            title = { Text("Demo Alerta") },
            text = { Text("Esto es un control AlertDialog.") },
            confirmButton = {
                Button(onClick = { openDialog = false }) {
                    Text("Cerrar")
                }
            }
        )
    }
}

@Composable
fun DemoCardControl() {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 8.dp)
    ) {
        Text("Contenedor: Card", modifier = Modifier.padding(12.dp))
    }
}

@Composable
fun DemoCheckboxControl() {
    Row(
        modifier = Modifier.padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = true, onCheckedChange = {})
        Spacer(modifier = Modifier.width(8.dp))
        Text("Control: Checkbox")
    }
}

@Composable
fun DemoFloatingActionButtonControl() {
    FloatingActionButton(onClick = { /* Acción */ }, modifier = Modifier.padding(horizontal = 8.dp)) {
        Icon(Icons.Filled.Add, contentDescription = "Añadir")
    }
    Text("Control: FloatingActionButton", modifier = Modifier.padding(horizontal = 8.dp))
}


@Composable
fun DemoIconControl() {
    Row(
        modifier = Modifier.padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Filled.Info,
            contentDescription = "Información",
            tint = Color.Blue
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text("Control: Icon")
    }
}

@Composable
fun DemoImageControl() {
    Text("Control: Image (Solo demo de texto)", modifier = Modifier.padding(horizontal = 8.dp))
}

@Composable
fun DemoProgressBarControl() {
    Column(modifier = Modifier.padding(horizontal = 8.dp)) {
        Text("Control: ProgressBar (50%)")
        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(progress = 0.5f, modifier = Modifier.fillMaxWidth())
    }
}

@Composable
fun DemoRadioButtonControl() {
    var selected by remember { mutableStateOf(false) }
    Row(
        modifier = Modifier.padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = selected, onClick = { selected = !selected })
        Spacer(modifier = Modifier.width(8.dp))
        Text("Control: RadioButton")
    }
}

@Composable
fun DemoSliderControl() {
    var sliderPosition by remember { mutableStateOf(0.5f) }
    Column(modifier = Modifier.padding(horizontal = 8.dp)) {
        Text("Control: Slider (${"%.2f".format(sliderPosition)})")
        Slider(
            value = sliderPosition,
            onValueChange = { sliderPosition = it },
            valueRange = 0f..1f
        )
    }
}

@Composable
fun DemoTextFieldControl() {
    var text by remember { mutableStateOf("Texto Simple") }

    TextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("Control: TextField") },
        modifier = Modifier.padding(horizontal = 8.dp)
    )
}

@Composable
fun DemoSpacerControl() {
    Spacer(modifier = Modifier.height(16.dp))
    Divider(modifier = Modifier.padding(horizontal = 8.dp)) // Usamos un Divider para visualizar el Spacer
    Text(
        "Control: Spacer (línea arriba)",
        modifier = Modifier.padding(horizontal = 8.dp)
    )
}

@Composable
fun DemoSwitchControl() {
    Row(
        modifier = Modifier.padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Switch(checked = false, onCheckedChange = {})
        Spacer(modifier = Modifier.width(8.dp))
        Text("Control: Switch")
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun DemoTopAppBarControl() {
    TopAppBar(
        title = { Text("Control: TopAppBar") }
    )
}

@Composable
fun DemoDividerControl() {
    Divider(modifier = Modifier.padding(horizontal = 8.dp))
    Text("Control: Divider (línea arriba)", modifier = Modifier.padding(horizontal = 8.dp))
}

@Composable
fun DemoOutlinedTextFieldControl() {
    var text by remember { mutableStateOf("Texto Outline") }
    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("Control: OutlinedTextField") },
        modifier = Modifier.padding(horizontal = 8.dp)
    )
}

@Composable
fun DemoTabRowControl() {
    var selectedTabIndex by remember { mutableStateOf(0) }
    TabRow(selectedTabIndex = selectedTabIndex) {
        Button(onClick = { selectedTabIndex = 0 }) { Text("Tab 1") }
        Button(onClick = { selectedTabIndex = 1 }) { Text("Tab 2") }
    }
    Text("Control: TabRow (Usado arriba)", modifier = Modifier.padding(horizontal = 8.dp))
}


@Composable
fun DemoContenedorSimple(nombre: String) {
    Text(
        "Contenedor/Control: $nombre (Solo demo de texto)",
        modifier = Modifier.padding(horizontal = 8.dp)
    )
}

@Composable
fun DemoLayouts() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()), // ⬅️ Añadido el scroll aquí
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Exploración Completa de Componentes",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))

        // --- Contenedores ---
        DemoSurfaceContenedor()
        DemoLazyColumnContenedor()
        DemoContenedorSimple("LazyRow")
        DemoContenedorSimple("Grid / LazyVerticalGrid")
        DemoContenedorSimple("ConstraintLayout")
        DemoContenedorSimple("BackdropScaffold")
        DemoContenedorSimple("FlowRow")
        DemoContenedorSimple("FlowColumn")

        // --- Controles de Interacción y Data ---
        DemoCardControl()
        DemoAlertDialogControl() // Mostrará un botón que lanza el diálogo
        DemoFloatingActionButtonControl()
        DemoImageControl()
        DemoProgressBarControl()
        DemoSliderControl()
        DemoTextFieldControl()
        DemoOutlinedTextFieldControl()

        // --- Controles de Estado (Booleans) ---
        DemoCheckboxControl()
        DemoRadioButtonControl()
        DemoSwitchControl()

        // --- Controles de UI y Organización ---
        DemoIconControl()
        DemoSpacerControl()
        DemoDividerControl()
        DemoTabRowControl()

        // --- Controles de Navegación/Estructura ---
        DemoContenedorSimple("BottomNavigation")
        DemoContenedorSimple("NavigationRail")
        DemoContenedorSimple("Snackbar")
        DemoContenedorSimple("Tooltip")
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun DemoScreenScaffold() {
    Scaffold(
        topBar = { DemoTopAppBarControl() },
        modifier = Modifier.fillMaxSize()
    ) { paddingValues ->
        // Contenido principal de la aplicación (los demos)
        Column(modifier = Modifier.padding(paddingValues)) {
            DemoLayouts()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDemoLayouts() {
    Lab3Theme {
        DemoScreenScaffold()
    }
}