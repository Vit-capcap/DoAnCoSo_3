<?php
ob_clean();
ob_end_clean(); // Loại bỏ mọi dữ liệu bị đệm trước khi xuất JSON

header('Content-Type: application/json; charset=utf-8');

$host     = 'localhost';
$username = 'root';
$password = '12345678';
$dbname   = 'Databse_DoAn3_QuanLyCuaHangSanPhamCongNghe';

$conn = new mysqli($host, $username, $password, $dbname);
if ($conn->connect_error) {
    http_response_code(500);
    echo json_encode(['success' => false, 'message' => 'Kết nối thất bại: ' . $conn->connect_error]);
    exit;
}

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $id_acc    = trim($_POST['Id_acc']);
    $email     = trim($_POST['Email']);
    $name      = trim($_POST['Name']);
    $phone     = trim($_POST['Phone']);
    $sex       = trim($_POST['Sex']);
    $day       = trim($_POST['Birthday']);
    $address   = trim($_POST['Address']);
    $img       = trim($_POST['Img']);

       // Kiểm tra nếu tham số thiếu
    if (empty($id_acc) || empty($email) || empty($name) || empty($phone) || empty($sex) || empty($address) || empty($day) || empty($img)) {
        http_response_code(400); // Bad request
        echo json_encode(['success' => false, 'message' => 'Thiếu tham số đầu vào']);
        exit;
    }

    $stmt = $conn->prepare("
        INSERT INTO User (Id_acc, Email, Name, Phone, Sex, Address, Birthday, Img) 
        VALUES (?, ?, ?, ?, ?, ?, ?, ?)
    ");

    $stmt->bind_param("ssssssss",$id_acc, $email, $name, $phone, $sex, $address, $day, $img);
    if ($stmt->execute()) {
        echo json_encode(['success' => true, 'message' => 'Thêm sản phẩm thành công']);
    } else {
        http_response_code(500);
        echo json_encode(['success' => false, 'message' => 'Lỗi khi thêm sản phẩm: ' . $stmt->error]);
    }

    $stmt->close();
    $conn->close();
    exit;
}
// error_reporting(0); // Ẩn cảnh báo PHP
// ini_set('display_errors', 0); // Không in lỗi ra trình duyệt
http_response_code(405);
echo json_encode(['success' => false, 'message' => 'Chỉ hỗ trợ phương thức POST']);
exit;
?>