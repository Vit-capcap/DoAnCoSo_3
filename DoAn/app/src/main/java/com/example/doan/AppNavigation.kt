package com.example.doan

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
//import com.example.doan.Admin.Fun_Product_Screen
import com.example.doan.Admin.Fun_Update_Delete_Product_Screen
//import com.example.doan.Admin.Fun_Update_Product_Screen
import com.example.doan.Admin.Item.Item_Data_Table_Product_Screen
import com.example.doan.Admin.Item.Item_Topic_Table_Product_Screen
import com.example.doan.Bill.Bill_Screen
import com.example.doan.Bill_Oder.Oder_Screen
import com.example.doan.Item.Item_Product_PageHome
import com.example.doan.Page_Acc.Page_Acc_Screen
import com.example.doan.Page_Acc.Page_History_Product_Screen
import com.example.doan.Page_Acc.Page_Information_Acc_Srceen
import com.example.doan.Page_Home.Page_Home_Screen
import com.example.doan.Page_Product.Page_Product_Screen
import com.example.doan.Revenue.Page_Revenue_Screen
//import com.example.doan.Revenue.Page_Revenue_Srceen
import com.example.doan.Revenue.Revenue_Detail_Screen
import com.example.doan.Search.Page_Search_Screen
//import com.example.doan.Search.Page_Search_Screen
import com.example.doan.Shopping.Shopping_Screen
import com.example.doan.login_register.Enter_Information_New_User.Page1_Information_Screen
import com.example.doan.login_register.login.Login_Screen
import com.example.doan.login_register.register.Enter_ID_Email_Screen
import com.example.doan.login_register.register.Register_Email_Screen

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "Login_Screen") {
        composable("Login_Screen") {
            Login_Screen(navController = navController)
        }

        composable(
            "Enter_ID_Email_Screen/{email}/{password}/{id_acc}/{id_email}",
            arguments = listOf(
                navArgument("email") { type = NavType.StringType },
                navArgument("password") { type = NavType.StringType },
                navArgument("id_acc") { type = NavType.StringType },
                navArgument("id_email") { type = NavType.StringType }
                )
        ) { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            val password = backStackEntry.arguments?.getString("password") ?: ""
            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""
            val id_email = backStackEntry.arguments?.getString("id_email") ?: ""

            Enter_ID_Email_Screen(email = email, password = password, id_acc = id_acc, id_email = id_email, navController = navController)
        }

        composable(
            "Page1_Information_Screen/{email}/{id_acc}",
            arguments = listOf(
                navArgument("email") { type = NavType.StringType },
                navArgument("id_acc") { type = NavType.StringType },
            )
        ) { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""

            Page1_Information_Screen(email = email, id_acc = id_acc, navController = navController)
        }//Page_Search_Screen

        composable("Page_Search_Screen/{id_acc}",
            arguments = listOf(navArgument("id_acc") { type = NavType.StringType })
        ) { backStackEntry ->
            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""
            Page_Search_Screen(id_acc = id_acc, navController = navController)
        }

        composable("Page_Home_Screen/{id_acc}",
            arguments = listOf(navArgument("id_acc") { type = NavType.StringType })
        ) { backStackEntry ->
            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""
            Page_Home_Screen(id_acc = id_acc, navController = navController)
        }

        composable("Page_Acc_Screen/{id_acc}",
            arguments = listOf(navArgument("id_acc") { type = NavType.StringType },)
        ) { backStackEntry ->
            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""
            Page_Acc_Screen(id_acc = id_acc, navController = navController)
        }

        composable("Page_Information_Acc_Srceen/{id_acc}",
            arguments = listOf(navArgument("id_acc") { type = NavType.StringType },)
        ) { backStackEntry ->
            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""
            Page_Information_Acc_Srceen(id_acc = id_acc, navController = navController)// Register_Email_Screen
        }

        composable("Page_History_Product_Screen/{id_acc}",
            arguments = listOf(navArgument("id_acc") { type = NavType.StringType },)
        ) { backStackEntry ->
            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""
            Page_History_Product_Screen(id_acc = id_acc, navController = navController )// Register_Email_Screen
        }//Fun_Update_Product_Screen

        composable("Shopping_Screen/{id_acc}",
            arguments = listOf(navArgument("id_acc") { type = NavType.StringType },)
        ) { backStackEntry ->
            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""
            Shopping_Screen(id_acc = id_acc, navController = navController )// Register_Email_Screen
        }
//        composable("Fun_Update_Product_Screen/{id_sp}",
//            arguments = listOf(navArgument("id_sp") { type = NavType.StringType },)
//        ) { backStackEntry ->
//            val id_sp = backStackEntry.arguments?.getString("id_sp") ?: ""
//            Fun_Update_Product_Screen(id_sp = id_sp, navController = navController )// Register_Email_Screen
//        }
//        Item_History_Screen(navController = navController, idBill = img)


        composable("Register_Email_Screen" ) { backStackEntry ->
            Register_Email_Screen(navController = navController)// Register_Email_Screen
        }


        composable("Oder_Screen/{id_acc}/{id_sp}/{soluong_pay_shopping}/{price_pay_shopping}/{id_shopping}",
            arguments = listOf(

                navArgument("id_acc") { type = NavType.StringType },
                navArgument("id_sp") { type = NavType.StringType },
                navArgument("soluong_pay_shopping") { type = NavType.StringType },
                navArgument("price_pay_shopping") { type = NavType.StringType },
                navArgument("id_shopping") { type = NavType.StringType }

            )
        ) { backStackEntry ->
            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""
            val id_sp = backStackEntry.arguments?.getString("id_sp") ?: ""
            val soluong_pay_shopping = backStackEntry.arguments?.getString("soluong_pay_shopping") ?: ""
            val price_pay_shopping = backStackEntry.arguments?.getString("price_pay_shopping") ?: ""
            val id_shopping = backStackEntry.arguments?.getString("id_shopping") ?: ""

            Oder_Screen(id_acc = id_acc, id_sp = id_sp, soluong_pay_shopping = soluong_pay_shopping, price_pay_shopping = price_pay_shopping, id_shopping = id_shopping, navController = navController )// Register_Email_Screen
        }
        //Trần Đức Minh
        // 352 Mai Đăng Chơn, Hòa Quý, Ngũ Hành Sơn, TP Đà Nẵng

//        composable("Page_Product_Screen" ) { backStackEntry ->
//            Page_Product_Screen(navController = navController, "SP0")
//        }// navController.navigate("Page_Product_Screen"   352 Mai Đăng Chơn, Hòa Quý, Ngũ hành Sơn, TP Đà Nẵng


//        composable(
//            "ItemProductPageHome/{id_acc}",
//            arguments = listOf(navArgument("id_acc") { type = NavType.StringType })
//        ) { backStackEntry ->
//            val idAcc = backStackEntry.arguments?.getString("id_acc") ?: ""
//            ItemProductPageHomeWithArgs(idAcc = idAcc, navController = navController)
//        }
        //Fun_Update_Delete_Product_Screen
        composable("Fun_Update_Delete_Product_Screen/{id_acc}",
            arguments = listOf(
                navArgument("id_acc") { type = NavType.StringType })
        ) { backStackEntry ->
            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""
            Fun_Update_Delete_Product_Screen(id_acc = id_acc, navController = navController)
        }

        //Page_Product_Screen: Trang chi tiết sản phẩm
        composable("Page_Product_Screen/{id_acc}/{id_sp}",
            arguments = listOf(
                navArgument("id_acc") { type = NavType.StringType },
                navArgument("id_sp") { type = NavType.StringType })
        ) { backStackEntry ->
            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""
            val id_sp = backStackEntry.arguments?.getString("id_sp") ?: ""
            Page_Product_Screen(id_acc = id_acc, id_sp = id_sp, navController = navController)
        }

        composable("Bill_Screen/{id_acc}/{id_bill}",
            arguments = listOf(
                navArgument("id_acc") { type = NavType.StringType },
                navArgument("id_bill") { type = NavType.StringType })
        ) { backStackEntry ->
            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""
            val id_bill = backStackEntry.arguments?.getString("id_bill") ?: ""
            Bill_Screen(id_acc = id_acc, id_bill = id_bill, navController = navController)
        }

//        composable("Page_Revenue_Srceen") {
//            Page_Revenue_Srceen(navController = navController)
//        }//Fun_Product_Screen
//        composable("Fun_Product_Screen") {
//            Fun_Product_Screen(navController = navController)
//        }
//        composable("Fun_Product_Screen/{id_acc}",
//            arguments = listOf(navArgument("id_acc") { type = NavType.StringType })
//        ) { backStackEntry ->
//            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""
//            Fun_Product_Screen(id_acc = id_acc, navController = navController)
//        }

//        composable("Page_Revenue_Screen/{id_acc}",
//            arguments = listOf(navArgument("id_acc") { type = NavType.StringType })
//        ) { backStackEntry ->
//            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""
//            Page_Revenue_Screen(id_acc = id_acc, navController = navController)
//        }

        composable("Revenue_Detail_Screen/{id_acc}",
            arguments = listOf(navArgument("id_acc") { type = NavType.StringType })
        ) { backStackEntry ->
            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""
            Revenue_Detail_Screen(id_acc = id_acc, navController = navController)
        }

//        composable("Page_Revenue_Srceen/{id_acc}",
//            arguments = listOf(navArgument("id_acc") { type = NavType.StringType })
//        ) { backStackEntry ->
//            val id_acc = backStackEntry.arguments?.getString("id_acc") ?: ""
//            Page_Revenue_Srceen(id_acc = id_acc, navController = navController)
//        }
//
//        composable("Revenue_Detail_Screen") {
//            Revenue_Detail_Screen(navController = navController)
//        }





        composable("SuccessScreen") {
            SuccessScreen(navController = navController)
        }

//        composable("Update_User") {
//            Update_User(navController = navController)
//        }
        composable("ErrorScreen") {
            ErrorScreen(navController = navController)
        }

        composable("cart") {
            CartScreen(navController)
        }

    }

}


@Composable
fun <NavHostController> CartScreen(navController: NavHostController) {

}

@Composable
fun SuccessScreen(navController: NavController) {
    // Giao diện thành công ở đây
    Text("Đăng ký thành công!")
}

@Composable
fun ErrorScreen(navController: NavController) {
    // Giao diện thành công ở đây
    Text("Đăng ký thất bại!")
}




