<?php
header('Content-Type: application/json');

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

$sql = "SELECT Id_type, Name_type FROM TypeProduct";
$result = $conn->query($sql);

$categories = [];
while ($row = $result->fetch_assoc()) {
    $categories[] = [
        'id' => $row['Id_type'],
        'name' => $row['Name_type']
    ];
}

$conn->close();

echo json_encode($categories);
exit;
?>
