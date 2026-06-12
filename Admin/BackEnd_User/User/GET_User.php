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

if ($_SERVER['REQUEST_METHOD'] === 'GET' && isset($_GET['id_acc'])) {
    $id_acc = trim($_GET['id_acc']);

    if (empty($id_acc)) {
        http_response_code(400);
        echo json_encode([
            'success' => false,
            'message' => 'Thiếu ID sản phẩm'
        ]);
        exit;
    }

    $stmt = $conn->prepare("
        SELECT Id_acc, Name, Email, Phone, Sex, Address, Img, Birthday
        FROM User
        WHERE Id_acc = ?
    ");
    $stmt->bind_param('s', $id_acc);
    $stmt->execute();
    $result = $stmt->get_result();

    if ($result && $result->num_rows > 0) {
        $user = $result->fetch_assoc();
        echo json_encode([
            'success' => true,
            'user' => $user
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
