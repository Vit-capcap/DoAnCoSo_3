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

if ($_SERVER['REQUEST_METHOD'] === 'GET' && isset($_GET['Email'])) {
    $email = trim($_GET['Email']);

    if (empty($email)) {
        http_response_code(400);
        echo json_encode([
            'success' => false,
            'message' => 'Email không được để trống'
        ]);
        exit;
    }

    $stmt = $conn->prepare("SELECT Id_acc, Email FROM ACC WHERE Email = ?");
    $stmt->bind_param('s', $email);
    $stmt->execute();
    $result = $stmt->get_result();

    if ($result && $result->num_rows > 0) {
        // Email tồn tại
        echo json_encode([
            'success' => true,
            'message' => 'Email đã tồn tại'
        ], JSON_UNESCAPED_UNICODE);
    } else {
        // Email không tồn tại
        http_response_code(404);
        echo json_encode([
            'success' => false,
            'message' => 'Email không tồn tại'
        ], JSON_UNESCAPED_UNICODE);
    }

    $stmt->close();
    $conn->close();
    exit;
}

// Nếu không đúng phương thức hoặc thiếu tham số
http_response_code(400);
echo json_encode([
    'success' => false,
    'message' => 'Thiếu tham số Email hoặc phương thức không hợp lệ'
]);
exit;
?>
