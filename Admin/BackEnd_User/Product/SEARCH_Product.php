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

if ($_SERVER['REQUEST_METHOD'] === 'GET') {
    $search     = isset($_GET['Search']) ? trim($_GET['Search']) : '';
    $name       = isset($_GET['Name_sp']) ? trim($_GET['Name_sp']) : '';
    $category   = isset($_GET['Id_type']) ? trim($_GET['Id_type']) : '';
    $min_price  = isset($_GET['Min_Price']) ? trim($_GET['Min_Price']) : '';
    $max_price  = isset($_GET['Max_Price']) ? trim($_GET['Max_Price']) : '';

    $sql = "
        SELECT Product.Id_sp
        FROM Product
        JOIN TypeProduct ON Product.Id_type = TypeProduct.Id_type
        WHERE 1=1
    ";
    $params = [];
    $types  = "";

    if (!empty($search)) {
        $sql .= " AND (Product.Name_sp LIKE ? OR TypeProduct.Name_type LIKE ?)";
        $params[] = '%' . $search . '%';
        $params[] = '%' . $search . '%';
        $types   .= "ss";
    }

    if (!empty($name)) {
        $sql .= " AND Product.Name_sp LIKE ?";
        $params[] = '%' . $name . '%';
        $types   .= "s";
    }

    if (!empty($category)) {
        $sql .= " AND Product.Id_type = ?";
        $params[] = $category;
        $types   .= "s";
    }

    if ($min_price !== '' && is_numeric($min_price)) {
        $sql .= " AND Product.Price >= ?";
        $params[] = floatval($min_price);
        $types   .= "d";
    }

    if ($max_price !== '' && is_numeric($max_price)) {
        $sql .= " AND Product.Price <= ?";
        $params[] = floatval($max_price);
        $types   .= "d";
    }

    $stmt = $conn->prepare($sql);
    if (!$stmt) {
        http_response_code(500);
        echo json_encode([
            'success' => false,
            'message' => 'Lỗi chuẩn bị truy vấn: ' . $conn->error
        ]);
        exit;
    }

    if (!empty($params)) {
        $stmt->bind_param($types, ...$params);
    }

    $stmt->execute();
    $result = $stmt->get_result();

    $list_id_sp = [];
    while ($row = $result->fetch_assoc()) {
        $list_id_sp[] = $row['Id_sp'];
    }

    if (count($list_id_sp) > 0) {
        echo json_encode([
            'success' => true,
            'list_id_sp' => $list_id_sp
        ], JSON_UNESCAPED_UNICODE);
    } else {
        http_response_code(404);
        echo json_encode([
            'success' => false,
            'message' => 'Không tìm thấy sản phẩm phù hợp'
        ]);
    }

    $stmt->close();
    $conn->close();
    exit;
}

http_response_code(400);
echo json_encode([
    'success' => false,
    'message' => 'Phương thức không hợp lệ hoặc thiếu tham số'
]);
exit;
?>
