package com.security.Jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    // Khóa bí mật dùng để ký và giải mã token (tối thiểu 256-bit)
    private static final String SECRET_KEY = "9a4f2c8d3b7a1e5f8g9h0i1j2k3l4m5n6o7p8q9r0s1t2u3v4w5x6y7z8a9b0c1d";

    // Hàm chuyển chuỗi ký tự SECRET_KEY thành dạng Key mã hóa của Java
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
    }

    // 1. Tạo JWT Token từ User Details
    public String generateToken(UserDetails userDetails) {
        long bay_gio = System.currentTimeMillis();
        long mot_ngay = 1000 * 60 * 60 * 24; // 24 giờ tính bằng mili-giây

        return Jwts.builder()
                .subject(userDetails.getUsername()) // Đưa username vào phần Subject của token
                .issuedAt(new Date(bay_gio)) // Thời điểm phát hành token
                .expiration(new Date(bay_gio + mot_ngay)) // Thời điểm token hết hạn
                .signWith(getSigningKey()) // Ký token bằng Secret Key
                .compact(); // Nén và chuyển thành chuỗi String
    }

    // 2. Trích xuất Username từ Token
    public String extractUsername(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey()) // Xác thực chữ ký bằng Secret Key
                .build()
                .parseSignedClaims(token) // Phân tích token
                .getPayload() // Lấy phần dữ liệu (Payload) bên trong token
                .getSubject(); // Lấy giá trị Subject (chính là username)
    }

    // 3. Lấy thời gian hết hạn của token
    private Date extractExpiration(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration();
    }

    // 4. Kiểm tra token đã hết hạn chưa
    private boolean isTokenExpired(String token) {
        Date han_dung = extractExpiration(token);
        return han_dung.before(new Date()); // Nếu hạn dùng trước thời điểm hiện tại -> đã hết hạn
    }

    // 5. Kiểm tra tính hợp lệ của token
    public boolean isTokenValid(String token, UserDetails userDetails) {
        String username_trong_token = extractUsername(token);
        String username_he_thong = userDetails.getUsername();

        // Token hợp lệ nếu username trùng khớp và token chưa hết hạn
        return username_trong_token.equals(username_he_thong) && !isTokenExpired(token);
    }
}
