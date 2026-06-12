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
    // Lấy dữ liệu từ POST 
    $day_mua        = trim($_POST['Day_mua']);
    $day_nhan       = trim($_POST['Day_nhan']);
    $id_sp          = trim($_POST['Id_sp']);
    $name_sp        = trim($_POST['Name_sp']);
    $img_sp         = trim($_POST['Img_sp_1']);
    $type_sp        = trim($_POST['Type_sp']);
    $so_luong       = intval(trim($_POST['So_luong']));
    $price          = floatval(trim($_POST['Price']));
    $id_acc         = trim($_POST['Id_acc']);
    $email          = trim($_POST['Email']);
    $phone          = trim($_POST['Phone']);
    $address        = trim($_POST['Address']);
    $payment_method = trim($_POST['Payment_method']);
    $price_sp       = floatval(trim($_POST['Price_sp']));
    $price_ship     = floatval(trim($_POST['Price_ship']));
    $price_total    = floatval(trim($_POST['Price_total']));

    // Tạo mã hóa đơn tự động
    $result = $conn->query("SELECT Id_bill FROM Bill ORDER BY Id_bill DESC LIMIT 1");
    $id_bill = "B01"; // Mặc định nếu bảng rỗng

    if ($result && $row = $result->fetch_assoc()) {
        $lastIdRaw = intval(substr($row['Id_bill'], 1)); // Bỏ ký tự "B"
        $nextIdNum = $lastIdRaw + 1;
        $id_bill = 'B' . str_pad($nextIdNum, 2, '0', STR_PAD_LEFT);
    }

    // Bắt đầu transaction để đảm bảo tính toàn vẹn dữ liệu
    $conn->begin_transaction();

    try {
        // Thêm hóa đơn vào bảng Bill
        $stmt = $conn->prepare("
            INSERT INTO Bill (
                Id_bill, Day_mua, Day_nhan, 
                Id_sp, Name_sp, Img_sp_1, Type_sp, So_luong, Price, 
                Id_acc, Email, Phone, Address, 
                Payment_method, Price_sp, Price_ship, Price_total
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        ");

        if (!$stmt) {
            throw new Exception('Lỗi chuẩn bị câu lệnh INSERT Bill: ' . $conn->error);
        }

        $stmt->bind_param("sssssssidsssssddd",
            $id_bill,
            $day_mua,
            $day_nhan,
            $id_sp,
            $name_sp,
            $img_sp,
            $type_sp,
            $so_luong,
            $price,
            $id_acc,
            $email,
            $phone,
            $address,
            $payment_method,
            $price_sp,
            $price_ship,
            $price_total
        );

        if (!$stmt->execute()) {
            throw new Exception('Lỗi khi thêm hóa đơn: ' . $stmt->error);
        }

        $stmt->close();

        // Cập nhật bảng Revenue
        $stmt1 = $conn->prepare("
            UPDATE Revenue
            SET So_luong_ban = So_luong_ban + ?,
                So_luong_con = So_luong_con - ?, 
                Price_ship = Price_ship + ?
            WHERE Id_sp = ?
        ");

        if (!$stmt1) {
            throw new Exception('Lỗi chuẩn bị câu lệnh UPDATE Revenue: ' . $conn->error);
        }

        $stmt1->bind_param("iids", $so_luong, $so_luong, $price_ship, $id_sp);

        if (!$stmt1->execute()) {
            throw new Exception('Lỗi khi cập nhật Revenue: ' . $stmt1->error);
        }

        $stmt1->close();

        // Cập nhật bảng Product
        $stmt2 = $conn->prepare("
            UPDATE Product
            SET So_luong = So_luong - ?
            WHERE Id_sp = ?
        ");

        if (!$stmt2) {
            throw new Exception('Lỗi chuẩn bị câu lệnh UPDATE Product: ' . $conn->error);
        }

        $stmt2->bind_param("is", $so_luong, $id_sp);

        if (!$stmt2->execute()) {
            throw new Exception('Lỗi khi cập nhật Product: ' . $stmt2->error);
        }

        $stmt2->close();

        //


        // $stmt3 = $conn->prepare("DELETE Shopping WHERE Id_bill = ?");

        // if (!$stmt3) {
        //     throw new Exception('Lỗi chuẩn bị câu lệnh UPDATE Product: ' . $conn->error);
        // }

        // $stmt3->bind_param("s", $id_bill);

        // if (!$stmt3->execute()) {
        //     throw new Exception('Lỗi khi cập nhật Product: ' . $stmt3->error);
        // }

        // $stmt3->close();

        // Commit transaction
        $conn->commit();

        echo json_encode(['success' => true, 'message' => 'Thêm hóa đơn và cập nhật thành công', 'id_bill' => $id_bill]);
    } catch (Exception $e) {
        $conn->rollback();
        http_response_code(500);
        echo json_encode(['success' => false, 'message' => $e->getMessage()]);
    }

    $conn->close();
    exit;
}

http_response_code(405);
echo json_encode(['success' => false, 'message' => 'Chỉ hỗ trợ phương thức POST']);
exit;
?>
