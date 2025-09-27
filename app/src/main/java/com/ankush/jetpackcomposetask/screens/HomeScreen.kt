package com.ankush.jetpackcomposetask.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.times
import com.ankush.jetpackcomposetask.R
import com.ankush.jetpackcomposetask.models.AppointmentDetails
import com.ankush.jetpackcomposetask.models.Category
import com.ankush.jetpackcomposetask.models.DateItem
import com.ankush.jetpackcomposetask.models.DoctorItem
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import kotlin.math.floor


@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    val query = remember { mutableStateOf("") }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = colorResource(R.color.appBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.size(40.dp).clip(CircleShape)) {
                    Image(
                        painter = painterResource(id = R.drawable.profile),
                        contentDescription = "Profile Image",
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Box(modifier = Modifier.wrapContentSize()) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(color = colorResource(R.color.white)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = Color.Black
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Search field
            TextField(
                value = query.value,
                onValueChange = { query.value = it },
                placeholder = {
                    Text("Search by doctor's name", color = Color.Gray, fontSize = 14.sp)
                },
                singleLine = true,
                maxLines = 1,
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Icon",
                        tint = Color.Gray
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                    cursorColor = colorResource(R.color.appBackground),
                    unfocusedContainerColor = colorResource(R.color.white),
                    focusedContainerColor = colorResource(R.color.white)
                ),
                shape = RoundedCornerShape(24.dp),
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Done
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(vertical = 15.dp)) {
                    DateSelectorComponent()
                    Spacer(modifier = Modifier.height(15.dp))
                    DoctorCardComponent()
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            CategorySelectorComponent()
            Spacer(modifier = Modifier.height(30.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Upcoming Schedule",
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    fontSize = 16.sp
                )
                Text(
                    text = "See All",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            AppointmentListVerticalScroll()
        }
    }
}

@Composable
fun DateSelectorComponent() {
    val mockDatesList = remember { mutableStateListOf<DateItem>() }
    LaunchedEffect(Unit) {
        mockDatesList.clear()
        mockDatesList.addAll(
            listOf(
                DateItem(1, "Sun", 15),
                DateItem(2, "Mon", 16),
                DateItem(3, "Tue", 17),
                DateItem(4, "Wed", 18),
                DateItem(5, "Thu", 19),
                DateItem(6, "Fri", 20),
                DateItem(7, "Sat", 21),
            )
        )
    }
    var selectedId by remember { mutableIntStateOf(4) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        mockDatesList.forEach { dateItem ->
            DateItemCard(
                dateItem = dateItem,
                isSelected = dateItem.id == selectedId,
                onClick = { selectedId = dateItem.id },
                cardModifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 4.dp)
            )
        }
    }
}

@Composable
fun DateItemCard(
    dateItem: DateItem,
    isSelected: Boolean,
    onClick: () -> Unit,
    cardModifier: Modifier = Modifier
) {
    val dateCircleBackgroundColor = if (isSelected) Color.White else Color(0xFFE0E0E0)
    val backgroundColor = if (isSelected) Color(0xFFFFC107) else Color(0xFFF5F5F5)
    val dayColor = if (isSelected) Color.White else Color(0xFFB0B0B0)
    val dateColor = Color.Black

    Column(
        modifier = cardModifier
            .height(75.dp)
            .background(backgroundColor, RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceAround
    ) {
        Text(text = dateItem.day, color = dayColor, fontSize = 14.sp)
        Spacer(modifier = Modifier.height(2.dp))
        Box(
            modifier = Modifier
                .size(30.dp)
                .background(dateCircleBackgroundColor, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = dateItem.date.toString(),
                color = dateColor,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
        }
    }
}

@Composable
fun DoctorCardComponent() {
    val doctors = remember { mutableStateListOf<DoctorItem>() }
    LaunchedEffect(Unit) {
        doctors.clear()
        doctors.addAll(
            listOf(
                DoctorItem("Ralph Edward", "Dentist Specialist", 4.8, "R", Color(0xFFFAE4F6)),
                DoctorItem("Bessie Cooper", "Surgery Specialist", 4.6, "B", Color(0xFFF0F0F0)),
                DoctorItem("Annette Black", "Urology Specialist", 4.2, "A", Color(0xFFE4F6EB)),
                DoctorItem("Black", "Urology Specialist", 4.2, "A", Color(0xFFFAE4F6)),
            )
        )
    }

    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val spacing = 8.dp
        val outerPadding = 8.dp
        val density = LocalDensity.current

        val cardWidth = remember(maxWidth) {
            with(density) {
                val maxPx = maxWidth.toPx()
                val totalPaddingPx = (outerPadding * 2).toPx()
                val totalSpacingPx = (2 * spacing).toPx()
                floor((maxPx - totalPaddingPx - totalSpacingPx) / 3f).toDp()
            }
        }

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = outerPadding),
            horizontalArrangement = Arrangement.spacedBy(spacing)
        ) {
            items(doctors) { doctor ->
                Card(
                    modifier = Modifier
                        .width(cardWidth)
                        .height(100.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = doctor.backgroundColor),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .padding(top = 12.dp, start = 10.dp, bottom = 12.dp)
                            .fillMaxSize(),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Surface(
                                modifier = Modifier.size(32.dp),
                                shape = CircleShape,
                                color = Color.White
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = doctor.imagePlaceholderText,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Black
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier
                                    .background(Color.White, RoundedCornerShape(topStart = 8.dp, bottomStart = 8.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(text = "⭐", fontSize = 10.sp)
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = doctor.rating.toString(),
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 12.sp,
                                    color = Color.Black
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = doctor.name,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 12.sp,
                            color = Color.Black,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = doctor.specialty,
                            fontSize = 9.sp,
                            maxLines = 1,
                            color = Color.Gray
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CategorySelectorComponent() {
    val mockCategories = remember { mutableStateListOf<Category>() }

    LaunchedEffect(Unit) {
        mockCategories.clear()
        mockCategories.addAll(
            listOf(
                Category(1, "Hospital", R.drawable.hospital_icon),
                Category(2, "Consultant", R.drawable.conversation),
                Category(3, "Acupuncture", R.drawable.hospital_icon),
                Category(4, "Pharmacy", R.drawable.conversation),
            )
        )
    }

    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(mockCategories, key = { it.id }) { category ->
            Row(
                modifier = Modifier
                    .background(Color.White, RoundedCornerShape(25.dp))
                    .height(50.dp)
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(35.dp)
                        .background(Color(0xFFF0F0F0), CircleShape)
                        .padding(4.dp),
                    contentAlignment = Alignment.Center
                ) {
                    if (category.imageResId != 0) {
                        Image(
                            painter = painterResource(id = category.imageResId),
                            contentDescription = category.name,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = category.name,
                    color = Color.Black,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun AppointmentListVerticalScroll() {
    val mockAppointments = remember { mutableStateListOf<AppointmentDetails>() }

    LaunchedEffect(Unit) {
        mockAppointments.clear()
        mockAppointments.addAll(
            listOf(AppointmentDetails(id = 1, doctorName = "Dr. Lailas Russell", specialty = "Dermatologist Specialist", dateTime = "20 September - 12:30 - 1:30 PM", imageResId = R.drawable.profile),
                AppointmentDetails(id = 2, doctorName = "Dr. Emma Johnson", specialty = "Cardiologist Specialist", dateTime = "21 September - 02:00 - 3:00 PM", imageResId = R.drawable.profile)
            )
        )
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        mockAppointments.forEach { details ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(contentAlignment = Alignment.Center) {
                                Image(
                                    painter = painterResource(id = details.imageResId),
                                    contentDescription = "Profile",
                                    modifier = Modifier
                                        .size(45.dp)
                                        .clip(CircleShape)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = details.doctorName,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    maxLines = 1,
                                    color = Color.Black
                                )
                                Text(
                                    text = details.specialty,
                                    fontSize = 12.sp,
                                    maxLines = 1,
                                    color = Color.Gray
                                )
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Image(
                                painter = painterResource(id = R.drawable.chat_icon),
                                contentDescription = "Chat",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.size(30.dp)
                            )
                            Image(
                                painter = painterResource(id = R.drawable.telephone_call),
                                contentDescription = "Call",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFF5F5F5), RoundedCornerShape(20.dp))
                            .padding(vertical = 14.dp, horizontal = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = details.dateTime,
                            fontWeight = FontWeight.Medium,
                            fontSize = 15.sp,
                            color = Color.Black
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    HomeScreen()
}
