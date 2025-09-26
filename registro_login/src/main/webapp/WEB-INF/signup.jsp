<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
</head>
<body>
    <c:form action="" method="POST" modelAttribute="nuevoUsuario">
        <div>
            <form:label path="usuario"></form:label>
            <form:input path="usuario" type="text"></form:input>
            <form:errors path="usuario"/>
        </div>
        <div>
            <form:label path="pass"></form:label>
            <form:input path="pass" type="password"></form:input>
            <form:errors path="pass"/>
        </div>
        <div>
            <form:label path="confirmarPass"></form:label>
            <form:input path="confirmarPass" type="password"></form:input>
            <form:errors path="confirmarPass"/>
        </div>
        <div>
            <form:label path="correo"></form:label>
            <form:input path="correo" type="email"></form:input>
            <form:errors path="correo"/>
        </div>
        <div>
            <form:label path="nombre"></form:label>
            <form:input path="nombre" type="text"></form:input>
            <form:errors path="nombre"/>
        </div>
        <div>
            <form:label path="apellido"></form:label>
            <form:input path="apellido" type="text"></form:input>
            <form:errors path="apellido"/>
        </div>
        <div>
            <form:label path="fechaNacimiento"></form:label>
            <form:input path="fechaNacimiento" type="date"></form:input>
            <form:errors path="fechaNacimiento"/>
        </div>
    </c:form>
</body>
</html>