




























<%@include file="../resultMessage.jsp" %>
<%@include file="../init.jsp" %>

<%
	final Log logger = AseInfoLogger.getLogger();
		
	PortletURL renderURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	
	Affiliates record2=null;
	PortletURL actionURLajx = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	actionURLajx.setWindowState(LiferayWindowState.POP_UP);
	actionURLajx.setParameter("mvcPath", "/subscriberdetails/customerdetails_form.jsp");
	actionURLajx.setParameter("CMD", "ajaxAction");
	actionURLajx.setParameter("CMDActual", "form");
	
	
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
	
	PortletURL cancelURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	cancelURL.setParameter("mvcPath", "/ase/customerdetails_view");
	
	
	String pName = "customerview_WAR_ase";
	
	long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"customerview_WAR_ase");
	PortletURL pUsersURL = new PortletURLImpl(request, pName, plidVal, PortletRequest.RENDER_PHASE);
	pUsersURL.setWindowState(WindowState.NORMAL);
	setParameter("mvcPath", "/360customerview/view.jsp");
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

<script type="text/javascript" src="<%=ctxPath %>/customerdetails/customerdetails_form_includes/form.js"></script>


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
		<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER)%>"/>
	<%	if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null) {	%>
			<input type="hidden" id="affiliateIndex" name="affiliateIndex" value="<%=sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX)%>"/>
	<%	} %>
	<!--[if IE]>
	<span ><a href="#" style="float:right"  onclick="window.history.back()"/><b>Back</b></a></span>
	<![endif]-->
	
	<!--[if !IE]> -->
		<span ><a href="#" style="float:right"  onclick="back()"/><b>Back</b></a></span>
	<!-- <![endif]-->
	
	<% 	if(isShowable("customerDetails")) { %>
			<h5 class="portlet-msg-accordian"><a href="#"><liferay-ui:message key="CUSTOMER_DETAILS"/>	</a></h5>
			<div class="ui-accordion ui-accordion-content ui-widget-content"><jsp:include page="/customerdetails/registrationDetails_form.jsp"/></div>    	
	<%	} %>
	<%	if(isShowable("additionalDetails")) { %>
			<h5 class="portlet-msg-accordian"><a href="#"><liferay-ui:message key="ADDITIONAL_DETAILS"/></a></h5>
			<div class="ui-accordion ui-accordion-content ui-widget-content"><jsp:include page="/customerdetails/customerdetails_form_includes/additional_details.jsp"/></div>       	
	<%	} %>
	<%	if(isShowable("VIEWPAYMENTDETAILS")) { %>
			<h5 class="portlet-msg-accordian"><a href="#"><liferay-ui:message key="PAYMENT_DETAILS"/></a></h5>
			<div class="ui-accordion ui-accordion-content ui-widget-content"><jsp:include page="/customerdetails/paymentDetails_form.jsp"/></div>    	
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
			<button id="save-button" type="submit" onclick="return chkvalidations('alepo-customerdetails-fm');">
				<i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="SAVE" />
			</button>			
		<%	} %>
		<button id="reset-button" type="reset">
			<i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
		</button>
		
		<button id="cancel-button" type="button" onclick="location.href='<%=cancelURL.toString()%>'">
			<i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL" />
		</button>
		
		</div>
		<br/>
		<br/>
	</form>
</div>

