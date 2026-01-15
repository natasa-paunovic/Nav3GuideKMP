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
import com.android.nav3guide.auth.AuthNavigation
import com.android.nav3guide.screens.TodoDetailScreen
import com.android.nav3guide.screens.TodoListScreen
import com.android.nav3guide.screens.TodoNavigation
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic


@Composable
fun NavigationRoot(
    modifier: Modifier= Modifier
){
    val rootBackStack = rememberNavBackStack(
        configuration = SavedStateConfiguration {
            serializersModule = SerializersModule {
                polymorphic(NavKey::class) {
                    subclass(Route.Auth::class, Route.Auth.serializer())
                    subclass(Route.Todo::class, Route.Todo.serializer())
                }
            }
        },
        Route.Auth
    )
    NavDisplay(
        modifier = modifier,
        backStack=rootBackStack,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator ()
        ),
        entryProvider = entryProvider {
            entry<Route.Auth> {
                AuthNavigation(onLogin = {
                    //to remove all authentification related screens from backstack disabling navigate back or swipe
                    rootBackStack.remove(Route.Auth)
                    rootBackStack.add(Route.Todo)
                })
            }
            entry<Route.Todo> {
                TodoNavigation()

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