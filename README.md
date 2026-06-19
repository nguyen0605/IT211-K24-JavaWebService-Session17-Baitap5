# BT5 - Thiết kế bảo mật cho Game Arcade

## Chiến lược kết hợp URL và method security

Tôi kết hợp 2 lớp bảo vệ:

1. `requestMatchers` trong `SecurityConfig`
   - Chặn sớm theo vùng URL.
   - Phù hợp cho các nhóm API lớn như `/admin/**`, `/moderator/**`, `/games/**`, `/profile/**`.
   - Giúp cấu hình tổng thể rõ và giảm rủi ro quên bảo vệ endpoint mới.

2. `@PreAuthorize` và `@Secured` trong Controller
   - `@Secured` dùng cho luật đơn giản theo vai trò.
   - `@PreAuthorize` dùng cho luật chi tiết có điều kiện động, ví dụ phụ thuộc `gameId` hoặc dữ liệu thật từ service.

## Ví dụ đã triển khai

- `requestMatchers("/admin/**").hasRole("ADMIN")`
- `requestMatchers("/moderator/**").hasAnyRole("GAME_MODERATOR", "ADMIN")`
- `requestMatchers("/games/**", "/profile/**").authenticated()`

Method-level:

- `@Secured` cho xem profile, xem danh sách game, xem thống kê.
- `@PreAuthorize` cho chơi game, gửi bình luận, xóa game với điều kiện động qua SpEL.

## Tài khoản mẫu

- `player.one / 123456`
- `mod.anna / 123456`
- `admin.root / 123456`
