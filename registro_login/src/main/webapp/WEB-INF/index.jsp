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
    <h2>Registro</h2>
    <form:form action="/procesa/registro" method="POST" modelAttribute="nuevoUsuario">
        <div>
            <form:label path="nombreUsuario">Usuario: </form:label>
            <form:input path="nombreUsuario" type="text"></form:input>
            <form:errors path="nombreUsuario"/>
        </div>
        <div>
            <form:label path="password">Contraseña: </form:label>
            <form:input path="password" type="password"></form:input>
            <form:errors path="password"/>
        </div>
        <div>
            <form:label path="confirmPassword">Confirmar Contraseña: </form:label>
            <form:input path="confirmPassword" type="password"></form:input>
            <form:errors path="confirmPassword"/>
        </div>
        <div>
            <form:label path="email">Correo: </form:label>
            <form:input path="email" type="email"></form:input>
            <form:errors path="email"/>
        </div>
        <div>
            <form:label path="nombre">Nombre: </form:label>
            <form:input path="nombre" type="text"></form:input>
            <form:errors path="nombre"/>
        </div>
        <div>
            <form:label path="apellido">Apellido: </form:label>
            <form:input path="apellido" type="text"></form:input>
            <form:errors path="apellido"/>
        </div>
        <div>
            <form:label path="fechaNacimiento">Fecha de nacimiento: </form:label>
            <form:input path="fechaNacimiento" type="date"></form:input>
            <form:errors path="fechaNacimiento"/>
        </div>
        <button>
            Registrarse
        </button>
    </form:form>
    <br>
    <h2>Login</h2>
    <form:form action="/procesa/login" method="POST" modelAttribute="usuarioLogin">
        <div>
            <form:label path="nombreUsuario">Nombre de Usuario: </form:label>
            <form:input path="nombreUsuario" type="text"></form:input>
            <form:errors path="nombreUsuario"/>
        </div>
        <div>
            <form:label path="password">Contraseña: </form:label>
            <form:input path="password" type="password"></form:input>
            <form:errors path="password"/>
        </div>
        <button>
            Login
        </button>
    </form:form>
</body>
</html>