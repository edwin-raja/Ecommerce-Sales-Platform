<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="_header.jsp" %>
<div class="container py-4">
    <h1>Admin - Products</h1>
    <a class="btn btn-primary mb-3" href="${pageContext.request.contextPath}/admin/products/new">New Product</a>
    <div class="table-responsive">
    <table class="table">
        <thead><tr><th>ID</th><th>Name</th><th>Price</th><th>Stock</th><th></th></tr></thead>
        <tbody>
        <c:forEach var="p" items="${products}">
            <tr>
                <td>${p.id}</td>
                <td>${p.name}</td>
                <td>$${p.price}</td>
                <td>${p.stock}</td>
                <td>
                    <a class="btn btn-sm btn-secondary" href="${pageContext.request.contextPath}/admin/products/edit?id=${p.id}">Edit</a>
                    <a class="btn btn-sm btn-danger" href="${pageContext.request.contextPath}/admin/products/delete?id=${p.id}">Delete</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
    </div>
</div>
<%@ include file="_footer.jsp" %>