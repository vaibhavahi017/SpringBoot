<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Welcome to Spring MVC</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(to right, #e3f2fd, #f3e5f5);
            margin: 0;
            padding: 0;
        }

        .container {
            width: 70%;
            margin: 60px auto;
            background-color: white;
            padding: 35px;
            border-radius: 15px;
            box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
        }

        h1 {
            color: #1565c0;
            text-align: center;
        }

        h2 {
            color: #6a1b9a;
        }

        p {
            font-size: 18px;
            line-height: 1.6;
            color: #333;
        }

        ul {
            font-size: 17px;
            line-height: 2;
        }

        .message {
            background-color: #e8f5e9;
            padding: 20px;
            border-left: 5px solid #2e7d32;
            border-radius: 5px;
            margin-bottom: 25px;
        }

        .footer {
            text-align: center;
            margin-top: 30px;
            color: #555;
            font-weight: bold;
        }
    </style>
</head>

<body>

    <div class="container">

        <h1>Welcome to Spring MVC!</h1>

        <div class="message">
            <h2>Happy Learning!</h2>

            <p>
                Congratulations on starting your journey with
                <strong>Spring MVC</strong>.
            </p>

            <p>
                Spring MVC is a powerful Java web framework that helps us
                develop structured, maintainable, and scalable web
                applications.
            </p>

            <p>
                Keep learning, keep practicing, and keep building.
                Every concept you learn today will help you become
                a better Java developer tomorrow.
            </p>
        </div>

        <h2>Advantages of Spring MVC</h2>

        <ul>
            <li>Follows the Model-View-Controller (MVC) design pattern.</li>
            <li>Provides clear separation between business logic and presentation logic.</li>
            <li>Supports flexible URL mapping using annotations.</li>
            <li>Reduces tight coupling between application components.</li>
            <li>Supports easy integration with Spring, Hibernate, and JDBC.</li>
            <li>Makes web applications easier to maintain and test.</li>
            <li>Provides centralized request handling through DispatcherServlet.</li>
        </ul>

        <div class="footer">
            <p>Learn Today | Build Tomorrow | Become an Expert</p>
            <p>Best Wishes for Your Spring MVC Learning Journey!</p>
        </div>

    </div>

</body>
</html>