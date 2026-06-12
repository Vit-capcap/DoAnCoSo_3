<?php
// Cấu hình kết nối
$host = "localhost";
$username = "root";
$password = "12345678";
$dbname = "Databse_DoAn3_QuanLyCuaHangSanPhamCongNghe";

// Kết nối cơ sở dữ liệu
$conn = new mysqli($host, $username, $password, $dbname);
if ($conn->connect_error) {
    die(json_encode(["success" => false, "message" => "Kết nối thất bại: " . $conn->connect_error]));
}

// Chỉ xử lý POST với đủ tham số
if ($_SERVER["REQUEST_METHOD"] === "POST" && isset($_POST['email'], $_POST['password'], $_POST['id_acc'])) {
    $email = trim($_POST['email']);
    $id_acc = trim($_POST['id_acc']);
    $raw_password = $_POST['password'];

    // Kiểm tra email đã tồn tại chưa
    $check_stmt = $conn->prepare("SELECT Email FROM ACC WHERE Email = ?");
    $check_stmt->bind_param("s", $email);
    $check_stmt->execute();
    $check_stmt->store_result();

    if ($check_stmt->num_rows > 0) {
        echo json_encode(["success" => false, "message" => "Email đã được sử dụng"]);
        $check_stmt->close();
        $conn->close();
        exit;
    }
    $check_stmt->close();

    // Mã hóa mật khẩu
    $hashedPassword = password_hash($raw_password, PASSWORD_BCRYPT);

    // Thêm tài khoản mới
    $insert_stmt = $conn->prepare("INSERT INTO ACC (Id_acc, Email, Password) VALUES (?, ?, ?)");
    $insert_stmt->bind_param("sss",$id_acc, $email, $hashedPassword);

    if ($insert_stmt->execute()) {
        echo json_encode(["success" => true, "message" => "Đăng ký thành công"]);
    } else {
        echo json_encode(["success" => false, "message" => "Lỗi khi đăng ký: " . $insert_stmt->error]);
    }

    $insert_stmt->close();
    $conn->close();
} else {
    echo json_encode(["success" => false, "message" => "Thiếu tham số: email, password hoặc id_acc"]);
}
?>
