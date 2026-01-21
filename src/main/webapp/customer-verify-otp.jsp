<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@include file="header.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Verify OTP</title>
</head>
<body>

<section class="contact-form-wrap section">
    <div class="container">
        <div class="row justify-content-center">
            <div class="col-lg-6">
                <div class="section-title text-center">
                    <h2 class="text-md mb-2">Event Verify OTP</h2>
                    <div class="divider mx-auto my-4"></div>
                </div>
            </div>
        </div>

        <div class="row">
            <div class="col-lg-12 col-md-12 col-sm-12">
                <form class="contact__form" method="post" action="CustomerController">

                    <input type="hidden" name="action" value="verify">

                    <div class="row">
                        <div class="col-lg-12">
                            <div class="form-group">
                                <input name="otp2" type="text" class="form-control"
                                       placeholder="Enter OTP" required>
                            </div>
                        </div>
                    </div>

                    <div class="text-center">
                        <button class="btn btn-main btn-round-full" type="submit">
                            Verify OTP
                        </button>
                    </div>

                    <p style="color:red;text-align:center">
                        <%= request.getAttribute("msg") != null ? request.getAttribute("msg") : "" %>
                    </p>

                </form>
            </div>
        </div>
    </div>
</section>

</body>
</html>
