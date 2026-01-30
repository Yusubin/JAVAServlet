<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="VO.userVO" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User List</title>
<style>
	table{width:100%; border-top:1px solid #444444; border-collapse:collapse;}
	th,td{border-bottom:1px solid #444444; padding:10px}
</style>
</head>
<body>

<table border="1">
<tr>
    <th>User_id</th>
    <th>User_address</th>
    <th>User_email</th>
    <th>User_active</th>
    <th>User_phonenumber</th>
    <th>User_password</th>
    <th>User_rank</th>
    <th>User_date</th>
    <th>User_modify_date</th>
</tr>

<%
    List<userVO> userList = (List<userVO>)request.getAttribute("userList");

    for(int i = 0; i < userList.size(); i++) {
        userVO userVo = userList.get(i);
%>
<tr>
    <td><%= userVo.getUser_id() %></td>
    <td><%= userVo.getUser_address() %></td>
    <td><%= userVo.getUser_email() %></td>
    <td><%= userVo.getUser_active() %></td>
    <td><%= userVo.getUser_phonernumber() %></td>
    <td><%= userVo.getUser_password() %></td>
    <td><%= userVo.getUser_rank() %></td>
    <td><%= userVo.getUser_date() %></td>
    <td><%= userVo.getUser_modify_date() %></td>
</tr>
<%
    }
%>

</table>

</body>
</html>
