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

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    // Nhận dữ liệu POST
    $id_acc   = trim($_POST['Id_acc'] ?? '');
    $name     = trim($_POST['Name'] ?? '');
    $email    = trim($_POST['Email'] ?? '');
    $phone    = trim($_POST['Phone'] ?? '');
    $sex      = trim($_POST['Sex'] ?? '');
    $address  = trim($_POST['Address'] ?? '');
    $birthday = trim($_POST['Birthday'] ?? '');
    $img      = trim($_POST['Img'] ?? ''); // Có thể là URL hoặc base64 nếu gửi ảnh

    if (empty($id_acc)) {
        http_response_code(400);
        echo json_encode([
            'success' => false,
            'message' => 'Thiếu Id_acc'
        ]);
        exit;
    }

    // Chuẩn bị câu truy vấn UPDATE
    $stmt = $conn->prepare("
        UPDATE User
        SET Name = ?, Email = ?, Phone = ?, Sex = ?, Address = ?, Img = ?, Birthday = ?
        WHERE Id_acc = ?
    ");
    $stmt->bind_param('ssssssss', $name, $email, $phone, $sex, $address, $img, $birthday, $id_acc);

    if ($stmt->execute()) {
        echo json_encode([
            'success' => true,
            'message' => 'Cập nhật thông tin người dùng thành công'
        ]);
    } else {
        http_response_code(500);
        echo json_encode([
            'success' => false,
            'message' => 'Lỗi khi cập nhật: ' . $stmt->error
        ]);
    }

    $stmt->close();
    $conn->close();
    exit;
}

http_response_code(405);
echo json_encode([
    'success' => false,
    'message' => 'Phương thức không được hỗ trợ'
]);
exit;
?>
