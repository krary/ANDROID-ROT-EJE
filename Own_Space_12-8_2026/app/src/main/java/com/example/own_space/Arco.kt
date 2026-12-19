import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment

import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun Arco(){
var count by remember{mutableStateOf(0f)}

    LaunchedEffect(Unit) {
        while(count < 360f){
            count ++
            delay(100)
        }
    }
    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xff171923))) {

        Column(modifier = Modifier.fillMaxSize()
        ,verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally){

            Canvas(modifier = Modifier.size(90.dp)){
                 drawArc(
                     color = if(count<= 90)Color.Yellow else if(count>=90 && count <= 180)Color.Blue else Color.Red,
                     startAngle = 270f,
                     sweepAngle = count,
                     useCenter = true,
                     size = Size(500f,500f))
            }


        }
    }
    }