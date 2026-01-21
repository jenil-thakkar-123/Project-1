<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="header.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Event Forgot Password</title>
</head>

<body>

<section class="contact-form-wrap section">
    <div class="container">

        <div class="row justify-content-center">
            <div class="col-lg-6">
                <div class="section-title text-center">
                    <h2 class="text-md mb-2">Event Forgot Password</h2>
                    <div class="divider mx-auto my-4"></div>
                </div>
            </div>
        </div>

        <div class="row justify-content-center">
            <div class="col-lg-6 col-md-8 col-sm-12">

                <form class="contact__form" method="post" action="EventController">

                    <!-- Email -->
                    <div class="form-group">
                        <input type="email"
                               name="email"
                               class="form-control"
                               placeholder="Enter Registered Email"
                               required>
                    </div>

                    <!-- Action -->
                    <input type="hidden" name="action" value="sendOTP">

                    <!-- Button -->
                    <div class="text-center">
                        <button class="btn btn-main btn-round-full" type="submit">
                            Send OTP
                        </button>
                    </div>

                    <!-- Error Message -->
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
