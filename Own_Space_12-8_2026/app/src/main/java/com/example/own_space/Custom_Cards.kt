import android.graphics.Paint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Custom_Cards(
    onClick:()->Unit,
    title:String,
    category:String,
    description:String,
    color: Color,
    icon: ImageVector
){

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp,vertical = 8.dp)
            .clickable{onClick()},
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = color,
            contentColor = Color.White)
    ) {
        Box(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
            Column(modifier = Modifier.padding(14.dp)) {


                Text(
                    text = category,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )



                Spacer(Modifier.height(20.dp))
                Text(
                    text = title,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    //    color = Color.White
                )

                Spacer(Modifier.height(12.dp))
                Text(
                    text = description,
                    fontSize = 17.sp,
                    color = Color.White
                )
            }//AQUI TERMINA EL COLUMN

            IconButton(
                onClick = onClick,
                modifier = Modifier.align(Alignment.TopEnd)){
                 Icon(
                     imageVector = icon,
                     contentDescription = "Icono",
                     tint = Color.White
                 )
                }



        }
    }
}