
<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>
<jsp:directive.page import="com.alepo.product.ase.model.BillingPolicy"/>
<jsp:directive.page import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"/>
<jsp:directive.include file="../../init.jsp"/>

<script type="text/javascript" src="/wintersky-theme/javascript/ase/onload.js?t=<%=request.getSession().getCreationTime()%>"></script>

<%	
	String recId = (String) request.getParameter("recId");
	Subscriber	subscriberOj = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));
	SubscriberDetail	subscriberDetailOj = SubscriberDetailLocalServiceUtil.getSubscriberDetail(Long.parseLong(recId));
	long accountIndex=subscriberOj.getBillingPolicyIndex();
	BillingPolicy billingPolicy = BillingPolicyLocalServiceUtil.getBillingPolicy(accountIndex);
	String productMode="prepaid";
	if (billingPolicy.getIsPrepaid())
    {
       productMode="prepaid";
    }else{
    	productMode="postpaid";
    }
	request.setAttribute("subscriberOj", subscriberOj);
	request.setAttribute("subscriberDetailOj",subscriberDetailOj);
%>
<script type="text/javascript">
	$(document).ready(function() {	
	var prepaidMap = new Object();
	var postpaidMap = new Object();
	<%
	String prepaidfields=ConfUtil.getInstance().getKeyValue("ProductConfig", "mandatory.prepaid", "");
	if(!StringUtils.isEmpty(prepaidfields)){
	for(String str:prepaidfields.split(",")){
	%>
	prepaidMap['<%=str.trim()%>']='<%=str.trim()%>';
	<%
	}}
	String postpaidfields=ConfUtil.getInstance().getKeyValue("ProductConfig", "mandatory.postpaid", "");
	if(!StringUtils.isEmpty(postpaidfields)){
	for(String str:postpaidfields.split(",")){
	%>
	postpaidMap['<%=str.trim()%>']='<%=str.trim()%>';
	<%
	}}
	%>
	if('<%=productMode%>'=='postpaid'){
		for (x in postpaidMap){
			var text=$("[for="+x+"]").html();
			if(!$("[name=<portlet:namespace/>"+x+"]").hasClass("required") ||
					!$("[name="+x+"]").hasClass("required")){
				$("[for="+x+"]").html(text+'<font color="red">*</font>');
				$("[name=<portlet:namespace/>"+x+"]").addClass("required");
				$("[name="+x+"]").addClass("required");
			}
		}
	}else{
		for (x in prepaidMap){
			var text=$("[for="+x+"]").html();
			if(!$("[name=<portlet:namespace/>"+x+"]").hasClass("required") ||
					$("[name="+x+"]").addClass("required")){
				$("[for="+x+"]").html(text+'<font color="red">*</font>');
				$("[name=<portlet:namespace/>"+x+"]").addClass("required");
				$("[name="+x+"]").addClass("required");
			}
		}
	}
});
</script>

	<%@ include file="contactInfo_includes/contact_personnel.jsp" %>
	<%@ include file="contactInfo_includes/contact_address.jsp" %>
	<%@ include file="contactInfo_includes/contact_details.jsp" %>
	<%@ include file="contactInfo_includes/contact_custom_users.jsp" %>
	<%@ include file="contactInfo_includes/contact_customFields.jsp" %>
