package com.mswieboda.mirra.knowledge

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.toRoute
import com.mswieboda.mirra.Screen
import com.mswieboda.mirra.knowledge.models.Category
import com.mswieboda.mirra.knowledge.models.KnowledgeStore

import kotlinx.serialization.Serializable

@Serializable object KnowledgeRoot
@Serializable object KnowledgeHome
@Serializable data class KnowledgeList(val category: String)
@Serializable data class KnowledgeDetail(val itemId: String)

fun NavGraphBuilder.addKnowledgeGraph(navController: NavController) {
    navigation<KnowledgeRoot>(startDestination = KnowledgeHome) {
        composable<KnowledgeHome> {
            Screen { KnowledgeScreen(navController) }
        }

        composable<KnowledgeList> { backStackEntry ->
            val args = backStackEntry.toRoute<KnowledgeList>()
            val category = Category.valueOf(args.category)
            val items = KnowledgeStore.getItemsByCategory(category)

            Screen {
                KnowledgeListScreen(
                    category,
                    items,
                    onSelect = { item ->
                        navController.navigate(KnowledgeDetail(itemId = item.id))
                    },
                    onBack = { navController.popBackStack() }
                )
            }
        }

        composable<KnowledgeDetail> { backStackEntry ->
            val args = backStackEntry.toRoute<KnowledgeDetail>()
            val item = KnowledgeStore.getItemById(args.itemId)

            item?.let {
                Screen {
                    KnowledgeDetailScreen(
                        it,
                        onSelectLinkedAttribute = { attr ->
                            attr.targetId?.let { id -> navController.navigate(KnowledgeDetail(itemId = id)) }
                        },
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
