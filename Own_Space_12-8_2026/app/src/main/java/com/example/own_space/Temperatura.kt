import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController

@Composable
fun Temperatura(navController : NavController){
    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xFF171923)
        )){
        Custom_Cards(onClick = {navController.navigate("Main_Page")},"Test","prueba","esto es solo una prueba",Color.Blue, Icons.Default.Home)

}
}