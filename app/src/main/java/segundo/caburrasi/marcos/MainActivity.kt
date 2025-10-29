package segundo.caburrasi.marcos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.InspectableModifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import segundo.caburrasi.marcos.ui.theme.AboutMeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AboutMeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainBody("Marcos Caburrasi")
                }
            }
        }
    }
}

@Composable
fun MainBody(name: String, modifier: Modifier = Modifier){
    val image = painterResource(R.drawable.yo)
    val email = painterResource(R.drawable.email)
    val phone = painterResource(R.drawable.phone)
    val linkedin = painterResource(R.drawable.linkedin)
    val telegram = painterResource(R.drawable.telegram)
    Column (
        modifier = modifier
    ) {
        Box (
            modifier = Modifier
                .background(Color(red = 158, green = 21, blue = 21, alpha = 255))
                .fillMaxWidth()
                .height(64.dp)
        ) {
            Text(
                textAlign = TextAlign.Center,
                color = Color.White,
                text = name,
                fontSize = 24.sp,
                lineHeight = 16.sp,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(0.dp, 36.dp, 0.dp, 0.dp)
            )
        }
        Box(
            modifier = Modifier
                .background(Color(red = 202, green = 54, blue = 54, alpha = 255))
                .fillMaxWidth()
                .height(32.dp)
        ) {
            Text(
                textAlign = TextAlign.Center,
                color = Color.White,
                text = "About me",
                fontSize = 24.sp,
                lineHeight = 16.sp,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        Image(
            painter = image,
            contentDescription = null,

            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(62.dp)
                .size(200.dp)
        )

        Row(
            Modifier
                .background(Color(186, 160, 160, 75), RoundedCornerShape(20.dp))
                .align(Alignment.CenterHorizontally)
                .width(360.dp)
                .padding(24.dp, 24.dp)
        ){
            Image(
                painter = email,
                contentDescription = null,
                Modifier
                    .size(40.dp)

            )
            Text(
                text = "marcos.caburrasi@gmail.com",
                Modifier
                    .padding(20.dp, 0.dp)
                    .align(Alignment.CenterVertically)
            )
        }

        Spacer(
            Modifier.height(20.dp)
        )

        Row(
            Modifier
                .background(Color(186, 160, 160, 75), RoundedCornerShape(20.dp))
                .align(Alignment.CenterHorizontally)
                .width(360.dp)
                .padding(24.dp, 24.dp)
        ){
            Image(
                painter = phone,
                contentDescription = null,
                Modifier
                    .size(40.dp)
            )

            Text(
                text = "603031432",
                Modifier
                    .padding(20.dp, 0.dp)
                    .align(Alignment.CenterVertically)
            )
        }

        Spacer(
            Modifier.height(20.dp)
        )

        Row(
            Modifier
                .background(Color(186, 160, 160, 75), RoundedCornerShape(20.dp))
                .align(Alignment.CenterHorizontally)
                .width(360.dp)
                .padding(24.dp, 24.dp)
        ){
            Image(
                painter = linkedin,
                contentDescription = null,
                Modifier
                    .size(40.dp)
            )
            Text(
                text = "Marcos Caburrasi Segundo",
                Modifier
                    .padding(20.dp, 0.dp)
                    .align(Alignment.CenterVertically)
            )
        }

        Spacer(
            Modifier.height(20.dp)
        )

        Row(
            Modifier
                .background(Color(186, 160, 160, 75), RoundedCornerShape(20.dp))
                .align(Alignment.CenterHorizontally)
                .width(360.dp)
                .padding(24.dp, 24.dp)
        ){
            Image(
                painter = telegram,
                contentDescription = null,
                Modifier
                    .size(40.dp)
            )
            Text(
                text = "@Iced_Saturno",
                Modifier
                    .padding(20.dp, 0.dp)
                    .align(Alignment.CenterVertically)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AboutMeTheme {
        MainBody("Marcos Caburrasi")
    }
}