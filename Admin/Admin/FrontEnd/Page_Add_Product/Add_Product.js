document.addEventListener('DOMContentLoaded', function () {
    const form = document.getElementById('productForm');
    const categorySelect = document.getElementById('category');

    const previews = document.querySelectorAll("img[id^='preview']");
    const boxes = document.querySelectorAll(".image-box");
  
    // Xử lý submit
    form.addEventListener('submit', function (e) {
      e.preventDefault();
      
      //Kiểm tra hình ảnh
      let allImagesSelected = true;
      for (let i = 1; i <= 6; i++) {
        const input = document.getElementById(`img${i}`);
        if (!input.files || input.files.length === 0) {
          allImagesSelected = false;
          break;
        }
      }
      //Thống báo lỗi hình ảnh
      if (!allImagesSelected) {
        Swal.fire({
          icon: 'warning',
          title: '⚠️ Thiếu hình ảnh',
          text: 'Vui lòng chọn đủ 6 hình ảnh sản phẩm trước khi gửi.',
          background: '#fffbea',
          color: '#78350f',
          iconColor: '#f59e0b',
          confirmButtonColor: '#f59e0b',
          confirmButtonText: 'OK'
        });
        return; // ❌ Không gửi form
      }
  
      const formData = new FormData(form);
  
      fetch('../../BackEnd/Add_Product.php', {
        method: 'POST',
        body: formData
      })
        .then(response => response.text())
        .then(result => {
          form.reset();
          previews.forEach((img, i) => {
            img.style.display = "none"; // Ẩn ảnh
            boxes[i].innerHTML = `
              <input type="file" id="img${i+1}" name="img${i+1}" accept="image/*" onchange="previewImage(event, ${i})" hidden>
              <img id="preview${i}" src="#" alt="Xem trước ảnh" style="display:none;">
              <span>+</span>
            `;
          });

          Swal.fire({
            icon: 'success',
            title: '🎉 Thêm sản phẩm thành công!',
            text: 'Sản phẩm của bạn đã được lưu vào hệ thống.',
            background: '#f0f9f4',
            color: '#14532d',
            iconColor: '#16a34a',
            confirmButtonColor: '#16a34a',
            confirmButtonText: '👍 OK'
          });
        })
    });
  
    // Load danh sách thể loại từ API
    fetch('../../BackEnd/GET_Categories.php')
      .then(response => response.json())
      .then(data => {
        data.forEach(item => {
          const option = document.createElement('option');
          option.value = item.id;
          option.textContent = item.name;
          categorySelect.appendChild(option);
        });
      })
      .catch(error => {
        console.error('Lỗi khi tải thể loại:', error);
      });
  });
