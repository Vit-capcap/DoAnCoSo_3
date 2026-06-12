<?php
ob_clean();
header('Content-Type: application/json; charset=utf-8');

// Kết nối CSDL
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

// Lấy dữ liệu tìm kiếm nếu có
$search = isset($_GET['search']) ? $conn->real_escape_string($_GET['search']) : '';

// Tạo câu truy vấn SQL
$sql = "
  SELECT Product.*, Revenue.So_luong_ban, TypeProduct.Name_type
  FROM Product 
  JOIN Revenue ON Product.Id_sp = Revenue.Id_sp
  JOIN TypeProduct ON Product.Id_type = TypeProduct.Id_type
";

if (!empty($search)) {
    $sql .= " WHERE Product.Name_sp LIKE '%$search%' OR TypeProduct.Name_type LIKE '%$search%'";
}

$result = $conn->query($sql);

$products = [];
if ($result && $result->num_rows > 0) {
    while ($row = $result->fetch_assoc()) {
        $products[] = $row;
    }
}

// Trả về kết quả JSON
echo json_encode($products);
$conn->close();
?>
