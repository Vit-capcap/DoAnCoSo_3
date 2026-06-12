<?php
// KHÔNG có khoảng trắng trước <?php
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

if ($_SERVER['REQUEST_METHOD'] === 'GET' && isset($_GET['Id_sp'])) {
    $id_sp = trim($_GET['Id_sp']);

    if (empty($id_sp)) {
        http_response_code(400);
        echo json_encode([
            'success' => false,
            'message' => 'Thiếu ID sản phẩm'
        ]);
        exit;
    }

    $stmt = $conn->prepare("SELECT * FROM Product WHERE Id_sp = ?");
    $stmt->bind_param('s', $id_sp);
    $stmt->execute();
    $result = $stmt->get_result();

    if ($result && $result->num_rows > 0) {
        $product = $result->fetch_assoc();
        echo json_encode([
            'success' => true,
            'product' => $product
        ], JSON_UNESCAPED_UNICODE);
    } else {
        http_response_code(404);
        echo json_encode([
            'success' => false,
            'message' => "Không tìm thấy sản phẩm với ID: $id_sp"
        ]);
    }

    $stmt->close();
    $conn->close();
    exit;
}

http_response_code(400);
echo json_encode([
    'success' => false,
    'message' => 'Thiếu tham số id_sp hoặc phương thức không hỗ trợ'
]);
exit;
?>
