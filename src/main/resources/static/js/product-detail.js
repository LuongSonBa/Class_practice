document.addEventListener("DOMContentLoaded", () => {
    const editBtn = document.getElementById("editBtn");
    const updateBtn = document.getElementById("updateBtn");

    editBtn.addEventListener("click", () => {
        document.getElementById("nameText").style.display = "none";
        document.getElementById("priceText").style.display = "none";
        document.getElementById("descText").style.display = "none";

        document.getElementById("nameInput").style.display = "inline";
        document.getElementById("priceInput").style.display = "inline";
        document.getElementById("descInput").style.display = "block";

        const manufactureSelect = document.getElementById("manufactureId");
        if (manufactureSelect) {
            manufactureSelect.style.display = "inline";
        }

        editBtn.style.display = "none";
        updateBtn.style.display = "inline";
    });

    updateBtn.addEventListener("click", () => {
        const updatedProduct = {
            name: document.getElementById("nameInput").value,
            price: document.getElementById("priceInput").value,
            description: document.getElementById("descInput").value
        };

        const manufactureSelect = document.getElementById("manufactureId");
        if (manufactureSelect) {
            updatedProduct.manufactureId =
                manufactureSelect.value === "" ? null : manufactureSelect.value;
        }

        const id = document.getElementById("productId").value;

        const token = document.querySelector('meta[name="_csrf"]').content;
        const header = document.querySelector('meta[name="_csrf_header"]').content;

        fetch(`/api/products/${id}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json",
                [header]: token
            },
            body: JSON.stringify(updatedProduct)
        })
        .then(async res => {
            if (!res.ok) {
                let message = "Cập nhật thất bại!";
                const err = await res.json().catch(() => null);

                if (err) {
                    // Validation
                    if (err.errors) {
                        message = err.errors
                            .map(e => e.message)
                            .join("\n");
                    }
                    // Not Found
                    else if (err.message) {
                        message = err.message;
                    }
                }

                alert(message);
                return;
            }

            alert("Cập nhật thành công!");
            location.reload();
        })
        .catch(err => console.error("Fetch error:", err));
    });
});
