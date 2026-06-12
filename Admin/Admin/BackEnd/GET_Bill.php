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
    echo json_encode([
        'success' => false,
        'message' => 'Kết nối thất bại: ' . $conn->connect_error
    ]);
    exit;
}

if ($_SERVER['REQUEST_METHOD'] === 'GET') {
    // Nhận các tham số GET
    $day    = isset($_GET['Day'])   ? trim($_GET['Day'])   : '';
    $month  = isset($_GET['Month']) ? trim($_GET['Month']) : '';
    $year   = isset($_GET['Year'])  ? trim($_GET['Year'])  : '';
    $id_sp  = isset($_GET['Id_sp']) ? trim($_GET['Id_sp']) : '';


      
    // Tạo truy vấn SQL với điều kiện động
    $sql = "SELECT * FROM Bill WHERE 1=1";
    $params = [];
    $types  = "";

    if (!empty($day)) {
        $sql .= " AND DAY(Day_mua) = ?";
        $params[] = intval($day);
        $types .= "i";
    }

    if (!empty($month)) {
        $sql .= " AND MONTH(Day_mua) = ?";
        $params[] = intval($month);
        $types .= "i";
    }

    if (!empty($year)) {
        $sql .= " AND YEAR(Day_mua) = ?";
        $params[] = intval($year);
        $types .= "i";
    }

    if (!empty($id_sp)) {
        $sql .= " AND Id_sp = ?";
        $params[] = $id_sp;
        $types .= "s";
    }

    // Chuẩn bị và thực thi truy vấn
    $stmt = $conn->prepare($sql);
    if (!$stmt) {
        echo json_encode([
            'success' => false,
            'message' => 'Lỗi truy vấn: ' . $conn->error
        ]);
        exit;
    }

    if (!empty($params)) {
        $stmt->bind_param($types, ...$params);
    }

    $stmt->execute();
    $result = $stmt->get_result();

    $bills = [];
    $total_price = 0;

    while ($row = $result->fetch_assoc()) {
        $bills[] = $row;

        // Nếu muốn tính tổng Total_price (nếu cột có trong bảng)
        if (isset($row['Total_price'])) {
            $total_price += floatval($row['Total_price']);
        }
    }

    echo json_encode($bills);

    $stmt->close();
    $conn->close();
    exit;
}

// Trả lỗi nếu không phải GET
http_response_code(400);
echo json_encode([
    'success' => false,
    'message' => 'Phương thức không hợp lệ hoặc thiếu tham số'
]);
exit;
?>
