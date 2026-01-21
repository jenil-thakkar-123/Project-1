<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
  <!doctype html>
<html class="no-js" lang="zxx">

<head>
    <meta charset="utf-8">
    <meta http-equiv="x-ua-compatible" content="ie=edge">
    <title>EventCon — Feedback</title>
      <%@include file="header.jsp"%>
</head>

<body>
<script>
setTimeout(function() {
    let msg = document.querySelector(".alert");
    if (msg) msg.style.opacity = "0";
}, 3000);
</script>

<%
String msg = (String) session.getAttribute("msg");
String emsg = (String) session.getAttribute("emsg");
%>

<% if (msg != null) { %>
    <div class="alert alert-success text-center"><%= msg %></div>
<% session.removeAttribute("msg"); } %>

<% if (emsg != null) { %>
    <div class="alert alert-danger text-center"><%= emsg %></div>
<% session.removeAttribute("emsg"); } %>

    <!-- bradcam_area -->
    <div class="bradcam_area">
        <div class="single_bradcam  d-flex align-items-center bradcam_bg_1 overlay">
            <div class="container">
                <div class="row align-items-center justify-content-center">
                    <div class="col-xl-12">
                        <div class="bradcam_text text-center">
                            <h3>Feedback</h3>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- bradcam_area end -->

    <!-- ================ feedback section start ================= -->
    <section class="contact-section section-padding">
        <div class="container">
            <div class="row justify-content-center mb-5">
                <div class="col-lg-8">
                    <div class="feedback-card">
                        <h2 class="contact-title">Give Feedback</h2>

                        <!-- Feedback form: fields requested by user -->
                        <form id="feedbackForm" action="FeedbackController" method="post" novalidate>
                            <div class="form-row">
                                <div class="form-group col-md-6">
                                    <label for="customerName">Customer Name <span class="text-danger">*</span></label>
                                    <input type="text" class="form-control" id="customerName" name="customer" placeholder="Your name" required>
                                </div>
                                <div class="form-group col-md-6">
                                    <label for="email">Email</label>
                                    <input type="email" class="form-control" id="email" name="email" placeholder="you@domain.com">
                                </div>
                            </div>

                            <div class="form-row">
                                <div class="form-group col-md-6">
                                    <label for="eventSelect">Event <span class="text-danger">*</span></label>
                                    <select id="eventSelect" name="event" class="form-control" required>
                                        <option value="">Select event...</option>
                                        <option value=" Marriage"> Marriage</option>
                                        <option value="birthday">birthday</option>
                                        
                                    </select>
                                </div>

                                <div class="form-group col-md-6">
                                    <label>Rating <span class="text-danger">*</span></label>
                                    <div class="rating-stars d-flex align-items-center">
                                        <!-- Simple star-rating using radio buttons -->
                                        <input type="radio" name="rating" id="star5" value="5" required>
                                        <label for="star5" title="5 stars">★</label>
                                        <input type="radio" name="rating" id="star4" value="4">
                                        <label for="star4" title="4 stars">★</label>
                                        <input type="radio" name="rating" id="star3" value="3">
                                        <label for="star3" title="3 stars">★</label>
                                        <input type="radio" name="rating" id="star2" value="2">
                                        <label for="star2" title="2 stars">★</label>
                                        <input type="radio" name="rating" id="star1" value="1">
                                        <label for="star1" title="1 star">★</label>
                                    </div>
                                    <small class="form-text text-muted">Click a star to set rating.</small>
                                </div>
                            </div>

                            <div class="form-group">
                                <label for="suggestion">Suggestion / Comments</label>
                                <textarea class="form-control" id="suggestion" name="suggestion" rows="5" placeholder="Tell us what we can improve..."></textarea>
                            </div>

                            <div class="form-group d-flex justify-content-between align-items-center">
                                <div>
                                    <input type="checkbox" id="anonymous" name="anonymous">
                                    <label for="anonymous">Submit anonymously</label>
                                </div>
                                <button type="submit" class="button boxed-btn">Send Feedback</button>
                            </div>
                        </form>

                        <div id="feedbackAlert" class="mt-3" style="display:none;"></div>
                    </div>
                </div>
            </div>

            <!-- Sidebar contact info (kept similar to original) -->
            <div class="row">
                <div class="col-lg-4 offset-lg-2">
                    <div class="media contact-info mb-3">
                        <span class="contact-info__icon"><i class="ti-home"></i></span>
                        <div class="media-body">
                            <h3>Ahmedabad</h3>
                            <p>karnavati club </p>
                        </div>
                    </div>
                    <div class="media contact-info mb-3">
                        <span class="contact-info__icon"><i class="ti-tablet"></i></span>
                        <div class="media-body">
                            <h3>+91 9624082677</h3>
                            <p>Mon to Fri 9am to 6pm</p>
                        </div>
                    </div>
                    <div class="media contact-info">
                        <span class="contact-info__icon"><i class="ti-email"></i></span>
                        <div class="media-body">
                            <h3>jenilthakkar329@gmail.com</h3>
                            <p>Send us your query anytime!</p>
                        </div>
                    </div>
                </div>

                <div class="col-lg-4">
                    <!-- Optionally keep the map or replace with event photo/summary -->
                    <div class="feedback-map-box">
                        <h5>Upcoming Event</h5>
                        <p>Green Avenue — jan 11, 2026</p>
                    </div>
                </div>
            </div>
        </div>
    </section>
    <!-- ================ feedback section end ================= -->

    <!-- brand_area_start  -->
    <div class="brand_area black_bg">
        <div class="container">
            <div class="row">
                <div class="col-lg-12">
                    <div class="section_title text-center mb-80">
                        <h4 class="wow fadeInRight" data-wow-duration="1s" data-wow-delay=".3s">Sponsor Logos</h4>
                    </div>
                </div>
            </div>
            <div class="row">
                <div class="col-lg-12">
                    <div class="brand_wrap">
                        <div class="brand_active owl-carousel">
                            <div class="single_brand text-center">
                                <img src="img/brand/1.png" alt="">
                            </div>
                            <div class="single_brand text-center">
                                <img src="img/brand/2.png" alt="">
                            </div>
                            <div class="single_brand text-center">
                                <img src="img/brand/3.png" alt="">
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- brand_area_end  -->

    <!-- footer_start  -->
    <footer class="footer">
        <div class="footer_top">
            <div class="container">
                <div class="row justify-content-center">
                    <div class="col-lg-6 col-md-8">
                        <div class="footer_widget text-center">
                            <div class="address_details">
                                <h4>12 feb, 2025</h4>
                                <h3>karnavati club,ahmedabad</h3>
                                <p>The event regularly attracts a diverse range of attendees from around the world.</p>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </footer>
</body>

</html>
  