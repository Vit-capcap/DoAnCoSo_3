<!DOCTYPE html>
<html lang="vi">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Thêm Sản Phẩm</title>
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.2.0/css/all.min.css">
  <link rel="stylesheet" href="Page_Revenue_Product.css">
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
  <!-- <script src="Add_Product.js"></script> -->
  <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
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
        <div id="topic">dOANH THU SẢN PHẨM</div>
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

      <div class="List_Revenue_Product">
        <div class="Search">
          <input type="text" id="searchInput" placeholder="Tìm kiếm sản phẩm ...">
        </div>

        <div class="Show_Revenue">
          <div class="topic_revenue_product">
            <div id="stt">STT</div>
            <div id="boder"></div>
            <div id="id_sp">ID SP</div>
            <div id="boder"></div>
            <div id="name_sp">Tên Sản Phẩm</div>
            <div id="boder"></div>
            <div id="inventory">SL Tồn Kho</div>
            <div id="boder"></div>
            <div id="sold">Đã Bán</div>
            <div id="boder"></div>
            <div id="revenue">Doanh Thu</div>
          </div>
          <div class="list_revenue_product" id="list_revenue_product"></div>
        </div>
        <div>
        </div>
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
  // Hàm load sản phẩm từ API (có thể truyền keyword tìm kiếm)
  function loadProducts(keyword = '') {
    const grid = document.getElementById('list_revenue_product');
    grid.innerHTML = ''; // Xóa nội dung cũ

    // Gửi yêu cầu đến API kèm từ khóa nếu có
    const url = `../../BackEnd/GET_Revenue.php${keyword ? '?search=' + encodeURIComponent(keyword) : ''}`;

    fetch(url)
      .then(response => response.json())
      .then(data => {
        if (data.length === 0) {
          grid.innerHTML = `<p class="text-white">Không tìm thấy sản phẩm nào.</p>`;
          return;
        }

        data.forEach(revenue => {
          const div = document.createElement('div');
          
          
          // totalRevenue += parseFloat(revenue.Price_total || 0);

          div.innerHTML = `
            <div class="product">
                <div id="stt">${revenue.Stt}</div>
                <div id="boder"></div>

                <div id="id_sp">${revenue.Id_sp}</div>
                <div id="boder"></div>

                <div id="name_sp">${revenue.Name_sp}</div>
                <div id="boder"></div>

                <div id="inventory">${revenue.So_luong_con}</div>
                <div id="boder"></div>

                <div id="sold">${revenue.So_luong_ban}</div>
                <div id="boder"></div>

                <div id="revenue">${revenue.Price_total}</div>
            </div>
          `;

          grid.appendChild(div);
        });
      })
      .catch(error => {
        console.error('Lỗi:', error);
        grid.innerHTML = `<p class="text-white">Lỗi khi tải sản phẩm.</p>`;
      });
  }

  // Khi DOM load xong
  document.addEventListener('DOMContentLoaded', function() {
    const searchInput = document.getElementById('searchInput');

    // Load sản phẩm ban đầu (không có từ khóa)
    loadProducts();

    // Lắng nghe khi người dùng nhập tìm kiếm
    searchInput.addEventListener('input', function() {
      const keyword = searchInput.value.trim();
      loadProducts(keyword);
    });
  });
</script>
