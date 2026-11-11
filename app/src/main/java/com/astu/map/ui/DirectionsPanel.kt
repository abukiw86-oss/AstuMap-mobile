package com.astu.map.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Accessible
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.astu.map.domain.DijkstraRouter
import com.astu.map.model.PathNode
import com.astu.map.model.RouteResult
import kotlin.math.ceil
import kotlin.math.max

@Composable
fun DirectionsPanel(
    startNode: PathNode?,
    targetNode: PathNode?,
    routeResult: RouteResult?,
    isWheelchairMode: Boolean,
    onSwap: () -> Unit,
    onToggleWheelchair: () -> Unit,
    onSelectAlternativeRoute: (List<PathNode>) -> Unit = {},
    onStartNavigation: () -> Unit,
    onStartSimulation: () -> Unit,
    onClose: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(8.dp, RoundedCornerShape(18.dp)),
        shape = RoundedCornerShape(18.dp),
        color = Color.White.copy(alpha = 0.92f) // Translucent glass surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp)
        ) {
            // Header: Title & Close
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.DirectionsWalk,
                        contentDescription = null,
                        tint = Color(0xFF1A73E8),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Campus Route",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = Color(0xFF202124)
                    )
                }
                IconButton(onClick = onClose, modifier = Modifier.size(24.dp)) {
                    Icon(Icons.Default.Close, contentDescription = "Close", modifier = Modifier.size(16.dp))
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Origin / Destination Box with Swap Icon
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    // Start Origin
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = Color(0xFFF1F3F4),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .background(Color(0xFF2563EB), CircleShape)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = startNode?.label ?: "Starting point",
                                fontSize = 12.sp,
                                maxLines = 1,
                                color = Color(0xFF3C4043)
                            )
                        }
                    }

                    // Target Destination
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = Color(0xFFF1F3F4),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .background(Color(0xFFF59E0B), CircleShape) // Yellow target dot
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = targetNode?.label ?: "Destination",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                color = Color(0xFF202124)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.width(6.dp))

                // Swap Button
                IconButton(
                    onClick = onSwap,
                    modifier = Modifier
                        .size(32.dp)
                        .background(Color(0xFFE8F0FE), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.SwapVert,
                        contentDescription = "Swap",
                        tint = Color(0xFF1A73E8),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Wheelchair / Accessibility Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Accessible,
                        contentDescription = null,
                        tint = if (isWheelchairMode) Color(0xFF1A73E8) else Color.Gray,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Step-Free Only",
                        fontSize = 11.sp,
                        color = Color(0xFF5F6368)
                    )
                }
                Switch(
                    checked = isWheelchairMode,
                    onCheckedChange = { onToggleWheelchair() },
                    modifier = Modifier.scale(0.7f)
                )
            }

            // Route Summary (Distance & Time)
            if (routeResult != null) {
                HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f))

                // Alternative Routes Selector Chips (if alternative paths exist)
                if (routeResult.alternativePaths.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFF1A73E8),
                            modifier = Modifier.clickable { /* Active */ }
                        ) {
                            Text(
                                text = "Primary • ${routeResult.estimatedTimeMinutes} min",
                                color = Color.White,
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }

                        routeResult.alternativePaths.forEachIndexed { idx, altPath ->
                            val altDist = DijkstraRouter.calculateTotalDistance(altPath)
                            val altTime = max(1, ceil(altDist / 80.0).toInt())
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFFF1F3F4),
                                modifier = Modifier.clickable { onSelectAlternativeRoute(altPath) }
                            ) {
                                Text(
                                    text = "Alt ${idx + 1} • $altTime min",
                                    color = Color(0xFF3C4043),
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                text = "${routeResult.estimatedTimeMinutes} min",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF059669) // Green ETA
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "(${routeResult.totalDistanceMeters}m)",
                                fontSize = 12.sp,
                                color = Color(0xFF5F6368)
                            )
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        // Simulate button
                        OutlinedButton(
                            onClick = onStartSimulation,
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                            modifier = Modifier.height(28.dp)
                        ) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(13.dp))
                            Spacer(modifier = Modifier.width(2.dp))
                            Text("Sim", fontSize = 11.sp)
                        }

                        // Live Start Button
                        Button(
                            onClick = onStartNavigation,
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                            modifier = Modifier.height(28.dp)
                        ) {
                            Icon(Icons.Default.Navigation, contentDescription = null, modifier = Modifier.size(13.dp))
                            Spacer(modifier = Modifier.width(3.dp))
                            Text("Start", fontSize = 11.5.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
