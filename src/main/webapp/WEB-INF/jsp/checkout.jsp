<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="_header.jsp" %>
<div class="container py-4">
    <h1>Checkout</h1>
    <form action="${pageContext.request.contextPath}/order/place" method="post">
        <div class="mb-3">
            <label class="form-label">Name</label>
            <input name="customerName" class="form-control" required />
        </div>
        <div class="mb-3">
            <label class="form-label">Email</label>
            <input name="customerEmail" type="email" class="form-control" required />
        </div>
        <div class="mb-3">
            <strong>Order Total: $${total}</strong>
        </div>
        <button class="btn btn-primary" type="submit">Place Order</button>
    </form>
</div>
<%@ include file="_footer.jsp" %>