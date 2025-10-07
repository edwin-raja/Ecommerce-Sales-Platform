<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="_header.jsp" %>
<div class="container py-4">
    <h1>Product Catalog</h1>
    <a class="btn btn-secondary mb-3" href="${pageContext.request.contextPath}/cart">View Cart (${cartCount})</a>
    <div class="row">
        <c:forEach var="p" items="${products}">
            <div class="col-md-4 col-sm-6 mb-3">
                <div class="card h-100">
                    <div class="card-body d-flex flex-column">
                        <h5 class="card-title">${p.name}</h5>
                        <p class="card-text">${p.description}</p>
                        <div class="mt-auto">
                            <p class="fw-bold">$${p.price}</p>
                            <form action="${pageContext.request.contextPath}/cart/add" method="post" class="d-inline-block">
                                <input type="hidden" name="productId" value="${p.id}" />
                                <button class="btn btn-sm btn-primary">Add to cart</button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>
<%@ include file="_footer.jsp" %>