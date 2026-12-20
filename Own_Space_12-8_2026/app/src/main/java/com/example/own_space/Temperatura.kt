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
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
@Composable
fun Temperatura(navController: NavController){
Box(modifier = Modifier
    .fillMaxSize()
    .background(Color(0xff171923)))
{
    Card(modifier = Modifier .fillMaxSize() .padding(12.dp),
        shape = RoundedCornerShape(23.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Blue, contentColor = Color.White)){



 Box(modifier = Modifier .fillMaxSize() .padding(12.dp)) {
     Column(modifier = Modifier.padding(32.dp)) {
         show_msg("Esto solo es un ejemplo")

          }//AQUI TERMINA EL COLUMN


 Row(modifier = Modifier
     .fillMaxWidth()
     .background(Color(0xff171923))
     .clip(RoundedCornerShape(123.dp))
     .align(Alignment.BottomCenter)
     .padding(22.dp)

   ){
     show_msg("Esto solo es un ejemplo")

 }
 }    //AQUI TERMINA EL BOX
    }



}//AQUI TERMINA EL BOX
}