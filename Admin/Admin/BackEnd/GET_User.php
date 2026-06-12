<?php
header('Content-Type: application/json');

// Kết nối cơ sở dữ liệu
$host     = 'localhost';
$username = 'root';
$password = '12345678';
$dbname   = 'Databse_DoAn3_QuanLyCuaHangSanPhamCongNghe';

$conn = new mysqli($host, $username, $password, $dbname);
if ($conn->connect_error) {
    http_response_code(500);
    echo json_encode([
        'success' => false,
        'message' => 'Kết nối thất bại: ' . $conn->connect_error
    ]);
    exit;
}

// Câu truy vấn: (Lưu ý thêm dấu nháy cho chuỗi QL00000000)
$sql = "SELECT * FROM User WHERE Id_acc = 'QL00000000'";
$result = $conn->query($sql);

// Kiểm tra kết quả
if ($result) {
    $user = [];
    while ($row = $result->fetch_assoc()) {
        $user[] = $row;
    }

    echo json_encode([
        'success' => true,
        'data' => $user
    ]);
} else {
    http_response_code(500);
    echo json_encode([
        'success' => false,
        'message' => 'Lỗi truy vấn: ' . $conn->error
    ]);
}

$conn->close();
exit;
?>
