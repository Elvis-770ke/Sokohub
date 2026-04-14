package com.immanuel.sokohub.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.immanuel.sokohub.ui.theme.blu
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.immanuel.sokohub.R
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.layout.ContentScale
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.immanuel.sokohub.navigation.ROUT_ABOUT
import com.immanuel.sokohub.navigation.ROUT_INTENT
import com.immanuel.sokohub.navigation.ROUT_REGISTER
import com.immanuel.sokohub.navigation.ROUT_SERVICE


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController){
    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        //TopAppBar
        TopAppBar(
            title = { Text(text = "Home") },
            navigationIcon = {
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Menu, contentDescription = "Menu")
                }
            },
            actions = {
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = "")
                }
                IconButton(onClick = {}) {
                    Icon(imageVector = Icons.Default.Notifications, contentDescription = "")
                }

            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = blu,
                navigationIconContentColor = Color.White,
                titleContentColor = Color.White,
                actionIconContentColor = Color.White
            )
        )
        //End of TopAppBar

        Spacer(modifier = Modifier.height(10.dp))

        //Searchbar
        var search by remember { mutableStateOf("") }

        TextField(
            value = search,
            onValueChange = { search = it },
            modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp),
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search"
                )
            },
            placeholder = { Text("Search....") },
            label = { Text("Search...") },

            )

        //End of Searchbar

        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Featured Products",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 20.dp)
        )
        Spacer(modifier = Modifier.height(10.dp))

        //Row

        Row(modifier = Modifier.fillMaxWidth().padding(start = 10.dp)){
            Column {
                Image(
                    painter = painterResource(R.drawable.grocery),
                    contentDescription = "product",
                    modifier = Modifier.size(200.dp),
                    contentScale = ContentScale.Crop
                )
            }

        Spacer(modifier = Modifier.height(10.dp))



           }
        Button(
            onClick = { navController.navigate(ROUT_INTENT) },
            colors = ButtonDefaults.buttonColors(blu),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.width(200.dp),

            ) {
            Text(text = "Shop Now")

        }

        Row(modifier = Modifier.fillMaxWidth().padding(start = 10.dp)){
            Column {
                Image(
                    painter = painterResource(R.drawable.grocery),
                    contentDescription = "product",
                    modifier = Modifier.size(200.dp),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(10.dp))



        }
        Button(
            onClick = { navController.navigate(ROUT_REGISTER) },
            colors = ButtonDefaults.buttonColors(blu),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.width(200.dp),

            ) {
            Text(text = "Shop Now")

        }
        Button(
            onClick = { navController.navigate(ROUT_ABOUT) },
            colors = ButtonDefaults.buttonColors(blu),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.width(200.dp),

            ) {
            Text(text = "Business Card")

        }
        }
    }


@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(navController = rememberNavController())
}