package com.example.assignment_3.features.wishlist.presentation.composables

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.assignment_3.R
import com.example.assignment_3.core.composables.HorizontalSpacing
import com.example.assignment_3.core.theme.AppColors
import com.example.assignment_3.core.theme.AppTheme
import com.example.assignment_3.core.theme.AppTypo
import com.example.assignment_3.features.wishlist.domain.entities.WishlistProduct
import java.text.NumberFormat
import java.util.Locale

@Composable
fun WishlistItemCard(
    product: WishlistProduct,
    onRemoveClick: () -> Unit,
    onAddToCartClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth().height(120.dp),
        shape = AppTheme.shapes.large,
        color = AppColors.WHITE,
        border = BorderStroke(1.dp, AppColors.STROKE)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = product.imageCover,
                contentDescription = product.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.width(120.dp).fillMaxHeight().clip(AppTheme.shapes.large).background(AppColors.SURFACE_CONTAINER_LOW).border(1.dp, AppColors.STROKE, AppTheme.shapes.large)
            )
            Column(
                modifier = Modifier.weight(1f).fillMaxHeight().padding(horizontal = 10.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = product.title,
                        style = AppTypo().titleMedium,
                        color = AppColors.TEXT,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f).padding(end = 8.dp)
                    )
                    Surface(
                        shape = CircleShape,
                        color = AppColors.WHITE,
                        shadowElevation = 4.dp,
                        modifier = Modifier.size(32.dp).clip(CircleShape).clickable { onRemoveClick() }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Favorite,
                                contentDescription = stringResource(R.string.cd_remove_wishlist),
                                tint = AppColors.MAIN,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                if (product.subtitleLabel.isNotBlank()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(12.dp).clip(CircleShape).background(AppColors.MAIN.copy(alpha = 0.85f))
                        )
                        8.HorizontalSpacing()
                        Text(
                            text = product.subtitleLabel,
                            style = AppTypo().bodyMedium,
                            color = AppColors.TEXT,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f).padding(end = 6.dp)
                    ) {
                        Text(
                            text = "EGP ${NumberFormat.getNumberInstance(Locale.US).format(product.displayPrice)}",
                            style = AppTypo().titleMedium,
                            color = AppColors.TEXT,
                            maxLines = 1
                        )
                        if (product.oldPrice != null) {
                            6.HorizontalSpacing()
                            Text(
                                text = "EGP ${NumberFormat.getNumberInstance(Locale.US).format(product.oldPrice)}",
                                style = AppTypo().labelMedium.copy(textDecoration = TextDecoration.LineThrough),
                                color = AppColors.TEXT.copy(alpha = 0.6f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Button(
                        onClick = onAddToCartClick,
                        shape = AppTheme.shapes.large,
                        colors = ButtonDefaults.buttonColors(containerColor = AppColors.MAIN, contentColor = AppColors.WHITE),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                        modifier = Modifier.height(36.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.wishlist_add_to_cart),
                            style = AppTypo().titleSmall, maxLines = 1
                        )
                    }
                }
            }
        }
    }
}
