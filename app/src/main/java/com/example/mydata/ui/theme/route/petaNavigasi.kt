package com.example.mydata.ui.theme.route

@composable
fun HosNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
){
    NavHost(navController = navController, startDestination =
        DestinasiHome.route,modifier=Modifier){
        composable(DestinasiHome.Route)},

        )
    }
    composable(DestinasiEntry.route){}
        entrySiswaScreen(navigaBack ={navController.navigate})
            (DestinasiHome.route) })
        }
    }
}