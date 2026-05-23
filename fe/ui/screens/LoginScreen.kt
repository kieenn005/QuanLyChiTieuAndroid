package fe.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LoginScreen(
    onCancelClick: () -> Unit,
    onGoogleLoginClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1E1E1E)) // Nền tối ở phía trên
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header (Thanh trên cùng nền tối)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 48.dp, start = 16.dp, end = 16.dp, bottom = 24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Hủy",
                    color = Color.LightGray,
                    fontSize = 16.sp,
                    modifier = Modifier.clickable { onCancelClick() }
                )
                
                Spacer(modifier = Modifier.weight(1f))
                
                Text(
                    text = "Đăng nhập",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.offset(x = (-16).dp) // Bù trừ chữ Hủy để căn giữa tuyệt đối hơn
                )
                
                Spacer(modifier = Modifier.weight(1f))
            }

            // Phần nội dung chính (Card bo góc màu trắng)
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)),
                color = Color.White
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(48.dp))

                    // Hình minh họa (Placeholder cho Illustration)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp)
                            .background(Color(0xFFF0F5F9), shape = RoundedCornerShape(16.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "[Hình minh họa: Gia đình & Chó]", 
                            color = Color.Gray
                        )
                        // TODO: Thay thế bằng Image thực tế
                        // Image(painter = painterResource(id = R.drawable.ic_login_illustration), contentDescription = null)
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Dòng chữ mô tả
                    Text(
                        text = "Sau khi đăng nhập, bạn có thể sao lưu dữ liệu của mình trong thời gian thực!",
                        fontSize = 16.sp,
                        color = Color.DarkGray,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    // Nút Đăng nhập bằng Google
                    Button(
                        onClick = onGoogleLoginClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFF0F0F0),
                            contentColor = Color.Black
                        ),
                        shape = RoundedCornerShape(24.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                    ) {
                        // TODO: Thay Icon bằng logo Google thật (R.drawable.ic_google)
                        Text(
                            text = "G", 
                            color = Color.Red, 
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = "Đăng nhập bằng Google",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    // Phần Text chính sách bảo mật ở dưới cùng
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(bottom = 32.dp)
                    ) {
                        Text(
                            text = "Bằng cách đăng nhập, bạn đồng ý với Thỏa thuận người dùng\nvà Chính sách quyền riêng tư",
                            fontSize = 12.sp,
                            color = Color.Gray,
                            textAlign = TextAlign.Center,
                            lineHeight = 18.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Điều khoản sử dụng",
                                fontSize = 12.sp,
                                color = Color(0xFFFFCA28), // Màu vàng giống app mẫu
                                modifier = Modifier.clickable { /* Mở điều khoản */ }
                            )
                            Spacer(modifier = Modifier.width(32.dp))
                            Text(
                                text = "Chính sách bảo mật",
                                fontSize = 12.sp,
                                color = Color(0xFFFFCA28), // Màu vàng
                                modifier = Modifier.clickable { /* Mở chính sách */ }
                            )
                        }
                    }
                }
            }
        }
    }
}
