<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="model.Customer"%>

<%
Customer c = null; 
if(session.getAttribute("data") != null){
    c = (Customer) session.getAttribute("data");
} else {
    response.sendRedirect("customer-login.jsp");
}
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta http-equiv="x-ua-compatible" content="ie=edge">
    <title>EventCon</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <!-- CSS Files -->
    <link rel="stylesheet" href="css/bootstrap.min.css">
    <link rel="stylesheet" href="css/owl.carousel.min.css">
    <link rel="stylesheet" href="css/magnific-popup.css">
    <link rel="stylesheet" href="css/font-awesome.min.css">
    <link rel="stylesheet" href="css/themify-icons.css">
    <link rel="stylesheet" href="css/gijgo.css">
    <link rel="stylesheet" href="css/nice-select.css">
    <link rel="stylesheet" href="css/animate.css">
    <link rel="stylesheet" href="css/flaticon.css">
    <link rel="stylesheet" href="css/slicknav.css">
    <link rel="stylesheet" href="css/style.css">
     <style>
header,
.main-header-area,
.header-area,
#sticky-header {
    background-color: #1e90ff !important;   /* your new header color */
}

.submenu {
    background-color: #fff !important; /* submenu white */
}
body {
    padding-top: 120px !important;   /* header ke niche automatic space */
}
.login-msg {
    text-align: center;
    width: 100%;
    font-size: 18px;
    font-weight: bold;
    color: red;
    margin-top: 10px;
}

</style>
   
</head>
<script>
setTimeout(function() {
    var msg = document.querySelector(".alert");
    if (msg) {
        msg.style.display = "none";
    }
}, 3000);
</script>
<body>
    <header>
        <div class="header-area">
            <div id="sticky-header" class="main-header-area">
                <div class="container">
                    <div class="header_bottom_border">
                        <div class="row align-items-center">
                            <div class="col-xl-3 col-lg-3">
                                <div class="logo">
                                    <a href="index.html">
                                        <img src="img/logo.png" alt="EventCon Logo">
                                    </a>
                                </div>
                            </div>
                            <div class="col-xl-6 col-lg-6">
                                <div class="main-menu d-none d-lg-block">
                                    <nav>
                                        <ul id="navigation">
                                            <li><a href="customer-home.jsp">Home</a></li>
                                            <li class="nav-item dropdown">
                                                <a class="nav-link dropdown-toggle" href="#" id="dropdown03" data-toggle="dropdown">
                                                    Appointment 
                                                </a>
                                                <ul class="dropdown-menu" aria-labelledby="dropdown03">
                                                    <li><a class="dropdown-item" href="customer-pending-appointments.jsp">Event Pending</a></li>
                                                    <li><a class="dropdown-item" href="customer-complet-appointments.jsp">Completed</a></li>
                                                </ul>
                                            </li>
                                  <li class="nav-item dropdown"><a
							class="nav-link dropdown-toggle" href="event.jsp"
							id="dropdown03" data-toggle="dropdown" aria-haspopup="true"
							aria-expanded="false">Events Book <i class="icofont-thin-down"></i></a>
							<ul class="dropdown-menu" aria-labelledby="dropdown03">
								<li><a class="dropdown-item"
									href="event-category.jsp?category=Marriage">marriage event</a></li>
								<li><a class="dropdown-item"
									href="event-category.jsp?category=Birthday">birthday event </a></li>
							</ul></li>
						<li class="nav-item dropdown"><a
							class="nav-link dropdown-toggle" href="event.jsp"
							id="dropdown03" data-toggle="dropdown" aria-haspopup="true"
							aria-expanded="false"><%=c.getName()%> <i
								class="icofont-thin-down"></i></a>
							<ul class="dropdown-menu" aria-labelledby="dropdown03">
								<li><a class="dropdown-item"
									href="customer-profile.jsp">Profile</a></li>
								<li><a class="dropdown-item" href="customer-change-password.jsp">Change
										Password </a></li>
								<li><a class="dropdown-item" href="customer-logout.jsp">Logout
								</a></li>
							</ul></li>
                                        </ul>
                                    </nav>
                                </div>
                            </div>
                            <div class="col-12">
                                <div class="mobile_menu d-block d-lg-none"></div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </header>

    <!-- JS Files -->
    <script src="js/vendor/jquery-1.12.4.min.js"></script>
    <script src="js/popper.min.js"></script>
    <script src="js/bootstrap.min.js"></script>
    <script src="js/main.js"></script>
</body>
</html>
