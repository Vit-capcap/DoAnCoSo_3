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

if ($_SERVER['REQUEST_METHOD'] === 'GET' && isset($_GET['Id_bill'])) {
    $id_bill = trim($_GET['Id_bill']);

    if (empty($id_bill)) {
        http_response_code(400);
        echo json_encode([
            'success' => false,
            'message' => 'Thiếu ID sản phẩm'
        ]);
        exit;
    }

    //Id_bill, Day_mua, Day_nhan, Id_sp, Name_sp, Img_sp_1, Type_sp, So_luong, Price, Id_acc, Email, Phone, Address, Payment_method, Price_sp, Price_ship, Price_total
    $stmt = $conn->prepare("SELECT * FROM Bill WHERE Id_bill = ? ");
    $stmt->bind_param('s', $id_bill);
    $stmt->execute();
    $result = $stmt->get_result();

    if ($result && $result->num_rows > 0) {
        $bill = $result->fetch_assoc();
        echo json_encode([
            'success' => true,
            'bill' => $bill
        ], JSON_UNESCAPED_UNICODE);
    } else {
        http_response_code(404);
        echo json_encode([
            'success' => false,
            'message' => "Không tìm thấy sản phẩm với ID: $id_bill"
        ]);
    }

    $stmt->close();
    $conn->close();
    exit;
}

http_response_code(400);
echo json_encode([
    'success' => false,
    'message' => 'Thiếu tham số id_sp hoặc phương thức không hỗ trợ'
]);
exit;
?>
