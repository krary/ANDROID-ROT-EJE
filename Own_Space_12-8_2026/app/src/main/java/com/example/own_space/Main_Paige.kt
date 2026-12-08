import android.graphics.Bitmap
import android.graphics.Paint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Icon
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
import androidx.compose.ui.unit.dp
import com.example.own_space.R


@Composable
fun Main_Paige(){

    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xFF171923))){



    Column(modifier = Modifier
        .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
Box(modifier = Modifier
    .fillMaxWidth()
    .background(Color.White)
    .height(120.dp)
    .clip(RoundedCornerShape(12.dp))
    .clickable{}){

}



    }//AQUI TERMINA EL COLOUMN

        Box(modifier = Modifier
            .align(Alignment.TopStart)
            .padding(vertical = 56.dp, horizontal = 12.dp)

            .size(45.dp)
            .clip(CircleShape)
        ){
            Image(
                painter = painterResource(id = R.drawable.home_space),
                contentDescription = "Icono",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }


    }//AQUI TERMINA EL MAIN BOX
}//AQUI TERMINA EL COMPOSABLE