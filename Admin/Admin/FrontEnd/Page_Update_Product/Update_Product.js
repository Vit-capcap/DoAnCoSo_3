document.addEventListener("DOMContentLoaded", () => {
  const form = document.getElementById("productForm");
  if (!form) return;

  form.addEventListener("submit", async (e) => {
    e.preventDefault();

    const formData = new FormData(form);

    try {
      const response = await fetch("../../BackEnd/Update_Product.php", {
        method: "POST",
        body: formData,
      });

      const result = await response.json();

      if (response.ok && result.success) {
        Swal.fire("Thành công", "Cập nhật sản phẩm thành công", "success");
        setFormEditable(false);
        document.getElementById("editBtn").style.display = "inline-block";
        document.getElementById("saveBtn").style.display = "none";
      } else {
        Swal.fire("Lỗi", result.message || "Cập nhật thất bại", "error");
      }
    } catch (error) {
      console.error("Lỗi khi gửi dữ liệu:", error);
      Swal.fire("Lỗi", "Không thể gửi dữ liệu lên server", "error");
    }
  });
});
