<!DOCTYPE html>
<html lang="vi">
  <head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Thêm Sản Phẩm</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.2.0/css/all.min.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
    <script src="Add_Product.js"></script>
    <link rel="stylesheet" href="Page_Add_Product.css">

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
        <div class="topic">THÊM SẢN PHẨM MỚI</div>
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
          <form id="productForm" method="POST" enctype="multipart/form-data">
         
            <div class="infor">
              <div class="image-grid">

                <div class="image-box" onclick="document.getElementById('img1').click()">
                  <input type="file" id="img1" name="img1" accept="image/*" onchange="previewImage(event, 0)" hidden>
                  <img id="preview0" src="#" alt="Xem trước ảnh" style="display:none;">
                  <span>+</span>
                </div>

                <div class="image-box" onclick="document.getElementById('img2').click()">
                  <input type="file" id="img2" name="img2" accept="image/*" onchange="previewImage(event, 1)" hidden>
                  <img id="preview1" src="#" alt="Xem trước ảnh" style="display:none;">
                  <span>+</span>
                </div>

                <div class="image-box" onclick="document.getElementById('img3').click()">
                  <input type="file" id="img3" name="img3" accept="image/*" onchange="previewImage(event, 2)" hidden>
                  <img id="preview2" src="#" alt="Xem trước ảnh" style="display:none;">
                  <span>+</span>
                </div>

                <div class="image-box" onclick="document.getElementById('img4').click()">
                  <input type="file" id="img4" name="img4" accept="image/*" onchange="previewImage(event, 3)" hidden>
                  <img id="preview3" src="#" alt="Xem trước ảnh" style="display:none;">
                  <span>+</span>
                </div>

                <div class="image-box" onclick="document.getElementById('img5').click()">
                  <input type="file" id="img5" name="img5" accept="image/*" onchange="previewImage(event, 4)" hidden>
                  <img id="preview4" src="#" alt="Xem trước ảnh" style="display:none;">
                  <span>+</span>
                </div>

                <div class="image-box" onclick="document.getElementById('img6').click()">
                  <input type="file" id="img6" name="img6" accept="image/*" onchange="previewImage(event, 5)" hidden>
                  <img id="preview5" src="#" alt="Xem trước ảnh" style="display:none;">
                  <span>+</span>
                </div>

              </div>

              <div class="info-box">
                <input type="text" id="name_sp" name="name_sp" placeholder="Tên sản phẩm" required>

                <select id="category" name="category" required>
                  <option value="">Chọn thể loại</option>
                </select>

                <input type="text" id="origin" name="origin" placeholder="Xuất xứ" required>
                <input type="number" id="price" name="price" placeholder="Giá bán (VNĐ)" required>
                <input type="number" id="old_price" name="old_price" placeholder="Giá cũ (VNĐ)" required>
                <input type="number" id="quantity" name="quantity" placeholder="Số lượng" required>
                <textarea id="specs" name="specs" rows="8" placeholder="Thông số kỹ thuật" required></textarea>
                <textarea id="description" name="description" rows="8" placeholder="Mô tả sản phẩm" required></textarea>

              </div>
            </div>

            <div class="button">
              <button id="submit" name="submit">Thêm sản phẩm</button>
            </div>

          </form>
        </div>
      </div>
    </div>
  </body>
</html>

<script>
  //Hiển thị menu
  const toggleBtn = document.getElementById('icon_menu');
  const menu = document.querySelector('.Menu');

  toggleBtn.addEventListener('click', () => {
    menu.classList.toggle('active');
  });
</script>


<script>
  //Hiển thị hình ảnh và ẩn dấu +
  function previewImage(event, index) {
    const file = event.target.files[0];
    const preview = document.getElementById("preview" + index);
    const plusIcon = document.getElementsByClassName("image-box")[index].querySelector("span");

    if (file) {
      const reader = new FileReader();
      reader.onload = function (e) {
        preview.src = e.target.result;
        preview.style.display = "block";
        plusIcon.style.display = "none"; // ✅ Ẩn dấu "+"
      };
      reader.readAsDataURL(file);
    }
  }
</script>
