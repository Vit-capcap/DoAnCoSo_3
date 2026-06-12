document.addEventListener('DOMContentLoaded', function () {
  const idInput = document.getElementById('id_sp_input');
  const dayInput = document.getElementById('day_input');
  const monthInput = document.getElementById('month_input');
  const yearInput = document.getElementById('year_input');
  const searchBtn = document.getElementById('searchBtn');
  const clearBtn = document.getElementById('clearBtn');
  const grid = document.getElementById('list_revenue_product');

  function loadProducts(params = {}) {
    grid.innerHTML = '';

    // Reset tổng số lượng và doanh thu
    document.getElementById('soluong_total').textContent = '0';
    document.getElementById('doanhthu_total').textContent = '0 VND';

    const query = new URLSearchParams(params).toString();
    const url = `../../BackEnd/GET_Bill.php?${query}`;

    fetch(url)
      .then(res => res.json())
      .then(data => {
        if (data.length === 0) {
          grid.innerHTML = `<p class="text-white">Không tìm thấy sản phẩm nào.</p>`;
          return;
        }

        let totalRevenue = 0;
        let totalQuantity = 0;

        data.forEach(bill => {
          const div = document.createElement('div');
          div.innerHTML = `
            <div class="bill">
              <div class="id_sp">${bill.Id_sp}</div>
              <div id="boder"></div>
              <div class="name_sp">${bill.Name_sp}</div>
              <div id="boder"></div>
              <div class="daymua">${bill.Day_mua}</div>
              <div id="boder"></div>
              <div class="soluong">${bill.So_luong}</div>
              <div id="boder"></div>
              <div class="doanhthu">${bill.Price_sp}</div>
            </div>`;
          grid.appendChild(div);

          totalQuantity += parseInt(bill.So_luong);
          totalRevenue += parseFloat(bill.Price_sp);
        });

        // Cập nhật tổng số lượng và doanh thu
        document.getElementById('soluong_total').textContent = totalQuantity.toLocaleString();
        document.getElementById('doanhthu_total').textContent = totalRevenue.toLocaleString() + ' VND';
      })
      .catch(err => {
        console.error('Lỗi:', err);
        grid.innerHTML = `<p class="text-black" style="color: #000000">Lỗi khi tải dữ liệu.</p>`;
      });
  }

  // Nút tìm kiếm
  searchBtn.addEventListener('click', () => {
    const params = {};

    if (idInput.value.trim() !== '') params.Id_sp = idInput.value.trim();
    if (dayInput.value !== '') params.Day = new Date(dayInput.value).getDate();
    if (monthInput.value !== '') params.Month = new Date(monthInput.value + '-01').getMonth() + 1;
    if (yearInput.value !== '') params.Year = yearInput.value;

    loadProducts(params);
  });

  // Nút xóa
  clearBtn.addEventListener('click', () => {
    idInput.value = '';
    dayInput.value = '';
    monthInput.value = '';
    yearInput.value = '';
    loadProducts(); // Load lại toàn bộ không lọc
  });

  // Load lần đầu
  loadProducts();
});
