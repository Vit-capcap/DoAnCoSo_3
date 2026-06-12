<!DOCTYPE html>
<html lang="vi">

  <head>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Tài khoản</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.2.0/css/all.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
    <link rel="stylesheet" href="Page_Acc.css">
    <script src="Acc.js"></script>

  </head>
  
  <body style="background-color: #3636368d;">
    <div class="main">
      <div class="Header">
        <div class="icon">
          <i class="fa-solid fa-bars" id="icon_menu"></i>
        </div>
        <div class="img_name_admin">
          <div id="Img_admin">
            <img src="../../../IMG_Product/avata_admin.png" alt="">
          </div>
          <div id="Name_admin">Nguyễn Quốc Hoàng</div>
        </div>
        <div class="topic">TÀI KHOẢN ADMIN</div>
        <div class="button_logout">
          <button type="button" onclick="window.location.href='../Page_Login/Page_Login_Screen.php'">
            <i class="fa-solid fa-right-from-bracket" style="margin-right: 5px;"></i> 
            Đăng xuất
          </button>
        </div>
      </div>

      <div class="Centrer">
        <div class="Menu" id="sidePanel">
          <ul>
            <li><a href="../Page_Home/Page_Home_Screen.php">Trang chủ</a></li>
            <li><a href="../Page_Add_Product/Page_Add_Product_Screen.php">Thêm sản phẩm</a></li>
            <li><a href="../Page_Show_Product/Page_Show_Product_Screen.php">Cập nhật sản phẩm</a></li>
            <li><a href="../Page_Revenue_Product/Page_Revenue_Product_Screen.php">Doanh thu</a></li>
            <li><a href="../Page_Bill/Page_DetailRevenue_Screen.php">Doanh thu chi tiết</a></li>
            <li><a href="../Page_Acc/Page_Acc_Screen.php">Tài khoản</a></li>
          </ul>
        </div>

        <div class="Imfomation">
            <div id="img">
              <img src="../../../IMG_Product/avata_admin.png" >
            </div>

            <input type="text" id="name" name="name" readonly>
            <input type="text" id="id" name="id" readonly>
            <input type="text" id="email" name="email"readonly >
            <input type="text" id="sdt" name="sdt" readonly >
            <input type="text" id="sex" name="sex" readonly>
            <input type="text" id="day" name="day" readonly >            
            <input type="text" id="address" name="address" readonly>

        </div>
      </div>
    </div>
  </body>
</html>


