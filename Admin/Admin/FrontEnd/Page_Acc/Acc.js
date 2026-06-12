document.addEventListener('DOMContentLoaded', () => {

    const toggleBtn = document.getElementById('icon_menu');
    const menu = document.querySelector('.Menu');
  
    toggleBtn.addEventListener('click', () => {
      menu.classList.toggle('active');
    });


    fetch("../../BackEnd/GET_User.php")
      .then(res => res.json())
      .then(response => {
        if (!response.success || !response.data || response.data.length === 0) {
          Swal.fire("Lỗi", "Không tìm thấy dữ liệu người dùng", "error");
          return;
        }
        const data = response.data[0];

        document.getElementById("id").value = data.Id_acc || '';
        document.getElementById("name").value = data.Name || '';
        document.getElementById("email").value = data.Email || '';
        document.getElementById("sdt").value = data.Phone || '';
        document.getElementById("sex").value = data.Sex || '';
        document.getElementById("day").value = data.Birthday || '';
        document.getElementById("address").value = data.Address || '';
      })
      .catch(err => {
        console.error("Lỗi khi tải dữ liệu người dùng:", err);
        Swal.fire("Lỗi", "Không thể tải dữ liệu người dùng", "error");
      });
  });