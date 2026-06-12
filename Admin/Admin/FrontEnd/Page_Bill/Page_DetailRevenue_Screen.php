<!DOCTYPE html>
<html lang="vi">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Doanh thu chi tiết</title>
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.2.0/css/all.min.css">
  <link rel="stylesheet" href="Page_DetailRevenue.css">
  <script src="Bill.js"></script>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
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
      <div id="topic">DOANH THU CHI TIẾT</div>
      <div class="button_logout">
        <button type="button">
          <i class="fa-solid fa-right-from-bracket" style="margin-right: 5px;"></i> Đăng xuất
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
          <input type="text" id="id_sp_input" placeholder="Nhập ID sản phẩm" class="form-control">
          <input type="date" id="day_input" class="form-control" placeholder="Ngày mua">
          <input type="month" id="month_input" class="form-control" placeholder="Tháng mua">
          <input type="number" id="year_input" class="form-control" placeholder="Năm mua" min="2000" max="2100">
          <button id="searchBtn" type="button" class="btn btn-primary">Tìm kiếm</button>
          <button id="clearBtn" type="button" class="btn btn-danger">Xóa</button>
        </div>

        <div class="Show_Bill">
          <div class="topic_bill_product">
            <div id="id_sp">ID SP</div>
            <div id="boder"></div>
            <div id="name_sp">Tên Sản Phẩm</div>
            <div id="boder"></div>
            <div id="day_ban">Ngày bán</div>
            <div id="boder"></div>
            <div id="soluong">Số lượng</div>
            <div id="boder"></div>
            <div id="doanhthu">Doanh thu</div>
          </div>
          
          <div class="list_bill_product" id="list_revenue_product"></div>
        
        </div>
        <div class="soluong_doanhthu">
          <div id="total_soluong">
            <a>Tổng số lượng: </a>
            <a id="soluong_total"></a>
          </div>
          <div id="total_doanhthu">
            <a>Tổng doanh thu: </a>
            <a id="doanhthu_total"></a>
          </div>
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

