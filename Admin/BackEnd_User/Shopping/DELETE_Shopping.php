<?php
ob_clean();
header('Content-Type: application/json; charset=utf-8');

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

if ($_SERVER['REQUEST_METHOD'] === 'POST' && isset($_POST['Id_shopping'])) {
    $id_shopping = trim($_POST['Id_shopping']);

    $stmt = $conn->prepare("DELETE FROM Shopping WHERE Id_shopping = ?");
    $stmt->bind_param('s', $id_shopping);
    $stmt->execute();

    if ($stmt->affected_rows > 0) {
        echo json_encode([
            'success' => true,
            'message' => "Đã xóa sản phẩm có ID: $id_shopping"
        ], JSON_UNESCAPED_UNICODE);
    } else {
        http_response_code(404);
        echo json_encode([
            'success' => false,
            'message' => "Không tìm thấy sản phẩm với ID: $id_shopping"
        ]);
    }

    $stmt->close();
    $conn->close();
    exit;
}

http_response_code(400);
echo json_encode([
    'success' => false,
    'message' => 'Thiếu tham số Id_shopping hoặc phương thức không hỗ trợ'
]);
exit;
?>
