package com.example.final2.commonMain

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.tab.CurrentTab
import cafe.adriel.voyager.navigator.tab.TabNavigator
import cafe.adriel.voyager.transitions.SlideTransition

@Composable
fun AppRoot() {
    val tabs = listOf(Tab1(), Tab2(), Tab3())

    TabNavigator(tabs.first()) { tabNavigator ->
        Scaffold(
            bottomBar = {
                NavigationBar {
                    tabs.forEach { tab ->
                        NavigationBarItem(
                            selected = tabNavigator.current == tab,
                            onClick = { tabNavigator.current = tab },
                            icon = {
                                Icon(
                                    imageVector = tab.icon,
                                    contentDescription = tab.title
                                )
                            },
                            label = {
                                Text(tab.title)
                            }
                        )
                    }
                }
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                CurrentTab()
            }
        }
    }
}
//@Composable
//fun AppRoot() {
//    // Navigator с content лямбдой
//    Navigator(screen = MainScreen()) { navigator ->
//        FinAl2Theme {
//            // SlideTransition принимает navigator
//            SlideTransition(
//                navigator = navigator,
//                modifier = Modifier.fillMaxSize()
//            )
//        }
//    }
//}
//class MainScreen : Screen {
//    @Composable
//    override fun Content() {
//        // Жизненный цикл ScreenModel привязан к этому экрану
//        val screenModel: MainScreenModel = rememberScreenModel { MainScreenModel() }
//        val count by screenModel.count.collectAsState()
//        val isLoading by screenModel.isLoading.collectAsState()
//
//        val navigator = LocalNavigator.currentOrThrow
//
//        Column(
//            modifier = Modifier.fillMaxSize(),
//            horizontalAlignment = Alignment.CenterHorizontally,
//            verticalArrangement = Arrangement.Center
//        ) {
//            Text(
//                text = "Count: $count",
//                style = MaterialTheme.typography.headlineLarge
//            )
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            if (isLoading) {
//                CircularProgressIndicator()
//            }
//
//            Row(
//                modifier = Modifier.padding(16.dp),
//                horizontalArrangement = Arrangement.spacedBy(16.dp)
//            ) {
//                Button(onClick = { screenModel.decrement() }) {
//                    Text("-")
//                }
//
//                Button(onClick = { screenModel.increment() }) {
//                    Text("+")
//                }
//            }
//
//            Spacer(modifier = Modifier.height(32.dp))
//
//            Button(
//                onClick = {
//                    navigator.push(DetailsScreen(itemId = count))
//                }
//            ) {
//                Text("Go to Details")
//            }
//        }
//    }
//}
//
//// Другой экран с параметрами
//data class DetailsScreen(val itemId: Int) : Screen {
//    @Composable
//    override fun Content() {
//        val navigator = LocalNavigator.currentOrThrow
//        val screenModel: DetailsScreenModel = rememberScreenModel {
//            DetailsScreenModel(itemId)
//        }
//
//        Column(
//            modifier = Modifier.fillMaxSize(),
//            horizontalAlignment = Alignment.CenterHorizontally,
//            verticalArrangement = Arrangement.Center
//        ) {
//            Text(
//                text = "Details for item: $itemId",
//                style = MaterialTheme.typography.headlineMedium
//            )
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            val data by screenModel.data.collectAsState()
//            Text(text = data)
//
//            Spacer(modifier = Modifier.height(32.dp))
//
//            Button(onClick = { navigator.pop() }) {
//                Text("Back")
//            }
//        }
//    }
//}
//
//class DetailsScreenModel(private val itemId: Int) : ScreenModel {
//    private val _data = MutableStateFlow("Loading...")
//    val data: StateFlow<String> = _data.asStateFlow()
//
//    init {
//        screenModelScope.launch {
//            // Загрузка данных по itemId
//            delay(1000)
//            _data.value = "Loaded data for item $itemId"
//        }
//    }
//}