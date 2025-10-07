<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="_header.jsp" %>
<div class="container py-4">
    <h1>${product != null ? 'Edit Product' : 'New Product'}</h1>
    <form method="post" action="${pageContext.request.contextPath}/admin/products/save">
        <input type="hidden" name="id" value="${product.id}" />
        <div class="mb-3">
            <label class="form-label">Name</label>
            <input name="name" class="form-control" value="${product.name}" required />
        </div>
        <div class="mb-3">
            <label class="form-label">Description</label>
            <textarea name="description" class="form-control">${product.description}</textarea>
        </div>
        <div class="mb-3">
            <label class="form-label">Price</label>
            <input name="price" type="number" step="0.01" class="form-control" value="${product.price}" required />
        </div>
        <div class="mb-3">
            <label class="form-label">Stock</label>
            <input name="stock" type="number" class="form-control" value="${product.stock}" required />
        </div>
        <button class="btn btn-primary" type="submit">Save</button>
    </form>
</div>
<%@ include file="_footer.jsp" %>