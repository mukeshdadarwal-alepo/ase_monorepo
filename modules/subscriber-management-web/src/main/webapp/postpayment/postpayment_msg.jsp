<% 	String message = "";
	boolean visible = false;
	boolean messageValidation = true;
	System.out.println("session object==="+session.getAttribute("valid"));
	if(session.getAttribute("valid")!=null){
		visible = true;
		messageValidation = new Boolean(String.valueOf(session.getAttribute("valid")));
		message=(String) session.getAttribute("message");
	} else {
		visible = false;
	}	
	
%>
<% if(visible) {if(messageValidation) {%>
<div class="portlet-msg-success"><%=message %></div>
<% }else{%>
<div class="portlet-msg-error"><%=message %></div>
<% } visible = false;session.setAttribute("valid",null);session.setAttribute("message",null);} %>
