<?php
// ==== KẾT NỐI DATABASE ====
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

if ($_SERVER['REQUEST_METHOD'] === 'POST' && isset($_POST['id'])) {
    $id = $_POST['id'];

    // Xóa trong bảng Revenue trước
    $stmt1 = $conn->prepare("DELETE FROM Revenue WHERE Id_sp = ?");
    $stmt1->bind_param("s", $id);
    $success1 = $stmt1->execute();
    $stmt1->close();

    // Nếu xóa Revenue thành công thì tiếp tục xóa Product
    if ($success1) {
        $stmt2 = $conn->prepare("DELETE FROM Product WHERE Id_sp = ?");
        $stmt2->bind_param("s", $id);
        $success2 = $stmt2->execute();
        $stmt2->close();

        if ($success2) {
            echo "success";
        } else {
            echo "error_product";
        }
    } else {
        echo "error_revenue";
    }

    $conn->close();
} else {
    echo "invalid_request";
}
