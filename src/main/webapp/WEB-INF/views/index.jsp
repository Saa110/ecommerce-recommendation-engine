<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>E-Commerce Product Recommendation Engine</title>
    <link rel="stylesheet" type="text/css" href="styles.css">
</head>
<body>
    <header>
        <h1>Welcome to the E-Commerce Product Recommendation Engine</h1>
    </header>
    <nav>
        <ul>
            <li><a href="home.jsp">Home</a></li>
            <li><a href="products.jsp">Products</a></li>
            <li><a href="recommendations.jsp">Recommendations</a></li>
            <li><a href="profile.jsp">Profile</a></li>
        </ul>
    </nav>
    <main>
        <h2>Your Personalized Recommendations</h2>
        <div id="recommendations">
            <!-- Recommendations will be dynamically loaded here -->
        </div>
    </main>
    <footer>
        <p>&copy; 2023 E-Commerce Recommendation Engine</p>
    </footer>
</body>
</html>