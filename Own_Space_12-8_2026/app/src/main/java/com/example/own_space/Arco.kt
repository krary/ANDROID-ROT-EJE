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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun Arco(){
var count by remember{mutableStateOf(0f)}
var inset = 0f
var clave by remember{mutableStateOf(false)}

    if(count >359){
        count = 0f
        clave = false
    }
    LaunchedEffect(!clave) {
        while(count < 360f){
            count +=13
            delay(100)

        }

    }
    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xff171923))) {

        Column(modifier = Modifier.fillMaxSize()
        ,verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally){


        }
    }


    Canvas(modifier = Modifier.size(180.dp)){
        val borderWidth = 4.dp
        val strokeBorder = borderWidth.toPx()
        val diameter = this.size.minDimension - strokeBorder
        val x = 589f
        val y = 367f
        drawCircle(
            color = Color.Blue,
            radius = diameter / 2f,
            center = Offset(x,y),
            style = Stroke(strokeBorder)

        )


        drawArc(

            color = if(count<= 90)Color.Yellow else if(count>=90 && count <= 180)Color.Blue else Color.Red,
            startAngle = 270f,
            sweepAngle = count,
            topLeft = Offset(x,y),
            useCenter = true,
            size = Size(500f,500f))


    }

    }