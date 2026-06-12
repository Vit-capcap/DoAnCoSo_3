<?php
// Gọi các lớp từ PHPMailer
use PHPMailer\PHPMailer\PHPMailer;
use PHPMailer\PHPMailer\Exception;

// Nhúng các file cần thiết từ thư viện PHPMailer
require 'PHPMailer-master\src\Exception.php';
require 'PHPMailer-master\src\PHPMailer.php';
require 'PHPMailer-master\src\SMTP.php';

// Kiểm tra yêu cầu POST
if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    // Nhận email từ Android app
    $email = $_POST['email'];

    // Tạo mã xác thực ngẫu nhiên 6 chữ số
    $code = rand(100000, 999999);

    $mail = new PHPMailer(true);
    
    // Kiểm tra domain có tồn tại mail server không
    $domain = substr(strrchr($email, "@"), 1);
    if (!checkdnsrr($domain, "MX")) {
        echo json_encode([
            "success" => false,
            "message" => "Domain email không tồn tại"
        ]);
        exit;
    }

    try {
        // Cấu hình server SMTP
        $mail->isSMTP();
        $mail->CharSet = "UTF-8";
        $mail->Host = 'smtp.gmail.com';
        $mail->SMTPAuth = true;

        // Dùng tài khoản Gmail + App Password
        $mail->Username = 'nqhoang102@gmail.com';
        $mail->Password = 'dgen hvsw ejck xlgc'; // <-- App Password tạo trong Gmail (2 bước)

        $mail->SMTPSecure = 'tls'; // 'tls' cho port 587, 'ssl' nếu dùng port 465
        $mail->Port = 587;

        // Người gửi và người nhận
        $mail->setFrom('nqhoang102@gmail.com', 'Ứng dụng xác thực');
        $mail->addAddress($email); // người nhận từ Android gửi lên

        // Nội dung email
        $mail->isHTML(true);
        $mail->Subject = 'Mã xác thực đăng ký tài khoản';
        $mail->Body    = "Xin chào,<br><br>Mã xác thực của bạn là: <b>$code</b><br><br>Vui lòng nhập mã này vào ứng dụng để hoàn tất đăng ký.";

        // Gửi email
        $mail->send();

        // Phản hồi về Android app
        echo json_encode([
            "success" => true,
            "message" => "Đã gửi mã xác thực thành công",
            "code" => $code
        ]);

    } catch (Exception $e) {
        echo json_encode([
            "success" => false,
            "message" => "Không thể gửi mã: {$mail->ErrorInfo}"
        ]);
    }
}
?>
