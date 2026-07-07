package com.example.identificationcard


import android.net.http.HeaderBlock
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddLink
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.identificationcard.ui.theme.IdentificationCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IdentificationCardTheme {
                Idcard()

                }

                }
            }
        }




@Preview(showBackground = true)
@Composable
fun Idcard(){
    Card(){ Column(){
        Surface(modifier = Modifier
            .fillMaxWidth(),
            color = Color(0xFF1976D2)) {Row(){
            Image( painter = painterResource(id = R.drawable.ahmed_sherif_fouad),
                contentDescription = "Profile Photo",
                modifier = Modifier
                .padding(start = 16.dp)
                .size(90.dp)
                .clip(CircleShape)
                .border(2.dp, Color.White, CircleShape))
            Spacer(
                modifier = Modifier.width(16.dp)
            )
            Column(){
                Text(text="Ahmed Elkholy",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text="Computer Engineer",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White)
            }

        }

        }
        HorizontalDivider(color = Color.Black,
            thickness = 1.dp)

        ContactRow(Icons.Default.Email,"Ahmedelkholy2404@gmail.com")
        ContactRow(Icons.Default.Phone,"+201211611084")
        ContactRow(Icons.Default.LocationOn,"Egypt,Cairo")
        ContactRow(Icons.Default.AddLink,"Ahmed-Elkholy04")

    }

    }
}

@Composable
fun ContactRow(icon: ImageVector,value: String) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            imageVector = icon,
            contentDescription = "Email"
        )

        Spacer(
            modifier = Modifier.width(16.dp)
        )

        Text(
            text = value
        )

    }

}

