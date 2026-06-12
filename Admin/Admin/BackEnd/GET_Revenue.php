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
  SELECT Revenue.*, Product.Name_sp
  FROM Revenue 
  JOIN Product ON Revenue.Id_sp = Product.Id_sp
";

if (!empty($search)) {
    $sql .= " WHERE Product.Name_sp LIKE '%$search%' OR Revenue.Id_sp LIKE '%$search%'";
}

$result = $conn->query($sql);

$revenues = [];
$total_price = 0.0;

if ($result && $result->num_rows > 0) {
    while ($row = $result->fetch_assoc()) {
        $revenues[] = $row;

        $price = floatval($row['Price_total']);
        $total_price += $price;
    }
}

// Trả về kết quả JSON đúng
echo json_encode($revenues);

$conn->close();
?>
