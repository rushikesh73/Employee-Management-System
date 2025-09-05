<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
    <%@ page import="com.Employee.Entity.Employee" %>
    <%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%
List <Employee> obj = (List<Employee>) request.getAttribute("yes");
%>

<%
            
                for (Employee emp : obj) {
    %>
            
            <h3> Id:  <%= emp.getId() %></h3>
             <h3> First name: <%= emp.getFname() %></h3>
             <h3>  Middle name: <%= emp.getMname() %></h3>
              <h3> Last name: <%= emp.getLname() %></h3>
              <h3> Age: <%= emp.getAge() %></h3>
              <h3>  Mobile Number:<%= emp.getmNum() %></h3>
              
              <%
                }
              %>
           
        
               
            
       
        


        
</body>
</html>