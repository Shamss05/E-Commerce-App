package com.example.assignment_3.core.composables

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Int.VerticalSpacing() = Spacer(Modifier.height(this.dp))

@Composable
fun Int.HorizontalSpacing() = Spacer(Modifier.width(this.dp))
