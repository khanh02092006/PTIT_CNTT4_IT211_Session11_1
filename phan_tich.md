Lỗi 1: Dùng Math.floor thay vì Math.ceil cho cân nặng
Quy tắc nói "mỗi kg tiếp theo hoặc phân số của kg tính thêm 10.000", nghĩa là 1.5kg phải tính như 2kg (làm tròn lên).
Nhưng code đang dùng Math.floor(weightKg - 1):

1.5kg thì Math.floor(0.5) = 0, phí = 50.000 + 0 = 50.000 (sai, phải là 60.000)
2.3kg thì Math.floor(1.3) = 1, phí = 50.000 + 10.000 = 60.000 (sai, phải là 70.000)

Lỗi 2: Tính phí khoảng cách sai tại ngưỡng biên
Chỉ phần km vượt quá 10km mới tính phí, nhưng code đang nhân toàn bộ distanceKm:

49km thì code tính 49 x 5.000 = 245.000, đúng phải là (49 - 10) x 5.000 = 195.000
50km thì code tính 50 x 4.000 = 200.000, đúng phải là (50 - 10) x 4.000 = 160.000