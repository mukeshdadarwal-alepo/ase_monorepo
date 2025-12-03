<script type="text/javascript" language="javascript"> 
	jQuery(document).ready(function() {
		jQuery('legend.colapsable').each(function(){
            if (jQuery(this).hasClass("expand")) {
                jQuery(this).parent('fieldset').children('.colapse-section').show();
            }
            if (jQuery(this).hasClass("colapse")) {
                jQuery(this).parent('fieldset').children('.colapse-section').hide();
            }
        });
		jQuery('legend.colapsable').click(function() {
			jQuery(this).parent('fieldset').children('.colapse-section').toggle();
			if (jQuery(this).hasClass("expand")) {
				jQuery(this).removeClass("expand");
				jQuery(this).addClass("colapse");
			}
			else if (jQuery(this).hasClass("colapse")) {
				jQuery(this).removeClass("colapse");
				jQuery(this).addClass("expand");
			}
		});
	});
</script>
<% if(session.getAttribute("chnageProductNowTemplate")!=null){ %>
	<div id ="chnageProductNowTemplate"> <%=session.getAttribute("chnageProductNowTemplate")%><%session.setAttribute("chnageProductNowTemplate",null);%></div>
<%} else if(session.getAttribute("additionalSessionResponse")!=null) { %>
	<div id ="additionalSessionResponse"> <%=session.getAttribute("additionalSessionResponse")%><%session.setAttribute("additionalSessionResponse",null);%></div>
	<%if(session.getAttribute("additionalSessionSubResponse")!=null){ %>
		<div id ="additionalSessionSubResponse"><%=session.getAttribute("additionalSessionSubResponse")%><%session.setAttribute("additionalSessionSubResponse",null);%></div>
	<% }%>
<% }else { %>
<%
	String message = "";
	String additionalresponce=request.getParameter("additional_response");
	Object valid=session.getAttribute("valid");
	boolean visible = false;
	boolean messageValidation = true;
	System.out.println("session object==="+session.getAttribute("valid"));
	System.out.println("Additional Response"+additionalresponce);
	if(valid!=null){
		visible = true;
		messageValidation = new Boolean(String.valueOf(valid));
		message=(String) session.getAttribute("message");
	} else {
		visible = false;
	}
 %>
<% if(visible) {if(messageValidation && message!=null ) { %>
<div class="response portlet-msg-success"><%=message%></div>
<% }else if( message!=null ){ %>
<div class="response portlet-msg-error"><%=message %></div>
<% } 
visible = false;session.setAttribute("valid",null);session.setAttribute("message",null);} %>

<div class="additional_response" id="additional_response" style="display: none;">
	<%=additionalresponce %>
</div>

<% if(session.getAttribute("RateGroupUnRatedTime")!= null) { %>
<%    System.out.println("Unrated Time Period in ResultMessage.JSP -->" +session.getAttribute("RateGroupUnRatedTime")); %>
	<div id ="unRatedTimeSessionResponse" style="display: none;"> <%=session.getAttribute("RateGroupUnRatedTime")%><%session.setAttribute("RateGroupUnRatedTime",null);%></div>
<% } %>

<% if(session.getAttribute("GroupsTimeOfDayUnRatedTime")!= null) { %>
<%    System.out.println("Unrated Time Period in ResultMessage.JSP -->" +session.getAttribute("GroupsTimeOfDayUnRatedTime")); %>
	<div id ="unRatedTimeSessionResponse" style="display: none;"> <%=session.getAttribute("GroupsTimeOfDayUnRatedTime")%><%session.setAttribute("GroupsTimeOfDayUnRatedTime",null);%></div>
<% } %>

<%}%>