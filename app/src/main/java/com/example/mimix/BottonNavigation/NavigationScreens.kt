package com.example.mimix.BottonNavigation

import android.app.Activity
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mimix.HightScore.HightScoreViewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import com.example.mimix.AppColors


@Composable
fun HomeScreen(
    showGameScreen: Boolean,
    onShowGameScreenChange: (Boolean) -> Unit
) {
    val context = LocalContext.current

    if (showGameScreen) {
        GameContainer(onExitToHome = {
            onShowGameScreenChange(false)
        })
    } else {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Text(
                    text = "MIMIX",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.Primary,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                Button(
                    modifier = Modifier
                        .width(220.dp)
                        .height(60.dp),
                    onClick = { onShowGameScreenChange(true) },
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppColors.Primary,
                        contentColor = AppColors.OnPrimary
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
                ) {
                    Text(
                        text = "Грати",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Button(
                    modifier = Modifier
                        .width(220.dp)
                        .height(50.dp),
                    onClick = {
                        (context as? Activity)?.finishAffinity()
                    },
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppColors.Secondary,
                        contentColor = AppColors.OnSurface
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                ) {
                    Text(
                        text = "Вихід",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}
@Preview
@Composable
fun HightScoreScreen(
    viewModel: HightScoreViewModel = viewModel(factory = HightScoreViewModel.factory)
) {
    val highScores by viewModel.highScores.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Таблиця рекордів",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = AppColors.Primary,
            modifier = Modifier.padding(bottom = 50.dp, top = 20.dp)
        )

        if (highScores.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier.padding(16.dp),
                    colors = CardDefaults.cardColors(containerColor = AppColors.Surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(32.dp)
                    ) {
                        Text(
                            text = "Поки що немає рекордів!",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Medium,
                            color = AppColors.OnSurface,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                        Text(
                            text = "Зіграйте в гру, щоб встановити свій перший рекорд!",
                            fontSize = 16.sp,
                            color = AppColors.Secondary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)

            ) {
                itemsIndexed(highScores) { index, score ->
                    HighScoreItem(
                        rank = index + 1,
                        score = score.hightScore,
                        date = score.data ?: "Невідомо"
                    )
                }
            }
        }
    }
}

@Composable
fun HighScoreItem(rank: Int, score: Int, date: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.Surface)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Card(
                    modifier = Modifier
                        .size(50.dp)
                        .padding(end = 16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = AppColors.Primary

                    ),
                    shape = RoundedCornerShape(25.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Text(
                                text = "#$rank",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = AppColors.OnPrimary
                            )

                    }
                }

                Column {
                    Text(
                        text = "$score",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.OnSurface
                    )
                    Text(
                        text = date,
                        fontSize = 14.sp,
                        color = AppColors.Secondary
                    )
                }
            }
        }
    }
}

@Composable
fun PrivatePolicyScreen() {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        Text(
            text = "Політика конфіденційності",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = AppColors.Primary,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = AppColors.Surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                PolicySection(
                    title = "Заголовок 1",
                    content = "Тут має бути щось написано"
                )

                Spacer(modifier = Modifier.height(16.dp))

                PolicySection(
                    title = "Заголовок 2",
                    content = "Тут також має бути щось написано."
                )

                Spacer(modifier = Modifier.height(16.dp))

                PolicySection(
                    title = "Заголовок 3",
                    content = "Тут має бути щось написано.Minecraft (вимовляється. Майнкрафт; від англійського mine - «шахта; отримувати\" + ремесло — \"ремесло; Create) — відеогра в жанрі інді-пісочниці, створена шведським програмістом Маркусом Перссоном і видана його студією Mojang AB. У 2009 році Перссон опублікував початкову версію гри; в кінці 2011 року вийшла стабільна версія для комп'ютерів Windows, Linux і macOS з поширенням через офіційний сайт. У наступні роки Minecraft була портована на мобільні пристрої під управлінням Android, iOS і Windows Phone; PlayStation 3, PlayStation 4, PlayStation 5, PlayStation Vita, Xbox 360, Xbox One, Xbox Series X/S, нові Nintendo 3DS, Nintendo Switch і Wii U та інші платформи. У 2014 році Microsoft придбала права на Minecraft разом зі студією Mojang AB за \$2,5 млрд. У 2017 році вийшла мультиплатформенна версія гри, що поєднує в собі різні версії для різних пристроїв."
                )

                Spacer(modifier = Modifier.height(16.dp))

                PolicySection(
                    title = "Заголовок 4",
                    content = "Тут має бути щось написано."
                )

                Spacer(modifier = Modifier.height(20.dp))

                Card(
                    colors = CardDefaults.cardColors(containerColor = AppColors.Primary.copy(alpha = 0.1f)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = " Зв'язок з нами\n\nЯкщо у вас є питання щодо цієї політики конфіденційності, будь ласка, зв'яжіться з нами.",
                        fontSize = 14.sp,
                        color = AppColors.OnSurface,
                        modifier = Modifier.padding(16.dp),
                        lineHeight = 20.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Остання редакція: ${java.text.SimpleDateFormat("dd.MM.yyyy", java.util.Locale.getDefault()).format(java.util.Date())}",
                    fontSize = 12.sp,
                    color = AppColors.Secondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun PolicySection(title: String, content: String) {
    Column {
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = AppColors.Primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = content,
            fontSize = 14.sp,
            color = AppColors.OnSurface,
            lineHeight = 20.sp
        )
    }
}