<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="_header.jsp" %>
<div class="container py-4">
    <h1>Shopping Cart</h1>
    <a class="btn btn-secondary mb-3" href="${pageContext.request.contextPath}/products">Back to Products</a>

    <c:if test="${empty cart}">
        <p>Your cart is empty.</p>
    </c:if>

    <c:if test="${not empty cart}">
        <form action="${pageContext.request.contextPath}/cart/update" method="post">
            <div class="table-responsive">
            <table class="table">
                <thead><tr><th>Product</th><th>Qty</th><th>Price</th><th></th></tr></thead>
                <tbody>
                <c:forEach var="entry" items="${cart}">
                    <tr>
                        <td>${entry.value.product.name}</td>
                        <td><input type="number" name="qty_${entry.key}" value="${entry.value.quantity}" min="0" style="width:80px"/></td>
                        <td>$${entry.value.product.price*entry.value.quantity}</td>
                        <td>
                            <a class="btn btn-sm btn-danger" href="${pageContext.request.contextPath}/cart/remove?productId=${entry.key}">Remove</a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
            </div>
            <div class="mb-2"><strong>Total: $${total}</strong></div>
            <button class="btn btn-primary" formaction="${pageContext.request.contextPath}/order/checkout">Checkout</button>
            <button class="btn btn-secondary" type="submit">Update Cart</button>
        </form>
    </c:if>
</div>
<%@ include file="_footer.jsp" %>