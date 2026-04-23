package com.zenithflow.app.ui.composable.screen.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel
import com.zenithflow.app.R
import com.zenithflow.app.data.model.ServiceModel

private val serviceImageUrls = mapOf(
    1 to "https://images.unsplash.com/photo-1558494949-ef010cbdcc31?w=600",
    2 to "https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=600",
    3 to "https://images.unsplash.com/photo-1454165804606-c3d57bc86b40?w=600",
    4 to "https://images.unsplash.com/photo-1486312338219-ce68d2c6f44d?w=600",
    5 to "https://images.unsplash.com/photo-1563986768494-4dee2763ff3f?w=600",
    6 to "https://images.unsplash.com/photo-1551288049-bebda4e38f71?w=600",
    7 to "https://images.unsplash.com/photo-1551434678-e076c223a692?w=600",
    8 to "https://images.unsplash.com/photo-1518770660439-4636190af475?w=600",
)

private fun serviceImageModel(service: ServiceModel): Any =
    serviceImageUrls[service.id] ?: service.imageRes
import com.zenithflow.app.ui.composable.shared.SPRBTContentWrapper
import com.zenithflow.app.ui.composable.shared.SPRBTEmptyView
import com.zenithflow.app.ui.state.ZNFLDataUiState
import com.zenithflow.app.ui.theme.ZenithEmerald
import com.zenithflow.app.ui.theme.ZenithNavy
import com.zenithflow.app.ui.theme.ZenithEmeraldLight
import com.zenithflow.app.ui.viewmodel.ZNFLServiceViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: ZNFLServiceViewModel = koinViewModel(),
    onNavigateToServiceDetails: (serviceId: Int) -> Unit,
) {
    val servicesState by viewModel.servicesState.collectAsState()
    HomeContent(
        servicesState = servicesState,
        modifier = modifier,
        onNavigateToServiceDetails = onNavigateToServiceDetails
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun HomeContent(
    servicesState: ZNFLDataUiState<List<ServiceModel>>,
    modifier: Modifier = Modifier,
    onNavigateToServiceDetails: (serviceId: Int) -> Unit,
) {
    var selectedCategory by remember { mutableStateOf<String?>(null) }

    SPRBTContentWrapper(
        dataState = servicesState,
        dataPopulated = {
            val services = (servicesState as ZNFLDataUiState.Populated).data
            val featured = services.take(4)
            val categories = services.map { it.category }.distinct()
            val filtered =
                if (selectedCategory == null) services else services.filter { it.category == selectedCategory }

            Column(modifier = modifier.fillMaxSize()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = ZenithNavy,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "Welcome back",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = ZenithEmerald,
                                    fontWeight = FontWeight.SemiBold
                                )
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                "Explore Premium Services",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    color = Color.White,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            )
                        }
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(ZenithEmerald.copy(alpha = 0.2f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = ZenithEmerald,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }

                val pagerState = rememberPagerState(pageCount = { featured.size })
                LaunchedEffect(Unit) {
                    while (true) {
                        delay(4000)
                        pagerState.animateScrollToPage((pagerState.currentPage + 1) % featured.size)
                    }
                }
                Box {
                    HorizontalPager(
                        state = pagerState,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                    ) { page ->
                        val svc = featured[page]
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .clickable { onNavigateToServiceDetails(svc.id) }) {
                            AsyncImage(
                                model = serviceImageModel(svc),
                                contentDescription = svc.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(
                                                Color.Transparent,
                                                ZenithNavy.copy(alpha = 0.9f)
                                            )
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(16.dp)
                            ) {
                                Text(
                                    svc.name,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        color = Color.White,
                                        fontWeight = FontWeight.ExtraBold
                                    ),
                                    maxLines = 1
                                )
                                Text(
                                    "From £${"%.0f".format(svc.price)}",
                                    style = MaterialTheme.typography.bodySmall.copy(color = ZenithEmerald)
                                )
                            }
                        }
                    }
                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 8.dp),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        repeat(featured.size) { i ->
                            Box(
                                modifier = Modifier
                                    .padding(2.dp)
                                    .size(if (pagerState.currentPage == i) 20.dp else 6.dp)
                                    .clip(if (pagerState.currentPage == i) RoundedCornerShape(4.dp) else CircleShape)
                                    .background(
                                        if (pagerState.currentPage == i) ZenithEmerald else Color.White.copy(alpha = 0.5f)
                                    )
                            )
                        }
                    }
                }

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedCategory == null,
                            onClick = { selectedCategory = null },
                            label = { Text("All Solutions") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ZenithNavy,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                    items(categories) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = {
                                selectedCategory = if (selectedCategory == cat) null else cat
                            },
                            label = { Text(cat) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ZenithNavy,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(filtered) { service ->
                        ServiceCard(
                            service = service,
                            onClick = { onNavigateToServiceDetails(service.id) })
                    }
                }
            }
        },
        dataEmpty = {
            SPRBTEmptyView(
                primaryText = stringResource(R.string.services_state_empty_primary_text),
                modifier = Modifier.fillMaxSize()
            )
        },
    )
}

@Composable
private fun ServiceCard(service: ServiceModel, onClick: () -> Unit) {
    ElevatedCard(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            AsyncImage(
                model = serviceImageModel(service),
                contentDescription = service.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .background(ZenithEmerald)
            )
            Column(
                modifier = Modifier.padding(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(ZenithEmerald.copy(alpha = 0.12f))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        service.category,
                        style = MaterialTheme.typography.labelSmall.copy(color = ZenithEmerald)
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    service.name,
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Rounded.Timer,
                        contentDescription = null,
                        modifier = Modifier.size(12.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(3.dp))
                    Text(
                        "${service.durationMinutes} min",
                        style = MaterialTheme.typography.bodySmall.copy(color = MaterialTheme.colorScheme.onSurfaceVariant)
                    )
                    Spacer(Modifier.weight(1f))
                    Text(
                        "£${"%.0f".format(service.price)}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            color = ZenithNavy
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun ServicesPopulated(
    services: List<ServiceModel>,
    modifier: Modifier = Modifier,
    onNavigateToServiceDetails: (Int) -> Unit
) {
}
