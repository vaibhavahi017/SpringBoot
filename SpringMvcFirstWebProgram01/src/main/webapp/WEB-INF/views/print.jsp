<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cricket Player Details</title>
    <style>
        /* Modern, clean CSS styling */
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f7f6;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }
        .card {
            background-color: #ffffff;
            padding: 30px 40px;
            border-radius: 10px;
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
            border-left: 5px solid #007bff;
            width: 350px;
        }
        h2 {
            color: #333;
            text-align: center;
            margin-bottom: 20px;
            border-bottom: 1px solid #eee;
            padding-bottom: 10px;
        }
        .info-group {
            margin-bottom: 15px;
        }
        .label {
            font-size: 14px;
            color: #666;
            font-weight: bold;
            text-transform: uppercase;
            letter-spacing: 1px;
        }
        .value {
            font-size: 18px;
            color: #222;
            margin-top: 5px;
        }
        ul {
            list-style-type: none;
            padding-left: 0;
            margin-top: 5px;
        }
        li {
            background-color: #e9ecef;
            margin-bottom: 5px;
            padding: 8px 12px;
            border-radius: 5px;
            font-size: 16px;
            color: #333;
        }
    </style>
</head>
<body>


    <div class="card">
        <h2>Player Information</h2>

        <%
            // Fetching data from request (Type casting is done here)
            String name = (String) request.getAttribute("name");
            Integer wickets = (Integer) request.getAttribute("wicket");
            List<String> names = (List<String>) request.getAttribute("famous");
        %>

        <div class="info-group">
            <div class="label">Name:</div>
            <div class="value"><%= (name != null) ? name : "N/A" %></div>
        </div>

        <div class="info-group">
            <div class="label">Wickets:</div>
            <div class="value"><%= (wickets != null) ? wickets : "0" %></div>
        </div>

        <div class="info-group">
            <div class="label">Famous Players:</div>
            <% 
                // It is best practice to loop through a List rather than printing the whole object
                if (names != null && !names.isEmpty()) { 
            %>
                <ul>
                    <% for (String player : names) { %>
                        <li><%= player %></li>
                    <% } %>
                </ul>
            <% } else { %>
                <div class="value">No players found.</div>
            <% } %>
        </div>

    </div>
 
 
 
</body>
</html>