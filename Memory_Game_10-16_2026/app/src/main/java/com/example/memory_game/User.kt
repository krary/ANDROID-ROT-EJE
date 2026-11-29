import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Paint.Align
import android.net.Uri
import android.provider.Settings
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.staggeredgrid.LazyHorizontalStaggeredGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.ui.Alignment
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import kotlin.collections.filter

data class Perfiles(
    val nombre: String,
    val rutaFoto: String)
private const val tag = "print"

val Context.perfil by preferencesDataStore("profile")
val NUM_PERFIL = intPreferencesKey("num_perfil")

suspend fun edit_num_perfil(context: Context,value: Int){
    context.perfil.edit {
        preferences ->
        preferences[NUM_PERFIL] = value
    }
}
suspend fun clearPerfil(context: Context){
    context.perfil.edit{
        preferences->
        preferences.clear()
    }
}
suspend fun Context.editBitmapPerfil(context : Context,value:String,
                                     bitmap: Bitmap):String{

        var foto = File(context.filesDir,"$value.jpg")
    FileOutputStream(foto).use {
        outputStream ->
            bitmap.compress(
                Bitmap.CompressFormat.JPEG,
                85,
                outputStream
            )
    }
    return foto.absolutePath
}
suspend fun Context.editPerfil(value:String,path_foto: String){
     perfil.edit {
         preferences ->
         preferences[stringPreferencesKey(value)] = path_foto
     }
}



@Composable
fun user() {
    var numero_toast by remember{mutableStateOf(0)}
    var num_caracteres by remember{mutableStateOf(false)}
    var texto by remember{mutableStateOf("perfil")}
    var focusable by remember{mutableStateOf(true)}
    var color_user by remember{mutableStateOf(false)}
    var context = LocalContext.current

    val perfiles by remember(context){
        context.perfil.data.map {
            preferences ->
            preferences.asMap()
                .filter{(key,value) ->key.name != NUM_PERFIL.name && value is String  }
                .map{(key,value) ->
                    Perfiles(
                        nombre = key.name,
                        rutaFoto = value as String
                    )
                }
                .take(4)
        }
    }.collectAsState(initial = emptyList())



    LaunchedEffect(context){
        context.perfil.data.collect{
            preferences ->
            for((key,value) in preferences.asMap()){

                   Log.d(tag,"Clave: $key.name Value: $value")

        }
        }
    }





    var activity = context as Activity
    var scope = rememberCoroutineScope()
    var permiso = android.Manifest.permission.CAMERA
    val numero_perfil by context.perfil.data.map {
        preferences ->
        preferences[NUM_PERFIL] ?: 0
    }.collectAsState(initial = 0)
    var bitmap_copy by remember { mutableStateOf<Bitmap?>(null) }
    val take_picture_launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()) {
            bitmap: Bitmap?->
        if(bitmap != null){
            bitmap_copy = bitmap
            scope.launch {

                //val path = context.editBitmapPerfil(context,texto,bitmap)
                //context.editPerfil(texto,path)

            }
            texto = "perfil"
            focusable = true
           }
    }
    var permiso_launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()){
        granted ->
        if(granted){
            if(texto != "" && texto != "perfil"){
            take_picture_launcher.launch(null)
            focusable = false



            }

             }

        else{

            val lock_permission = ActivityCompat.shouldShowRequestPermissionRationale(
                activity,
                permiso
            )
            if(!lock_permission){
                var intent = Intent(
                    Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                    Uri.fromParts("package",context.packageName,null))
                context.startActivity(intent)
            }
        }



    }









    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF171923)),

            verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
Button(onClick = {scope.launch {
    texto = "perfil"
    bitmap_copy = null
    clearPerfil(context)
    edit_num_perfil(context,0)
    focusable = true
}}){
    Text("Erase",color = Color.White, fontWeight = FontWeight.Bold)
}
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {

            items (perfiles,key = {it.nombre}){ perfil->
           val my_bitmapIamge = remember (perfil.rutaFoto){
               BitmapFactory.decodeFile(perfil.rutaFoto).asImageBitmap()
           }
Column(horizontalAlignment = Alignment.CenterHorizontally){
    Box(modifier = Modifier
        .size(90.dp)
        .clip(CircleShape)
        .background(Color(0xFF353B50))
        .border(4.dp,color = Color(0xFF55EFC4),CircleShape)
        .clickable(onClick = {

        })
    , contentAlignment = Alignment.Center){
        Image(
            bitmap = my_bitmapIamge,
            contentDescription = "bitmap foto",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

    }

    Spacer(Modifier.height(8.dp))
    Text(text = perfil.nombre,fontSize = 12.sp,color = Color.White,fontWeight = FontWeight.Bold)

}





            }
        }


Spacer(modifier = Modifier.height(234.dp))
                Box(modifier = Modifier
        .size(90.dp)
        .clip(CircleShape)
        .background(Color(0xFF353B50))
        .border(4.dp,color = if(!color_user)Color(0xFF55EFC4) else Color.DarkGray,CircleShape)
        .clickable(onClick = {
            if(numero_perfil <4 ){
                scope.launch {
                    edit_num_perfil(context,numero_perfil +1)
                } }
            else{
                if(numero_toast < 3){
                    numero_toast ++
                Toast.makeText(context,"Escibe tu nombre de usuario primero",Toast.LENGTH_SHORT).show()
            }}
            color_user = true
            permiso_launcher.launch(permiso)

        }


        ),
        contentAlignment = Alignment.Center){
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "symbol",
            tint = Color.White,
            modifier = Modifier.size(40.dp)
        )
    }
        Spacer(Modifier.height(23.dp))
    /*    Text("Perfil",fontSize = 23.sp, fontWeight = FontWeight.Bold,
            color = Color.White,
            style = MaterialTheme.typography.titleMedium)*/

        OutlinedTextField(

            value = texto,
            onValueChange = {

                new_text ->

                if(new_text.length <= 8){
                    texto = new_text
                }
                else{
                    num_caracteres = true
                    }
               },
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 16.sp,
                color = Color.White,
                textAlign = TextAlign.Center
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color(0xFF171923),
                unfocusedContainerColor = Color(0xFF171923),
                focusedBorderColor = Color(0xFF55EFC4),
                unfocusedBorderColor = Color(0xFF55EFC4),//Color.LightGray,
                cursorColor = Color(0xFF55EFC4)
            ),

            modifier = Modifier
                .size(width = 120.dp, height = 54.dp)
                .background(Color(0xFF171923))
               .clip(shape=RoundedCornerShape(32.dp))
                .onFocusChanged{focusState ->
                    if(focusState.isFocused){
                        texto = ""
                    }
                }
            ,
            enabled = focusable

        )


    }//AQUI TERMINA EL COLUMN






    scope.launch {
     if(color_user){
        delay(190)
        color_user = false}

    }
    if(num_caracteres) {
     LaunchedEffect(Unit){
         Toast.makeText(context, "kfkajlfa", Toast.LENGTH_SHORT).show()
        delay(20)
        num_caracteres = false}}




}