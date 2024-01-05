
<%@page import="org.apache.axis.utils.StringUtils"%>

<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>

<%@page import="com.alepo.product.ase.delegate.constants.IxfBusinessDelegateConstants"%>
<%@page import="com.alepo.product.ase.service.AutoRegAccountsLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.CreditCardTypesLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.PaymentMethodsLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.UserDetailsLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.AffiliatesLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.UsersLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.common.utils.AseInfoLogger"%>
<%@page import="com.alepo.product.ase.common.utils.CommonUtils"%>
<%@page import="com.alepo.product.ase.model.AutoRegAccounts"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.product.ase.model.CreditCardTypes"%>
<%@page import="com.alepo.product.ase.model.PaymentMethods"%>
<%@page import="com.alepo.product.ase.model.UserDetails"%>
<%@page import="com.alepo.product.ase.model.Affiliates"%>
<%@page import="com.alepo.product.ase.model.Users"%>

<%@include file="../resultMessage.jsp" %>
<%@include file="../init.jsp" %>

<%
	final Log logger = AseInfoLogger.getLogger();
		
	PortletURL renderURL2 = renderResponse.createRenderURL();
	
	Affiliates record2=null;
	PortletURL actionURLajx = renderResponse.createActionURL();
	actionURLajx.setWindowState(LiferayWindowState.EXCLUSIVE);
	actionURLajx.setParameter("struts_action", "/ase/customerdetails_action");
	actionURLajx.setParameter("CMD", "ajaxAction");
	actionURLajx.setParameter("CMDActual", "form");
	
	actionURL.setParameter("struts_action", "/ase/customerdetails_action");
	actionURL.setParameter("CMD", "process");
		
	String message = "";
	boolean visible = false;
	boolean messageValidation = true;
	
	if(session.getAttribute("valid") != null) 
	{
		visible = true;
		messageValidation = new Boolean(String.valueOf(session.getAttribute("valid")));
		message = (String) session.getAttribute("message");
	}
	else 
	{
		visible = false;
	}		
	
	PortletURL cancelURL = renderResponse.createRenderURL();
	cancelURL.setParameter("struts_action", "/ase/customerdetails_view");
	
	
	String pName = "customerview_WAR_ase5231";
	
	long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_ase5231");
	PortletURL pUsersURL = new PortletURLImpl(request, pName, plidVal, PortletRequest.RENDER_PHASE);
	pUsersURL.setWindowState(WindowState.NORMAL);
	pUsersURL.setParameter("struts_action", "/ase/customerview_action");
	pUsersURL.setParameter("CMD", "view");
	
	String currentTime=String.valueOf(System.currentTimeMillis());
	
	if(request.getParameter("mbrParentIndex") != null) 
	{
		request.setAttribute("mbrParentIndex",request.getParameter("mbrParentIndex"));
	} 

	if(visible) 
	{
		if(messageValidation) 
		{
%>
			<div class="portlet-msg-success"><%=message %></div>
	<% 	} else { %>
			<div class="portlet-msg-error"><%=message %></div>
<% 		} 
		visible = false;
		session.setAttribute("valid",null);
		session.setAttribute("message",null);
	} %>

<script type="text/javascript" src="<%=ctxPath %>/html/customerdetails/customerdetails_form_includes/form.js"></script>


<script type="text/javascript">
	var productMap = new Object();
<%
	String productMode="prepaid";
	List<AutoRegAccounts> productList = AutoRegAccountsLocalServiceUtil.getAutoRegAccountses(0, AutoRegAccountsLocalServiceUtil.getAutoRegAccountsesCount());
	
	if(productList != null) 
	{
		for (AutoRegAccounts product : productList)
		{
		    AccountTypes accountTypes = null;
			try {		    
		    	accountTypes = AccountTypesLocalServiceUtil.getAccountTypes((long) product.getAccountIndex());
			}
			catch(Exception e) 
			{
			    logger.debug(" No AccountTypes exists with the primary key : "+product.getAccountIndex());
			    logger.error(e);
			}
		    if(accountTypes != null) 
		    {
				if (accountTypes.getIsPrepaid())
				{
				   productMode = "prepaid";
				}else{
					productMode = "postpaid";
				}
%>
				productMap['<%=product.getAutoRegAccountIndex()%>'] = '<%=productMode%>';
<%			}
		}
	}
		%>

	function valform(productIndex)
	{
		var prepaidMap = new Object();
		var postpaidMap = new Object();
	<%
		String prepaidfields=ConfUtil.getInstance().getKeyValue("ProductConfig", "mandatory.prepaid", "");
		if(!StringUtils.isEmpty(prepaidfields))
		{
			for(String str:prepaidfields.split(",")) 
			{
		%>
				prepaidMap['<%=str%>']='<%=str%>';
		<%
			}
		}
		String postpaidfields=ConfUtil.getInstance().getKeyValue("ProductConfig", "mandatory.postpaid", "");
		if(!StringUtils.isEmpty(postpaidfields))
		{
			for(String str:postpaidfields.split(","))
			{
		%>
				postpaidMap['<%=str%>']='<%=str%>';
		<%
			}
		}
	%>
		if($("select[name=<portlet:namespace/>productIndex]").val() != null)
		{
			if(productMap[productIndex] == 'postpaid')
			{
				for (x in postpaidMap)
				{
					var text=$("[for="+x+"]").html();
					if(!$("[name=<portlet:namespace/>"+x+"]").hasClass("required"))
					{
						$("[for="+x+"]").html(text+'<font color="red">*</font>');
						$("[name=<portlet:namespace/>"+x+"]").addClass("required");
					}
				}
				for (x in prepaidMap)
				{
					var text=$("[for="+x+"]").html().replace('<font color="red">*</font>','');
					$("[for="+x+"]").html(text);
					$("[name=<portlet:namespace/>"+x+"]").removeClass("required");
				}
			}
			else
			{
				for (x in prepaidMap)
				{
					var text=$("[for="+x+"]").html();
					if(!$("[name=<portlet:namespace/>"+x+"]").hasClass("required"))
					{
						$("[for="+x+"]").html(text+'<font color="red">*</font>');
						$("[name=<portlet:namespace/>"+x+"]").addClass("required");
					}
				}
				for (x in postpaidMap)
				{
					var text=$("[for="+x+"]").html().replace('<font color="red">*</font>','');
					$("[for="+x+"]").html(text);
					$("[name=<portlet:namespace/>"+x+"]").removeClass("required");
				}
			}
		}
	}
	
	function back()
	{
		oldURL = document.referrer;
		window.location=oldURL;
	}

	function chkvalidations(formId) 
	{
		if(chkPWD())
		{
				return true;
		}
		else
		{
			return false;
		}
	}

	jQuery(document).ready(function() {
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
		$('#reset-button').click(function(){
			$('#ServiceViewer').html("Please select a product!!!");
		});
	
		
		jQuery("#accordion").accordion( {
			header : 'h5',
			autoHeight : false
		});	
		
		
		makeAjaxSubmit('alepo-customerdetails-fm', true, true);
	});
	
	function onSuccessExecute(data)
	{
		if(data.hotlineStatus == '9')
		{
			$('.response').removeClass('portlet-msg-success');
			$('.response').addClass('portlet-msg-alert');
			$('.response').text('Billing Failed. ' + $('.response').text() + ". User Marked Inactive");
		}
		else if(data.hotlineStatus =='8')
		{
			$('.response').removeClass('portlet-msg-success');
			$('.response').addClass('portlet-msg-alert');
			$('.response').text('Provisioning Failed. ' + $('.response').text() + ". User Marked Inactive");
		}
		
		var url = '<%=pUsersURL%>' + 
		'&userIndex=' +  data.userIndex + 
		'&_' + '<%=pName%>' + 
		'_recId=' + data.userIndex + 
		'&userId=' + data.userId + 
		'&refreshTime=<%=currentTime%>';
		$('#userIdLink').attr('href',url);
		$("select[name=<portlet:namespace/>productIndex]").val("");
		$('#ServiceViewer').html("Please select a product!!!");	
		$('#forcePassword').attr("checked","checked");
	}

</script>

<div id="accordion">
	<form id="alepo-customerdetails-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
	<%	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null) {	%>
			<input type="hidden" id="affiliateIndex" name="affiliateIndex" value="<%=session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX)%>"/>
	<%	} %>
	<!--[if IE]>
	<span ><a href="#" style="float:right"  onclick="window.history.back()"/><b>Back</b></a></span>
	<![endif]-->
	
	<!--[if !IE]> -->
		<span ><a href="#" style="float:right"  onclick="back()"/><b>Back</b></a></span>
	<!-- <![endif]-->
	
	<% 	if(isShowable("customerDetails")) { %>
			<h5 class="portlet-msg-accordian"><a href="#"><liferay-ui:message key="CUSTOMER_DETAILS"/>	</a></h5>
			<div class="ui-accordion ui-accordion-content ui-widget-content"><jsp:include page="/html/customerdetails/registrationDetails_form.jsp"/></div>    	
	<%	} %>
	<%	if(isShowable("additionalDetails")) { %>
			<h5 class="portlet-msg-accordian"><a href="#"><liferay-ui:message key="ADDITIONAL_DETAILS"/></a></h5>
			<div class="ui-accordion ui-accordion-content ui-widget-content"><jsp:include page="/html/customerdetails/customerdetails_form_includes/additional_details.jsp"/></div>       	
	<%	} %>
	<%	if(isShowable("VIEWPAYMENTDETAILS")) { %>
			<h5 class="portlet-msg-accordian"><a href="#"><liferay-ui:message key="PAYMENT_DETAILS"/></a></h5>
			<div class="ui-accordion ui-accordion-content ui-widget-content"><jsp:include page="/html/customerdetails/paymentDetails_form.jsp"/></div>    	
	<%	} %>
			<br/><br/>
	<!--[if IE]>
	<span ><a href="#" style="float:right"  onclick="window.history.back()"/><b>Back</b></a></span>
	<![endif]-->
	
	<!--[if !IE]> -->
		<span ><a href="#" style="float:right"  onclick="back()"/><b>Back</b></a></span>
	<!-- <![endif]-->
		<div class="actions">
		<%	if(isShowable("saveButton")) { %>
				<input id="save-button" type="submit" value="<liferay-ui:message key="SAVE" />" onClick="return chkvalidations('alepo-customerdetails-fm');"> 
		<%	} %>
			<input id="reset-button" type="reset" value="<liferay-ui:message key="RESET" />">
			<input id="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />"	onClick="location.href='<%=cancelURL.toString()%>'">
		</div>
		<br/>
		<br/>
	</form>
</div>

<style type="text/css">
	select {
	    min-width: 130px;
	    max-width: 200px;
	}
	
	#ServiceViewer table th,#ServiceViewer table td{
		padding:4px;	
	}
	
	#ServiceViewer table tr.header{
		font-weight:bold;
		background:#eee;
		border:#999 1px solid; 
	}
	
	#ServiceViewer table tr.header td,#ServiceViewer table tr.header th{
		padding:6px;
	}
	
	#ServiceViewer table{
		border:#999 1px solid;
	}
</style>