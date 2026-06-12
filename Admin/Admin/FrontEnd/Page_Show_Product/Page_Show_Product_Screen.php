<!DOCTYPE html>
<html lang="vi">
  <head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Thêm Sản Phẩm</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.2.0/css/all.min.css">
    <link rel="stylesheet" href="Page_Show_Product.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="Add_Product.js"></script>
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
        <div id="topic">DANG SÁCH SẢN PHẨM</div>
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

        <div class="List_Product">
          <div class="Search">
            <input type="text"  id="searchInput" placeholder="Tìm kiếm sả phẩm ...">
          </div>

          <div class="Show_Product">
            <div class="topic_product">
                <div id="img">Hình ảnh</div>
                <div id="boder"></div>
                <div id="id">ID</div>
                <div id="boder"></div>
                <div id="name">Tên sản phẩm</div>
                <div id="boder"></div>
                <div id="type">Thể loại</div>
                <div id="boder"></div>
                <div id="price">Giá trị</div>
                <div id="fun"></div>
                <!-- <div id="img"></div> -->
            </div>
            <div class="list_product" id="list_product">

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


<script>
  // Hàm load sản phẩm từ API (có thể truyền keyword tìm kiếm)
  function loadProducts(keyword = '') {
    const grid = document.getElementById('list_product');
    grid.innerHTML = ''; // Xóa nội dung cũ

    // Gửi yêu cầu đến API kèm từ khóa nếu có
    const url = `../../BackEnd/GET_Products.php${keyword ? '?search=' + encodeURIComponent(keyword) : ''}`;

    fetch(url)
      .then(response => response.json())
      .then(data => {
        if (data.length === 0) {
          grid.innerHTML = `<p class="text-white">Không tìm thấy sản phẩm nào.</p>`;
          return;
        }

        data.forEach(product => {
          const div = document.createElement('div');

          div.innerHTML = `
            <div class="product">
                <div id="img">
                  <img src="../../../IMG_Product/${product.Img_sp_1}" alt="Ảnh sản phẩm">
                </div>
                <div id="boder"></div>
                <div id="id">${product.Id_sp}</div>
                <div id="boder"></div>
                <div id="name">${product.Name_sp}</div>
                <div id="boder"></div>
                <div id="type">${product.Name_type}</div>
                <div id="boder"></div>
                <div id="price">${product.Price}</div>
                <div id="fun">
                  <div class="update-button" onclick="redirectToUpdate('${product.Id_sp}')"><i class="fa-solid fa-pen"></i></div>
                  <div id="delete" onclick="deleteProduct('${product.Id_sp}')"><i class="fa-solid fa-xmark"></i></div>
                </div>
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
  document.addEventListener('DOMContentLoaded', function () {
    const searchInput = document.getElementById('searchInput');

    // Load sản phẩm ban đầu (không có từ khóa)
    loadProducts();

    // Lắng nghe khi người dùng nhập tìm kiếm
    searchInput.addEventListener('input', function () {
      const keyword = searchInput.value.trim();
      loadProducts(keyword);
    });
  });
</script>

<script>
function deleteProduct(id) {
  Swal.fire({
    title: `Bạn có chắc muốn xóa sản phẩm ${id}?`,
    text: "Thao tác này không thể hoàn tác!",
    icon: 'warning',
    showCancelButton: true,
    confirmButtonColor: '#d33',
    cancelButtonColor: '#3085d6',
    confirmButtonText: 'Xóa',
    cancelButtonText: 'Hủy'
  }).then((result) => {
    if (result.isConfirmed) {
      fetch('../../BackEnd/Delete_Product.php', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/x-www-form-urlencoded'
        },
        body: `id=${encodeURIComponent(id)}`
      })
      .then(res => res.text())
      .then(response => {
        if (response.trim() === 'success') {
          Swal.fire(
            'Đã xóa!',
            `Sản phẩm ${id} đã được xóa.`,
            'success'
          );
          loadProducts(); // Tải lại danh sách sản phẩm
        } else {
          Swal.fire(
            'Lỗi!',
            `Không thể xóa sản phẩm. Chi tiết: ${response}`,
            'error'
          );
        }
      })
      .catch(err => {
        console.error('Lỗi:', err);
        Swal.fire('Lỗi!', 'Không thể kết nối tới máy chủ.', 'error');
      });
    }
  });
}
</script>

<!-- <script>
  document.addEventListener('DOMContentLoaded', () => {
    document.querySelectorAll('.update-button').forEach(button => {
      button.addEventListener('click', () => {
        const id = button.getAttribute('data-id');
        // Điều hướng sang trang cập nhật, truyền ID qua URL
        window.location.href = `../Page_Update_Product/Page_Update_Product_Screen.php?id_sp=${encodeURIComponent(id)}`;
      });
    });
  });
</script> -->

<script>
  function redirectToUpdate(id) {
    // Chuyển sang trang update.html và truyền id qua URL
    window.location.href = `../Page_Update_Product/Page_Update_Product_Screen.php?id_sp=${id}`;
  }
</script>


