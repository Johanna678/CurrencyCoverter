<%-- 
    Document   : rand_to_dollar
    Created on : Apr 4, 2026, 11:33:39 PM
    Author     : johan
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Dollar to Rand Page</title>
    </head>
    <body>
        <h1>Dollar amount</h1>
        Please enter the Dollar amount below to convert
        <form action="ConversionServlet" method="POST">
            Rand amount:
            <input type="text" name="value" required="" />
            <br>
            <input type="text" name="op" value="dtr" hidden="true"/>
            <br>
            <input type="submit" value="CONVERT" />
        </form>
    </body>
</html>
