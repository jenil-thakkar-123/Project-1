<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="header.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Customer New Password</title>
</head>
<body>
<section class="contact-form-wrap section">
    <div class="container">

        <div class="row justify-content-center">
            <div class="col-lg-6">
                <div class="section-title text-center">
                    <h2 class="text-md mb-2">Customer New Password</h2>
                    <div class="divider mx-auto my-4"></div>
                </div>
            </div>
        </div>

        <div class="row justify-content-center">
            <div class="col-lg-6 col-md-8 col-sm-12">

                <form class="contact__form" method="post" action="CustomerController">

                    <!-- Hidden Fields -->
                    <input type="hidden" name="action" value="new password">

                    <%
                        String email = (String) request.getAttribute("email");
                    %>
                    <input type="hidden" name="email" value="<%= email %>">

                    <div class="form-group">
      <input type="password" name="np" class="form-control"placeholder="New Password" required>
                    </div>
            <div class="form-group">
 <input type="password"  name="cnp" class="form-control" placeholder="Confirm New Password" required>
                    </div>

                    <div class="text-center">
                        <button class="btn btn-main btn-round-full" type="submit">
                            Change Password
                        </button>
                    </div>
                    <%
                        if (request.getAttribute("msg") != null) {
                    %>
                        <p style="color:red;text-align:center;margin-top:15px;">
                            <%= request.getAttribute("msg") %>
                        </p>
                    <%
                        }
                    %>
                </form>
            </div>
        </div>
    </div>
</section>

</body>
</html>
