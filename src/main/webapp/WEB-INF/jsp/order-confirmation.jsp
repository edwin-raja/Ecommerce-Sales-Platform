<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="_header.jsp" %>
<div class="container py-4">
    <h1>Thank you!</h1>
    <p>Your order has been placed. Order ID: <strong>${order.id}</strong></p>
    <a class="btn btn-primary" href="${pageContext.request.contextPath}/products">Continue Shopping</a>
</div>
<%@ include file="_footer.jsp" %>