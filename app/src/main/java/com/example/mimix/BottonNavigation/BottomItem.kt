package com.example.mimix.BottonNavigation

import com.example.mimix.R

sealed class BottomItem(val title: String, val iconID: Int, val route: String){
    object HomeScreen: BottomItem("Home", R.drawable.home_icon, "HomeScreen")
    object HightScoreScreen: BottomItem("Hight Score", R.drawable.hight_score_icon, "HightScoreScreen")
    object PrivatePolicyScreen : BottomItem("Private Policy", R.drawable.policy_icon, "PrivatePolicyScreen")
}
