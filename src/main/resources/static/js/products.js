document.addEventListener("DOMContentLoaded", () => {
    // Lấy CSRF token
    const csrfToken = document.querySelector("meta[name='_csrf']").getAttribute("content");
    const csrfHeader = document.querySelector("meta[name='_csrf_header']").getAttribute("content");

    // Bắt sự kiện tất cả nút Delete
    document.querySelectorAll('.deleteBtn').forEach(btn => {
        btn.addEventListener('click', () => {	
            const id = btn.getAttribute('data-id');
            if (confirm("Bạn có chắc chắn muốn xóa sản phẩm này?")) {
                fetch(`/products/${id}`, {
                    method: "DELETE",
                    headers: {
                        "Content-Type": "application/json",
                        [csrfHeader]: csrfToken
                    }
                })
                .then(res => {
                    if (res.ok) {
                        alert("Xóa thành công!");
                        // Xóa row khỏi table mà không reload
                        const row = btn.closest('tr');
                        if (row) row.remove();
                    } else {
                        alert("Xóa thất bại!");
                    }
                })
                .catch(err => console.error("Error:", err));
            }
        });
    });
});