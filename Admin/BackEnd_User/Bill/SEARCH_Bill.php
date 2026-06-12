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
    $id_acc  = isset($_GET['Id_acc'])  ? trim($_GET['Id_acc'])  : '';
    $id_bill = isset($_GET['Id_bill']) ? trim($_GET['Id_bill']) : '';
    $search = isset($_GET['Search']) ? trim($_GET['Search']) : '';

    // Danh sách để lưu các Id_bill
    $list_id_bill = [];

    // Câu truy vấn và tham số
    $query = "SELECT Id_bill FROM Bill WHERE 1=1";
    $params = [];
    $types = "";

    // Thêm điều kiện theo tham số có mặt
    if (!empty($id_acc)) {
        $query .= " AND Id_acc = ?";
        $types .= "s";
        $params[] = $id_acc;
    }

    if (!empty($id_bill)) {
        $query .= " AND Id_bill = ?";
        $types .= "s";
        $params[] = $id_bill;
    }

    if (!empty($search)) {
        $query .= " AND (Name_sp LIKE ? OR Id_sp LIKE ?)";
        $types .= "ss";
        $params[] = "%$search%";
        $params[] = "%$search%";
    }

    // Chuẩn bị và bind tham số nếu có
    $stmt = $conn->prepare($query);
    if (!empty($params)) {
        $stmt->bind_param($types, ...$params);
    }

    $stmt->execute();
    $result = $stmt->get_result();

    while ($row = $result->fetch_assoc()) {
        $list_id_bill[] = $row['Id_bill'];
    }

    echo json_encode([
        'success' => true,
        'list_id_bill' => $list_id_bill
    ], JSON_UNESCAPED_UNICODE);

    $stmt->close();
    $conn->close();
    exit;
}

// Phương thức không hợp lệ
http_response_code(400);
echo json_encode([
    'success' => false,
    'message' => 'Phương thức không được hỗ trợ. Chỉ hỗ trợ GET.'
]);
exit;
?>
