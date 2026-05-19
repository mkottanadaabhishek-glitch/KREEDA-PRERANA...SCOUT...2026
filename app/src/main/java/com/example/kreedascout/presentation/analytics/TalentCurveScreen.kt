package com.example.kreedascout.presentation.analytics

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.unit.dp

@Composable
fun TalentCurveScreen(performances: List<Float> = emptyList()) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Talent Curve", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.padding(bottom = 16.dp))
        
        if (performances.isEmpty()) {
            Text("Not enough data to display.", color = Color.Gray)
        } else {
            TalentCurveGraph(performances = performances, modifier = Modifier.fillMaxWidth().height(250.dp))
        }
    }
}

@Composable
fun TalentCurveGraph(performances: List<Float>, modifier: Modifier = Modifier) {
    if (performances.isEmpty()) return

    val maxPerformance = performances.maxOrNull() ?: 0f
    val minPerformance = performances.minOrNull() ?: 0f
    val range = if (maxPerformance == minPerformance) 1f else maxPerformance - minPerformance

    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height
        
        val leftPadding = 120f
        val bottomPadding = 80f
        
        val graphWidth = width - leftPadding
        val graphHeight = height - bottomPadding
        
        val stepX = graphWidth / (performances.size - 1).coerceAtLeast(1)
        
        // Draw Y-axis grid lines and labels
        val gridLines = 4
        for (i in 0..gridLines) {
            val y = graphHeight - (i * (graphHeight / gridLines))
            val value = minPerformance + (i * (range / gridLines))
            
            drawLine(
                color = Color.DarkGray.copy(alpha = 0.5f),
                start = Offset(leftPadding, y),
                end = Offset(width, y),
                strokeWidth = 2f
            )
            
            drawIntoCanvas { canvas ->
                val paint = android.graphics.Paint().apply {
                    color = android.graphics.Color.WHITE
                    textSize = 36f
                }
                canvas.nativeCanvas.drawText(
                    String.format("%.2f", value),
                    10f,
                    y - 10f,
                    paint
                )
            }
        }
        
        // Draw X-axis
        drawLine(
            color = Color.White,
            start = Offset(leftPadding, graphHeight),
            end = Offset(width, graphHeight),
            strokeWidth = 3f
        )
        
        // Draw Y-axis
        drawLine(
            color = Color.White,
            start = Offset(leftPadding, 0f),
            end = Offset(leftPadding, graphHeight),
            strokeWidth = 3f
        )

        val path = Path()
        val fillPath = Path()
        val points = mutableListOf<Offset>()

        performances.forEachIndexed { index, value ->
            val normalizedY = 1 - ((value - minPerformance) / range)
            val x = leftPadding + index * stepX
            val y = graphHeight - (normalizedY * graphHeight)
            
            val offset = Offset(x, y)
            points.add(offset)
            
            // X-axis labels
            drawIntoCanvas { canvas ->
                val paint = android.graphics.Paint().apply {
                    color = android.graphics.Color.WHITE
                    textSize = 36f
                }
                canvas.nativeCanvas.drawText(
                    "T${index + 1}",
                    x - 20f,
                    graphHeight + 40f,
                    paint
                )
            }
        }

        if (points.isNotEmpty()) {
            path.moveTo(points.first().x, points.first().y)
            fillPath.moveTo(points.first().x, graphHeight)
            fillPath.lineTo(points.first().x, points.first().y)
            
            for (i in 0 until points.size - 1) {
                val current = points[i]
                val next = points[i + 1]
                
                val controlX1 = current.x + (next.x - current.x) / 2
                val controlY1 = current.y
                val controlX2 = current.x + (next.x - current.x) / 2
                val controlY2 = next.y
                
                path.cubicTo(controlX1, controlY1, controlX2, controlY2, next.x, next.y)
                fillPath.cubicTo(controlX1, controlY1, controlX2, controlY2, next.x, next.y)
            }
            
            fillPath.lineTo(points.last().x, graphHeight)
            fillPath.close()

            drawPath(
                path = fillPath,
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF03DAC6).copy(alpha = 0.4f), Color.Transparent),
                    startY = 0f,
                    endY = graphHeight
                )
            )

            drawPath(
                path = path,
                color = Color(0xFF03DAC6),
                style = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
            )

            points.forEach { point ->
                drawCircle(color = Color(0xFFFFD700), radius = 6.dp.toPx(), center = point)
            }
        }
    }
}
