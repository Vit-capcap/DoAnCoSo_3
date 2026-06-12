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
    $id_acc = isset($_GET['Id_acc']) ? trim($_GET['Id_acc']) : '';
    $id_shopping = isset($_GET['Id_shopping']) ? trim($_GET['Id_shopping']) : '';

    if ($id_acc !== '' && $id_shopping !== '') {
        // Trường hợp có cả Id_acc và Id_shopping → trả về thông tin chi tiết shopping
        $stmt = $conn->prepare("SELECT * FROM Shopping WHERE Id_acc = ? AND Id_shopping = ?");
        $stmt->bind_param('ss', $id_acc, $id_shopping);
        $stmt->execute();
        $result = $stmt->get_result();

        if ($result && $result->num_rows > 0) {
            $shopping = $result->fetch_assoc();
            echo json_encode([
                'success' => true,
                'shopping' => $shopping
            ], JSON_UNESCAPED_UNICODE);
        } else {
            http_response_code(404);
            echo json_encode([
                'success' => false,
                'message' => "Không tìm thấy sản phẩm với Id_acc: $id_acc và Id_shopping: $id_shopping"
            ]);
        }
        $stmt->close();

    } else if ($id_acc !== '') {
        // Trường hợp chỉ có Id_acc → trả về danh sách Id_shopping của người dùng
        $stmt = $conn->prepare("SELECT Id_shopping FROM Shopping WHERE Id_acc = ?");
        $stmt->bind_param('s', $id_acc);
        $stmt->execute();
        $result = $stmt->get_result();

        $list_id_shopping = [];
        while ($row = $result->fetch_assoc()) {
            $list_id_shopping[] = $row['Id_shopping'];
        }

        echo json_encode([
            'success' => true,
            'list_id_shopping' => $list_id_shopping
        ], JSON_UNESCAPED_UNICODE);

        $stmt->close();

    }else if($id_shopping !== ''){
        // Trường hợp có Id_shopping → trả về thông tin chi tiết shopping
        $stmt = $conn->prepare("SELECT * FROM Shopping WHERE Id_shopping = ?");
        $stmt->bind_param('s', $id_shopping);
        $stmt->execute();
        $result = $stmt->get_result();

        if ($result && $result->num_rows > 0) {
            $shopping = $result->fetch_assoc();
            echo json_encode([
                'success' => true,
                'shopping' => $shopping
            ], JSON_UNESCAPED_UNICODE);
        } else {
            http_response_code(404);
            echo json_encode([
                'success' => false,
                'message' => "Không tìm thấy sản phẩm với Id_shopping: $id_shopping"
            ]);
        }
    $stmt->close();

    } else {
        // Không có tham số → trả về tất cả Id_acc và Id_shopping
        $result = $conn->query("SELECT Id_shopping FROM Shopping");

        $list_id_shopping = [];
        while ($row = $result->fetch_assoc()) {
            $list_id_shopping[] = $row['Id_shopping'];;
        }

        echo json_encode([
            'success' => true,
            'list_id_shopping' => $list_id_shopping
        ], JSON_UNESCAPED_UNICODE);
    }

    $conn->close();
    exit;
}

// Nếu không phải GET
http_response_code(400);
echo json_encode([
    'success' => false,
    'message' => 'Phương thức không được hỗ trợ. Chỉ hỗ trợ GET.'
]);
exit;
?>
