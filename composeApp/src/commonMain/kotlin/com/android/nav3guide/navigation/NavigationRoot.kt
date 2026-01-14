package com.android.nav3guide.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.android.nav3guide.screens.TodoDetailScreen
import com.android.nav3guide.screens.TodoListScreen
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic


@Composable
fun NavigationRoot(
    modifier: Modifier= Modifier
){
    val backStack = rememberNavBackStack(
        configuration = SavedStateConfiguration {
            serializersModule = SerializersModule {
                polymorphic(NavKey::class) {
                    subclass(Route.TodoList::class, Route.TodoList.serializer())
                    subclass(Route.TodoDetail::class, Route.TodoDetail.serializer())
                }
            }
        },
        Route.TodoList
    )
    NavDisplay(
        modifier = modifier,
        backStack=backStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator ()
        ),
        entryProvider = entryProvider {
            entry <Route.TodoList>{
                TodoListScreen(
                    onTodoClick = {
                        backStack.add(Route.TodoDetail(it))
                    }
                )
            }
            entry <Route.TodoDetail>{
                TodoDetailScreen(
                    todo = it.todo
                )
            }


        }

        //second way
//        entryProvider = { key->
//            when(key){
//                is Route.TodoList -> {
//                    NavEntry(key){
//                        TodoListScreen(
//                            onTodoClick = {
//                               backStack.add(Route.TodoDetail(it))
//                            }
//                        )
//                    }
//                }
//
//                is Route.TodoDetail -> {
//                    NavEntry(key){
//                        TodoDetailScreen(
//                           todo = key.todo
//                        )
//                    }
//                }
//                else -> error("Unknown NavKey $key")
//            }
//
//        }
    )
}