const API = '/api';

async function fetchProducts() {
    const res = await fetch(`${API}/products`);
    return res.json();
}

function renderProducts(products) {
    const container = document.getElementById('products');
    container.innerHTML = '';
    products.forEach(p => {
        const col = document.createElement('div');
        col.className = 'col-md-4 mb-3';
        col.innerHTML = `
            <div class="card h-100">
                <div class="card-body d-flex flex-column">
                    <h5 class="card-title">${p.name}</h5>
                    <p class="card-text">${p.description || ''}</p>
                    <div class="mt-auto">
                        <p class="fw-bold">$${p.price.toFixed(2)}</p>
                        <button class="btn btn-sm btn-primary" onclick="addToCart(${p.id})">Add to cart</button>
                    </div>
                </div>
            </div>
        `;
        container.appendChild(col);
    });
}

let cart = {};

function loadCart() {
    try {
        cart = JSON.parse(localStorage.getItem('cart') || '{}');
    } catch (e) {
        cart = {};
    }
    renderCart();
}

function saveCart() {
    localStorage.setItem('cart', JSON.stringify(cart));
    renderCart();
}

function addToCart(id) {
    cart[id] = (cart[id] || 0) + 1;
    saveCart();
}

function removeFromCart(id) {
    delete cart[id];
    saveCart();
}

function updateQty(id, qty) {
    if (qty <= 0) {
        removeFromCart(id);
        return;
    }
    cart[id] = qty;
    saveCart();
}

async function renderCart() {
    const container = document.getElementById('cart');
    container.innerHTML = '';

    const ids = Object.keys(cart).map(x => parseInt(x));
    if (ids.length === 0) {
        container.innerHTML = '<p>Your cart is empty.</p>';
        document.getElementById('checkout').style.display = 'none';
        return;
    }

    const products = await fetch(`${API}/products`).then(r => r.json());
    const byId = {};
    products.forEach(p => byId[p.id] = p);

    const table = document.createElement('table');
    table.className = 'table';
    table.innerHTML = `
        <thead><tr><th>Product</th><th>Qty</th><th>Price</th><th></th></tr></thead>
    `;
    const tbody = document.createElement('tbody');

    let total = 0;
    ids.forEach(id => {
        const p = byId[id];
        const qty = cart[id];
        const row = document.createElement('tr');
        row.innerHTML = `
            <td>${p.name}</td>
            <td><input type="number" min="0" value="${qty}" style="width:80px" onchange="updateQty(${id}, this.value)" /></td>
            <td>$${(p.price*qty).toFixed(2)}</td>
            <td><button class="btn btn-sm btn-danger" onclick="removeFromCart(${id})">Remove</button></td>
        `;
        tbody.appendChild(row);
        total += p.price * qty;
    });

    table.appendChild(tbody);
    container.appendChild(table);

    const totalDiv = document.createElement('div');
    totalDiv.className = 'mb-2';
    totalDiv.innerHTML = `<strong>Total: $${total.toFixed(2)}</strong>`;
    container.appendChild(totalDiv);

    document.getElementById('checkout').style.display = 'block';

    // attach checkout handler
    const form = document.getElementById('checkoutForm');
    form.onsubmit = async (e) => {
        e.preventDefault();
        const name = document.getElementById('customerName').value;
        const email = document.getElementById('customerEmail').value;
        const items = ids.map(id => ({
            productId: id,
            productName: byId[id].name,
            quantity: cart[id],
            unitPrice: byId[id].price
        }));
        const order = { customerName: name, customerEmail: email, items, total };
        const res = await fetch(`${API}/orders`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(order)
        });
        const saved = await res.json();
        localStorage.removeItem('cart');
        cart = {};
        renderCart();
        document.getElementById('orderResult').innerHTML = `<div class="alert alert-success">Order placed. ID: ${saved.id}</div>`;
    };
}

// init
window.addEventListener('DOMContentLoaded', async () => {
    const products = await fetchProducts();
    renderProducts(products);
    loadCart();
});
