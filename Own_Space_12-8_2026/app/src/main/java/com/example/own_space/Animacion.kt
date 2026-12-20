import android.graphics.Canvas
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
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
fun show_arch(top:Float){
    Canvas()
}