package com.immanuel.sokohub.ui.screens.about

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.immanuel.sokohub.ui.theme.Purple40

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavController) {

    var search by remember { mutableStateOf("") }
    var selectedIndex by remember { mutableStateOf(0) }

    Scaffold(

        // 🔝 Top Bar
        topBar = {
            TopAppBar(
                title = { Text("Business Card") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Purple40,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },

        // 🔽 Bottom Bar
        bottomBar = {
            NavigationBar(containerColor = Purple40) {

                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") },
                    selected = selectedIndex == 0,
                    onClick = { selectedIndex = 0 }
                )

                NavigationBarItem(
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Favorites") },
                    label = { Text("Favorites") },
                    selected = selectedIndex == 1,
                    onClick = { selectedIndex = 1 }
                )

                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    label = { Text("Profile") },
                    selected = selectedIndex == 2,
                    onClick = { selectedIndex = 2 }
                )
            }
        },

        // ➕ FAB
        floatingActionButton = {
            FloatingActionButton(
                onClick = { },
                containerColor = Purple40,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp)
        ) {

            // 🔍 Search
            TextField(
                value = search,
                onValueChange = { search = it },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = "Search")
                },
                placeholder = { Text("Search...") },
                label = { Text("Search") }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // John Smith
            ProfileCard(
                name = "John Smith",
                phone = "0742885411",
                email = "johnsmith@gmail.com",
                backgroundColor = Color(0xFF2196F3)
            )

            // Amanda Black
            ProfileCard(
                name = "Amanda Black",
                phone = "0741712643",
                email = "amandablack@gmail.com",
                backgroundColor = Color(0xFFF44336)
            )

            //David Hill
            ProfileCard(
                name = "David Hill",
                phone = "0741712644",
                email = "davidhill@gmail.com",
                backgroundColor = Color(0xFFFFC107)
            )
        }
    }
}

@Composable
fun ProfileCard(
    name: String,
    phone: String,
    email: String,
    backgroundColor: Color
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = name,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White
            )

            Text(
                text = "Business Consult",
                color = Color.White.copy(alpha = 0.8f)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Call, contentDescription = "Call", tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text(phone, color = Color.White)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Email, contentDescription = "Email", tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text(email, color = Color.White)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AboutScreenPreview() {
    AboutScreen(navController = rememberNavController())
}