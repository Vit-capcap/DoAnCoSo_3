<?php
ob_clean();
header('Content-Type: application/json; charset=utf-8');

// ==== KIỂM TRA PHƯƠNG THỨC ====
if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    http_response_code(405);
    echo json_encode(['success' => false, 'message' => 'Chỉ hỗ trợ phương thức POST']);
    exit;
}

// ==== KẾT NỐI DATABASE ====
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


function uploadImage($fileKey, $id_sp, $index) {
    // Kiểm tra nếu có file hợp lệ được upload
    if (isset($_FILES[$fileKey]) && $_FILES[$fileKey]['error'] === UPLOAD_ERR_OK) {
       
        $allowedExts = ['jpg', 'jpeg', 'png', 'gif'];

        $fileTmpPath = $_FILES[$fileKey]['tmp_name'];
        $originalFileName = $_FILES[$fileKey]['name'];
        $fileExt = strtolower(pathinfo($originalFileName, PATHINFO_EXTENSION));

        // Đặt tên mới cho file
        $newFileName = $id_sp . '_' . $index . '.' . $fileExt;
        $targetFolder = '../../IMG_Product/';
        $destination = $targetFolder . $newFileName;

        // Tạo thư mục nếu chưa tồn tại
        if (!is_dir($targetFolder)) {
            mkdir($targetFolder, 0755, true);
        }

        // Di chuyển file tải lên vào thư mục đích
        if (move_uploaded_file($fileTmpPath, $destination)) {
            // Trả về đường dẫn tuyệt đối hoặc URL
            return $newFileName;
        } else {
            return "";
        }
    } else {
        return '';
    }
}


// ==== NHẬN DỮ LIỆU FORM ====
$name_sp     = $_POST['name_sp'] ?? '';
$id_type     = $_POST['category'] ?? '';
$xuat_su     = $_POST['origin'] ?? '';
$price       = floatval($_POST['price'] ?? 0.0);
$price_old   = floatval($_POST['old_price'] ?? 0.0);
$so_luong    = intval($_POST['quantity'] ?? 0);
$thongsokythuat = $_POST['specs'] ?? '';
$mota        = $_POST['description'] ?? '';
$danh_gia    = 0.0;

// ==== TẠO ID SẢN PHẨM MỚI ====
$result = $conn->query("SELECT Id_sp FROM Product ORDER BY Id_sp DESC LIMIT 1");
$lastId = "SP001";
if ($result && $row = $result->fetch_assoc()) {
    $lastIdRaw = intval(substr($row['Id_sp'], 2));
    $nextIdNum = $lastIdRaw + 1;
    $lastId = 'SP' . str_pad($nextIdNum, 3, '0', STR_PAD_LEFT);
}

// ==== XỬ LÝ ẢNH UPLOAD ====
$img1 = uploadImage('img1', $lastId, 1);
$img2 = uploadImage('img2', $lastId, 2);
$img3 = uploadImage('img3', $lastId, 3);
$img4 = uploadImage('img4', $lastId, 4);
$img5 = uploadImage('img5', $lastId, 5);
$img6 = uploadImage('img6', $lastId, 6);

// ==== SỬ DỤNG TRANSACTION ====
$conn->begin_transaction();

try {
    // ==== INSERT Product ====
    $stmt = $conn->prepare("
        INSERT INTO Product (Id_sp, Name_sp, Id_type, Price, Gia_cu, So_luong, Img_sp_1, Img_sp_2, Img_sp_3, Img_sp_4, Img_sp_5, Img_sp_6, Xuat_su, Thong_so_ky_thuat_sp, Mo_ta_sp, Danh_gia)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
    ");
    $stmt->bind_param(
        "sssddissssssssss",
        $lastId, $name_sp, $id_type, $price, $price_old, $so_luong,
        $img1, $img2, $img3, $img4, $img5, $img6,
        $xuat_su, $thongsokythuat, $mota, $danh_gia
    );
    $stmt->execute();

    // ==== INSERT Revenue ====
    $so_luong_ban = 0;
    $so_luong_con = $so_luong;
    $price_ship = 0.0;
    $price_sp = $price;

    $stmt1 = $conn->prepare("
        INSERT INTO Revenue (Id_sp, So_luong_ban, So_luong_con, Price_ship, Price_sp)
        VALUES (?, ?, ?, ?, ?)
    ");
    $stmt1->bind_param("siidd", $lastId, $so_luong_ban, $so_luong_con, $price_ship, $price_sp);
    $stmt1->execute();

    $conn->commit();
    
    // echo json_encode(['success' => true, 'message' => 'Thêm sản phẩm thành công', 'id_sp' => $lastId]);

} catch (Exception $e) {
    $conn->rollback();
    http_response_code(500);
    echo json_encode([
        'success' => false,
        'message' => 'Lỗi thêm dữ liệu: ' . $e->getMessage()
    ]);
}

$stmt1->close();
$stmt->close();
$conn->close();
exit;
?>
