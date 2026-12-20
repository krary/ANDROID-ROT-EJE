import android.graphics.Canvas
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun show_msg(texto : String){
    var msg by remember{mutableStateOf("")}
    LaunchedEffect(Unit){
        texto.forEach { c ->
            msg += c.toString()
            delay(100)
        }
    }
    Text(msg,fontSize = 23.sp,fontWeight =  FontWeight.Bold,color = Color.White)
}
@Composable
fun show_arch(topAngle:Float){
    Canvas(modifier = Modifier.size(90.dp)){
        val stroke = 14.dp
        val borderStroke = stroke.toPx()
        val diametro = size.minDimension - borderStroke
        val radio = diametro / 2f
        val centro = Offset(size.width / 2f,size.height / 2f)

       drawArc(
           color = Color.DarkGray,
           startAngle = -90f,
           sweepAngle = 360f ,
           useCenter = false,
           size = Size(diametro,diametro),
           topLeft = Offset(centro.x - radio,centro.y - radio),
           style = Stroke( borderStroke)

       )
        drawArc(
           color = Color.Cyan,
           startAngle = -90f,
           sweepAngle = 360f * topAngle.coerceIn(0f,1f),
           useCenter = false,
           size = Size(diametro,diametro),
           topLeft = Offset(centro.x - radio,centro.y - radio),
           style = Stroke(borderStroke)

       )
    }
}