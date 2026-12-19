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
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun Temp(modifier: Modifier = Modifier) {
        val progress = remember { Animatable(0f) }

        LaunchedEffect(Unit) {
            while (true) {
                progress.snapTo(0f)
                progress.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 1500, easing = LinearEasing)
                )
            }
        }

        val size = 120.dp
        val fillColor = Color(0xFF4CAF50)
        val trackColor = Color(0xFFE0E0E0)
        val borderWidth = 4.dp

        Canvas(modifier = modifier.size(size)) {
            val strokePx = borderWidth.toPx()
            val inset = strokePx / 2f
            val diameter = this.size.minDimension - strokePx
            val topLeft = Offset(inset, inset)
            val arcSize = Size(diameter, diameter)

  /*          drawCircle(
                color = trackColor,
                radius = diameter / 2f,
                center = Offset(this.size.width / 2f, this.size.height / 2f)
            )
*/
            drawArc(
                color = fillColor,
                startAngle = -90f,
                sweepAngle = 360f * progress.value,
                useCenter = true,
                topLeft = topLeft,
                size = arcSize
            )

    /*        drawCircle(
                color = fillColor,
                radius = diameter / 2f,
                center = Offset(this.size.width / 2f, this.size.height / 2f),
                style = Stroke(width = strokePx)
            )*/
        }
    }
@Composable
fun Temperatura(navController: NavController){

}