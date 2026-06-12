document.addEventListener("DOMContentLoaded", function () {
    const loginBtn = document.getElementById("button");
  
    loginBtn.addEventListener("click", function () {
      const username = document.getElementById("name").value.trim();
      const password = document.getElementById("pass").value.trim();
  
      // Kiểm tra nhập thiếu
      if (!username || !password) {
        Swal.fire({
          icon: "warning",
          title: "Thiếu thông tin",
          text: "Vui lòng nhập đầy đủ tài khoản và mật khẩu!",
        });
        return;
      }
  
      // Kiểm tra tài khoản đúng hay không
      if (username === "nqhoang102@gmail.com" && password === "12345678") {
        Swal.fire({
          icon: "success",
          title: "Đăng nhập thành công!",
          showConfirmButton: false,
          timer: 1500,
        }).then(() => {
          window.location.href = "../Page_Home/Page_Home_Screen.php"; // Đổi thành URL trang bạn muốn chuyển đến
        });
      } else {
        Swal.fire({
          icon: "error",
          title: "Sai tài khoản hoặc mật khẩu!",
          text: "Vui lòng thử lại.",
        });
      }
    });
  });


  //
  // document.addEventListener("DOMContentLoaded", function () {
  //   const loginBtn = document.getElementById("button");
  
  //   loginBtn.addEventListener("click", function () {
  //     const username = document.getElementById("name").value.trim();
  //     const password = document.getElementById("pass").value.trim();
  
  //     // Kiểm tra nhập thiếu
  //     if (!username || !password) {
  //       Swal.fire({
  //         icon: "warning",
  //         title: "Thiếu thông tin",
  //         text: "Vui lòng nhập đầy đủ tài khoản và mật khẩu!",
  //       });
  //       return;
  //     }
  
  //     // Kiểm tra tài khoản đúng hay không
  //     if (username === "nqhoang102@gmail.com" && password === "12345678") {
  //       Swal.fire({
  //         icon: "success",
  //         title: "Đăng nhập thành công!",
  //         showConfirmButton: false,
  //         timer: 1500,
  //       }).then(() => {
  //         window.location.href = "../Page_Home/Page_Home_Screen.php"; // Đổi thành URL trang bạn muốn chuyển đến
  //       });
  //     } else {
  //       Swal.fire({
  //         icon: "error",
  //         title: "Sai tài khoản hoặc mật khẩu!",
  //         text: "Vui lòng thử lại.",
  //       });
  //     }
  //   });
  // });
  
  