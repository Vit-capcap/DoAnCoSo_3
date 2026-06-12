function loadProducts(keyword = '') {
    const grid = document.getElementById('productGrid');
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
              <div id="img_sp">
                <img src="../../../IMG_Product/${product.Img_sp_1}" alt="Ảnh sản phẩm">
              </div>
              <div class="product-name" id="name_sp">${product.Name_sp}</div>
              <div id="price_and_old">
                <div id="price">${product.Price} VND</div>
                <div id="old_price">${product.Gia_cu} VND</div>
              </div>
              <div id="soluong_and_danhgia">
                <div id="soluongban">Đã bán: ${product.So_luong_ban}</div>
                <div id="danhgia">Đánh giá:</div>
              </div>
            </div>
          `;
          grid.appendChild(div);// <img src="../../../IMG_Product/${product.Img_sp_1}" alt="Ảnh sản phẩm">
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

  document.addEventListener('DOMContentLoaded', function () {
    const searchInput = document.getElementById('searchInput');
    const productGrid = document.getElementById('productGrid');

    // Lắng nghe sự kiện nhập trong ô tìm kiếm
    searchInput.addEventListener('input', function () {
      const keyword = searchInput.value.toLowerCase().trim();
      const products = productGrid.querySelectorAll('.product');

      products.forEach(product => {
        const name = product.querySelector('.product-name').textContent.toLowerCase();
        if (name.includes(keyword)) {
          product.style.display = '';
        } else {
          product.style.display = 'none';
        }
      });
    });
  });