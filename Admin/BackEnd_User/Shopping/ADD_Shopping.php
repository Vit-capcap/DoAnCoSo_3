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
    echo json_encode(['success' => false, 'message' => 'Kết nối thất bại: ' . $conn->connect_error]);
    exit;
}

if ($_SERVER['REQUEST_METHOD'] === 'POST') {

    $id_sp             = trim($_POST['Id_sp'] ?? '');
    $id_acc            = trim($_POST['Id_acc'] ?? '');
    $so_luong_shopping = intval($_POST['So_luong_shopping'] ?? 0);
    $price_shopping    = floatval($_POST['Price_shopping'] ?? 0);
    $day_shopping      = trim($_POST['Day_shopping'] ?? '');

    // Kiểm tra dữ liệu đầu vào
    if (empty($id_sp) || empty($id_acc) || $so_luong_shopping <= 0 || $price_shopping <= 0 || empty($day_shopping)) {
        http_response_code(400);
        echo json_encode(['success' => false, 'message' => 'Thiếu hoặc sai dữ liệu đầu vào']);
        exit;
    }

    // Sinh ID mới
    $result = $conn->query("SELECT Id_shopping FROM Shopping ORDER BY Id_shopping DESC LIMIT 1");
    $id_shopping = "Shop001"; // Mặc định nếu bảng rỗng

    if ($result && $row = $result->fetch_assoc()) {
        $lastIdRaw = intval(substr($row['Id_shopping'], 4)); // cắt "Shop"
        $nextIdNum = $lastIdRaw + 1;
        $id_shopping = 'Shop' . str_pad($nextIdNum, 3, '0', STR_PAD_LEFT); // Shop01, Shop02, ...
    }

    $stmt = $conn->prepare("
        INSERT INTO Shopping (Id_shopping, Id_sp, Id_acc, So_luong_shopping, Price_shopping, Day_shopping)
        VALUES (?, ?, ?, ?, ?, ?)
    ");

    $stmt->bind_param("sssids", $id_shopping, $id_sp, $id_acc, $so_luong_shopping, $price_shopping, $day_shopping);

    if ($stmt->execute()) {
        echo json_encode([
            'success' => true,
            'message' => 'Thêm sản phẩm thành công'
        ]);
    } else {
        http_response_code(500);
        echo json_encode(['success' => false, 'message' => 'Lỗi khi thêm sản phẩm: ' . $stmt->error]);
    }

    $stmt->close();
    $conn->close();
    exit;
}

http_response_code(405);
echo json_encode(['success' => false, 'message' => 'Chỉ hỗ trợ phương thức POST']);
exit;
?>
