import android.graphics.Bitmap
import android.graphics.Paint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.overscroll
import androidx.compose.foundation.rememberOverscrollEffect
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Accessibility
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.own_space.R


@Composable
fun Main_Paige(navController: NavController){

Box(modifier = Modifier.fillMaxSize()){
   Column(modifier = Modifier
       .fillMaxSize()
       .background(Color(0xFF171923))
       //.overscroll(rememberOverscrollEffect())
       .verticalScroll(rememberScrollState()),
       verticalArrangement = Arrangement.Center,
       horizontalAlignment = Alignment.CenterHorizontally
   ){
     Custom_Cards(
         onClick = {navController.navigate("Temperatura")},
         title="Temperatura",
         category = "Medir",
         description = "Parametros  Termicos y Estado de el Almacenamiento",
         color = Color(0xFF71370E),
         icon = Icons.Default.Thermostat)
       Custom_Cards(
           onClick = {navController.navigate("App_Flotante")},
           title="App Flotante",
           category = "accesiblilidad",
           description = "Habilite el floating App para lecturas directas",
           color = Color(0xFF71370E),
           icon = Icons.Default.Accessibility)


    Custom_Cards(
        onClick = {},
        title="Ultimo acceso a la configuracion de el Sistema",
        category = "systema",
        description = "Accede a las ultimas configuracions de el telefono",
        color = Color(0xFF71370E),
        icon = Icons.Default.Settings)

}


}
}//AQUI TERMINA EL COMPOSABLE