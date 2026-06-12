<?php
ob_clean();
header('Content-Type: application/json; charset=utf-8');

if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    http_response_code(405);
    echo json_encode([
        'success' => false,
        'message' => 'Chỉ hỗ trợ phương thức POST'
    ]);
    exit;
}

// Kết nối cơ sở dữ liệu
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

// Nhận dữ liệu từ POST
$id_sp     = trim($_POST['id_sp'] ?? '');
$name_sp   = trim($_POST['name_sp'] ?? '');
$xuat_su   = trim($_POST['origin'] ?? '');
$price     = floatval($_POST['price'] ?? 0.0);
$price_old = floatval($_POST['old_price'] ?? 0.0);
$so_luong  = intval($_POST['quantity'] ?? 0);
$thong_so  = trim($_POST['specs'] ?? '');
$mo_ta     = trim($_POST['description'] ?? '');

// Kiểm tra ID sản phẩm có rỗng không
if (empty($id_sp)) {
    http_response_code(400);
    echo json_encode([
        'success' => false,
        'message' => 'Thiếu ID sản phẩm'
    ]);
    $conn->close();
    exit;
}

// Kiểm tra sản phẩm có tồn tại không
$stmtCheck = $conn->prepare("SELECT 1 FROM Product WHERE Id_sp = ?");
$stmtCheck->bind_param("s", $id_sp);
$stmtCheck->execute();
$stmtCheck->store_result();

if ($stmtCheck->num_rows === 0) {
    http_response_code(404);
    echo json_encode([
        'success' => false,
        'message' => 'Không tìm thấy sản phẩm'
    ]);
    $stmtCheck->close();
    $conn->close();
    exit;
}
$stmtCheck->close();

// Bắt đầu cập nhật
$conn->begin_transaction();

try {
    // Cập nhật bảng Product
    $stmt = $conn->prepare("
        UPDATE Product SET 
            Name_sp = ?, Price = ?, Gia_cu = ?, So_luong = ?, 
            Xuat_su = ?, Thong_so_ky_thuat_sp = ?, Mo_ta_sp = ?
        WHERE Id_sp = ?
    ");
    $stmt->bind_param("sddissss", $name_sp, $price, $price_old, $so_luong, $xuat_su, $thong_so, $mo_ta, $id_sp);
    $stmt->execute();

    // Cập nhật bảng Revenue
    $stmt2 = $conn->prepare("UPDATE Revenue SET So_luong_con = ?, Price_sp = ? WHERE Id_sp = ?");
    $stmt2->bind_param("ids", $so_luong, $price, $id_sp);
    $stmt2->execute();

    // Commit nếu mọi thứ thành công
    $conn->commit();

    // echo json_encode([
    //     'success' => true,
    //     'message' => 'Cập nhật sản phẩm thành công'
    // ]);
} catch (Exception $e) {
    $conn->rollback();
    http_response_code(500);
    echo json_encode([
        'success' => false,
        'message' => 'Lỗi cập nhật dữ liệu: ' . $e->getMessage()
    ]);
} finally {
    $stmt?->close();
    $stmt2?->close();
    $conn->close();
}
?>
