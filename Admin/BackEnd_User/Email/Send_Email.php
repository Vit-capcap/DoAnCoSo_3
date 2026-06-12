<?php
require "vendor/phpmailer/phpmailer/src/PHPMailer.php";
require "vendor/phpmailer/phpmailer/src/SMTP.php";
require "vendor/phpmailer/phpmailer/src/Exception.php";

use PHPMailer\PHPMailer\PHPMailer;
use PHPMailer\PHPMailer\Exception;

header('Content-Type: application/json');

// Hàm kiểm tra định dạng email
function isValidEmail($email) {
    return filter_var($email, FILTER_VALIDATE_EMAIL) !== false;
}

if ($_SERVER["REQUEST_METHOD"] === "POST" && isset($_POST['email'], $_POST['id_email'])) {
    $email = trim($_POST['email']);
    $otp = trim($_POST['id_email']);

    // Kiểm tra định dạng email
    if (!isValidEmail($email)) {
        echo json_encode([
            "success" => false,
            "message" => "Địa chỉ email không hợp lệ"
        ]);
        exit;
    }

    // Tạo mã OTP ngẫu nhiên (6 chữ số)
   // $otp = trim($_POST['id_email']);

    $mail = new PHPMailer(true);

    try {
        // Cấu hình SMTP Gmail
        $mail->isSMTP();
        $mail->CharSet = "UTF-8";
        $mail->Host = 'smtp.gmail.com';
        $mail->SMTPAuth = true;
        $mail->Username = 'nqhoang102@gmail.com'; // Thay bằng email của bạn
        $mail->Password = 'dgen hvsw ejck xlgc'; // Thay bằng App Password từ Gmail
        $mail->SMTPSecure = PHPMailer::ENCRYPTION_STARTTLS; // Sử dụng hằng số của PHPMailer
        $mail->Port = 587;

        // Người gửi và người nhận
        $mail->setFrom('nqhoang102@gmail.com', 'HCStore - Ứng dụng xác thực');
        $mail->addAddress($email, 'Người dùng');

        // Nội dung email
        $mail->isHTML(true);
        $mail->Subject = "Mã xác thực đăng ký tài khoản";
        $mail->Body = "
            <h3>Xin chào,</h3>
            <p>Mã xác thực của bạn là: <b>$otp</b></p>
            <p>Vui lòng nhập mã này vào ứng dụng để xác minh địa chỉ email.</p>
            <p>Mã có hiệu lực trong 5 phút.</p>
            <br>
            <p>Trân trọng,<br>Đội ngũ hỗ trợ</p>
        ";
        $mail->AltBody = "Mã xác thực của bạn là: $otp\nVui lòng nhập mã này vào ứng dụng để xác minh địa chỉ email.\nMã có hiệu lực trong 5 phút.";

        // Gửi mail
        $mail->send();

        // Phản hồi thành công
        echo json_encode([
            "success" => true,
            "message" => "Mã xác thực đã được gửi đến $email",
            "otp" => $otp // Trả về OTP để lưu trữ hoặc xử lý phía server nếu cần
        ]);

    } catch (Exception $e) {
        // Ghi log lỗi (tùy chọn, uncomment nếu cần)
        // error_log("Lỗi gửi mail: " . $mail->ErrorInfo, 3, "error.log");

        echo json_encode([
            "success" => false,
            "message" => "Lỗi gửi mail: " . $mail->ErrorInfo
        ]);
    }
} else {
    echo json_encode([
        "success" => false,
        "message" => "Yêu cầu không hợp lệ hoặc thiếu email"
    ]);
}
?>