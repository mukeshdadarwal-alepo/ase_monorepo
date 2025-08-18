<jsp:directive.include file="../../init.jsp"/>

<!-- Include Tenant Country Configuration -->
<%@ include file="../../tenant-country-config.jsp" %>

<!-- Include Phone Formatter CSS and JavaScript -->
<link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/css/phone-formatter.css">
<script src="<%=request.getContextPath()%>/js/phone-formats-config.js"></script>
<script src="<%=request.getContextPath()%>/js/phone-formatter-generic.js"></script>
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
<alepo-core:div class="container-fluid">
	<alepo-core:div class="accordion" id="alepo-users-accordion">
		<alepo-core:div class="card" >
			<alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseOne" aria-expanded="true" id="personnel_details">     
					<a class="accordion-toggle generic-text-color" data-toggle="collapse" data-parent="#accordion" href="#collapseOne">
						<liferay-ui:message key="PERSONNEL_DETAILS" />
					</a>
			</alepo-core:div>
			<alepo-core:div id="collapseOne" class="collapse show" data-parent="#alepo-users-accordion">
				<alepo-core:div class="card-body">
					<alepo-core:div class="row">
						<alepo-core:div class="col-md-12 pb-2 taglib-search-iterator" >
							<%@ include file="contactInfo_includes/contact_personnel.jsp" %>
						</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="card" >
			<alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseTwo" aria-expanded="true" id="contact_address">     
					<a class="accordion-toggle generic-text-color" data-toggle="collapse" data-parent="#accordion" href="#collapseTwo">
						<liferay-ui:message key="ADDRESS_DETAILS" />
					</a>
			</alepo-core:div>
			<alepo-core:div id="collapseTwo" class="collapse show" data-parent="#alepo-users-accordion">
				<alepo-core:div class="card-body">
					<alepo-core:div class="row">
						<alepo-core:div class="col-md-12 pb-2 taglib-search-iterator">
 							<%@ include file="contactInfo_includes/contact_address.jsp" %> 
						</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="card" >
			<alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseThree" aria-expanded="true" id="contact_details">     
					<a class="accordion-toggle generic-text-color" data-toggle="collapse" data-parent="#accordion" href="#collapseThree">
						<liferay-ui:message key="CONTACT_DETAILS" />
					</a>
			</alepo-core:div>
			<alepo-core:div id="collapseThree" class="collapse show" data-parent="#alepo-users-accordion">
				<alepo-core:div class="card-body">
					<alepo-core:div class="row">
						<alepo-core:div class="col-md-12 pb-2 taglib-search-iterator">
 							<%@ include file="contactInfo_includes/contact_details.jsp" %> 
						</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="card" >
			<alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseFour" aria-expanded="true" id="additional_user_detail">     
					<a class="accordion-toggle generic-text-color" data-toggle="collapse" data-parent="#accordion" href="#collapseFour">
						<liferay-ui:message key="ADDITIONAL_USERS_INFORMATION" />
					</a>
			</alepo-core:div>
			<alepo-core:div id="collapseFour" class="collapse show" data-parent="#alepo-users-accordion">
				<alepo-core:div class="card-body">
					<alepo-core:div class="row">
						<alepo-core:div class="col-md-12 pb-2 taglib-search-iterator">
 							<%@ include file="contactInfo_includes/contact_custom_users.jsp" %> 
						</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
		<alepo-core:div class="card" >
			<alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseFive" aria-expanded="true" id="additional_detail">     
					<a class="accordion-toggle generic-text-color" data-toggle="collapse" data-parent="#accordion" href="#collapseFive">
						<liferay-ui:message key="ADDITIONAL_INFORMATION" />
					</a>
			</alepo-core:div>
			<alepo-core:div id="collapseFive" class="collapse show" data-parent="#alepo-users-accordion">
				<alepo-core:div class="card-body">
					<alepo-core:div class="row">
						<alepo-core:div class="col-md-12 pb-2 taglib-search-iterator" >
 							<%@ include file="contactInfo_includes/contact_customFields.jsp" %> 
						</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>
</alepo-core:div>