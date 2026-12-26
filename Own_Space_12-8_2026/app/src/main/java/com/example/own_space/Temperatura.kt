import android.graphics.Paint
import android.health.connect.datatypes.units.Temperature
import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home


import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
@Composable
fun Temperatura(navController: NavController){
    var context = LocalContext.current
Box(modifier = Modifier
    .fillMaxSize()
    .background(Color(0xff171923)))
{
    Card(modifier = Modifier .fillMaxSize() .padding(12.dp),
        shape = RoundedCornerShape(23.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Blue, contentColor = Color.White)){



 Box(modifier = Modifier .fillMaxSize() .padding(12.dp)) {
     Column(modifier = Modifier
         .padding(32.dp)
         , verticalArrangement = Arrangement.spacedBy(15.dp)) {
         //show_arch(100f)
         Spacer(Modifier.width(20.dp))
         show_msg("Carga: ${rememberBatteryState(context).carga}")
         show_msg("Corriente: ${rememberBatteryState(context).corriente}")
         show_msg("Average de Corriente : ${rememberBatteryState(context).corrienteMedia}")

          }//AQUI TERMINA EL COLUMN


 Row(modifier = Modifier
     .fillMaxWidth()
     .clip(RoundedCornerShape(123.dp))
     .background(Color(0xff171923))
     .align(Alignment.BottomCenter)
     .padding(22.dp)

   ){
     IconButton(modifier = Modifier.size(25.dp),onClick = {navController.navigate("Main_Page")}){
     Icon(
         imageVector = Icons.Filled.Home,
         contentDescription = "Icon",
         tint = Color.White,
         modifier = Modifier.size(25.dp)
     )}
     Spacer(Modifier.width(250.dp))
     IconButton(modifier = Modifier.size(25.dp),onClick = {navController.navigate("Temperatura")}){
         Icon(
             imageVector = Icons.Filled.Repeat,
             contentDescription = "Icon",
             tint = Color.White,
             modifier = Modifier.size(25.dp)
         )}


 }
 }    //AQUI TERMINA EL BOX
    }



}//AQUI TERMINA EL BOX
}