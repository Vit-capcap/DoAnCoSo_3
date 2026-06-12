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


if (isset($_GET['id_sp'])) {
    $id_sp = $_GET['id_sp'];
    $stmt = $conn->prepare("

    SELECT Product.*, TypeProduct.Name_type
    FROM Product 
    JOIN TypeProduct ON Product.Id_type = TypeProduct.Id_type
    WHERE Id_sp = ?
    ");
    $stmt->bind_param("s", $id_sp);
    $stmt->execute();
    $result = $stmt->get_result();
    
    if ($row = $result->fetch_assoc()) {
        echo json_encode($row);
    } else {
        echo json_encode(["error" => "Not found"]);
    }

    $stmt->close();
    $conn->close();
} else {
    echo json_encode(["error" => "Missing ID"]);
}
?>
