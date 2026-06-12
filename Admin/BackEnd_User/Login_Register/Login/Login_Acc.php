<?php
// KHÔNG có khoảng trắng trước <?php
ob_clean(); 
header('Content-Type: application/json; charset=utf-8');

// Cấu hình kết nối
$host     = 'localhost';
$username = 'root';
$password = '12345678';
$dbname   = 'Databse_DoAn3_QuanLyCuaHangSanPhamCongNghe';

// Kết nối MySQL
$conn = new mysqli($host, $username, $password, $dbname);
if ($conn->connect_error) {
    http_response_code(500);
    echo json_encode([
        'success' => false,
        'message' => 'Kết nối thất bại: ' . $conn->connect_error
    ]);
    exit;
}

// Kiểm tra nếu là phương thức GET và có tham số Email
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

    // Truy vấn dữ liệu từ bảng ACC
    $stmt = $conn->prepare("
        SELECT Id_acc, Email, Password
        FROM ACC
        WHERE Email = ?
    ");
    $stmt->bind_param('s', $email);
    $stmt->execute();
    $result = $stmt->get_result();

    if ($result && $result->num_rows > 0) {
        $acc = $result->fetch_assoc();
        echo json_encode([
            'success' => true,
            'acc' => $acc
        ], JSON_UNESCAPED_UNICODE);
    } else {
        http_response_code(404);
        echo json_encode([
            'success' => false,
            'message' => "Email này chưa được đăng ký"
        ]);
    }

    $stmt->close();
    $conn->close();
    exit;
}

// Nếu không phải GET hoặc thiếu tham số
http_response_code(400);
echo json_encode([
    'success' => false,
    'message' => 'Thiếu tham số Email hoặc phương thức không hợp lệ'
]);
exit;
?>
