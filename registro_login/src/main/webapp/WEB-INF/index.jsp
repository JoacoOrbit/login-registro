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
    <form:form action="/procesa/registro" method="POST" modelAttribute="nuevoUsuario">
        <div>
            <form:label path="usuario">Usuario: </form:label>
            <form:input path="usuario" type="text"></form:input>
            <form:errors path="usuario"/>
        </div>
        <div>
            <form:label path="pass">Contraseña: </form:label>
            <form:input path="pass" type="password"></form:input>
            <form:errors path="pass"/>
        </div>
        <div>
            <form:label path="confirmarPass">Confirmar Contraseña: </form:label>
            <form:input path="confirmarPass" type="password"></form:input>
            <form:errors path="confirmarPass"/>
        </div>
        <div>
            <form:label path="correo">Correo: </form:label>
            <form:input path="correo" type="email"></form:input>
            <form:errors path="correo"/>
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
    <form:form action="/procesa/login" method="POST" modelAttribute="usuarioLogin">
        <div>
            <form:label path="usuario">Usuario: </form:label>
            <form:input path="usuario" type="text"></form:input>
            <form:errors path="usuario"/>
        </div>
        <div>
            <form:label path="pass">Contraseña: </form:label>
            <form:input path="pass" type="password"></form:input>
            <form:errors path="pass"/>
        </div>
        <button>
            Login
        </button>
    </form:form>
</body>
</html>