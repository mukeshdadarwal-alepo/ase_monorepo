<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.Subscriber"/>
<jsp:directive.page import="com.alepo.product.ase.service.PlanLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.Plan"/>
<jsp:directive.page import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil"/>
<jsp:directive.page import="org.apache.axis.utils.StringUtils"/>
<jsp:directive.page import="com.alepo.product.ase.model.impl.BillingPolicyImpl"/>
<jsp:directive.page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.BillingPolicy"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.include file="../init.jsp"/>

<%
	Log logger=LogFactoryUtil.getLog("accounttypes_form.jsp");
    String recId = (String) request.getParameter("recId");
    String clone = (String) request.getParameter("CMD");
    BillingPolicy accountType = new BillingPolicyImpl();
    accountType.setBillingPolicyIndex(0L);
    boolean newAccountType = true;
    if (!StringUtils.isEmpty(recId))
    {
        try
        {
            accountType = BillingPolicyLocalServiceUtil.getBillingPolicy(Long.parseLong(recId));
            request.setAttribute(BillingPolicy.class.getName(), accountType);
            request.setAttribute("accountType", accountType);
            newAccountType = false;
        }
        catch (Exception e)
        {
            recId = "";
        }
    }
    actionURL.setParameter("struts_action", "/ase/accounttypes9_1_view");
    logger.info("newAccountType : " + newAccountType);
    if (newAccountType)
    {
        accountType.setIsActive(true);
        accountType.setMaxPaymentDebt(99999999);
        accountType.setCycleDuration(1);
        accountType.setCycleDate(-1);
        accountType.setBillOnAnniversary(false);
        accountType.setCyclesBeforeInvoicing(1);
        accountType.setNewAccountIndex(0);
        actionURL.setParameter("CMD", "addBillingPolicy");
    }
    else
    {
        
        actionURL.setParameter("CMD", "updateBillingPolicy");
    }
    actionURL.setParameter("ENTITY", BillingPolicy.class.getName());
    logger.info("############################## accountType : " + accountType);
    request.setAttribute(BillingPolicy.class.getName(), accountType);
    String flag="";
	if(accountType.getBillingPolicyIndex().intValue()!=0){
		
		DynamicQuery queryToCheckWhetherItIsAssociatedWithUserOrNot = DynamicQueryFactoryUtil
				.forClass(Subscriber.class).add(PropertyFactoryUtil.forName("billingPolicyIndex").eq(accountType.getBillingPolicyIndex()));
		List<Subscriber> associateUsersListWithThisBilling = (List) SubscriberLocalServiceUtil
				.dynamicQuery(queryToCheckWhetherItIsAssociatedWithUserOrNot);
		if (associateUsersListWithThisBilling.size() != 0) {
			flag = "true";
		} else {
			flag = "false";
		}

	}
	request.setAttribute("flag", flag);
	
	
%>

<div id="accordion">
<form id="alepo-accounttypes-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" >
    	<h5 class="portlet-msg-accordian" ><a href="#"><liferay-ui:message key="GENERAL"/>	</a></h5>
    	<div class="ui-accordion ui-accordion-content ui-widget-content" ><jsp:include page="accounttypes_general.jsp" /></div>
    	<h5 class="portlet-msg-accordian" ><a href="#"><liferay-ui:message key="PERIOD"/></a></h5>
    	<div class="ui-accordion ui-accordion-content ui-widget-content" ><jsp:include page="accounttypes_period.jsp" /></div>
    	<div class="actions">
    	<%if(clone.equalsIgnoreCase("clone")){%>	
    	<alepo-core:submit id="clone-button" class="save-button" languageKey="CLONE" onclick="return clone();" dependson="save-button"/>
		<%}else{%>
      	<alepo-core:submit id="save-button"  languageKey="SAVE" onclick="return updateClick();" dependson="save-button"/>
      	<%}%>
			<input id="reset-button" type="reset" value="<liferay-ui:message key="RESET" />">
			<input class="cancel-button" type="button" value="<liferay-ui:message key="CANCEL" />" onclick="location.href='<%=renderURL.toString()%>'">
		</div>	
</form>


<script type="text/javascript">

jQuery(document).ready(function() {
	
	jQuery("#accordion").accordion( {
		header : 'h5',
		autoHeight : false
	});
	$(".selector").accordion( {
		icons : {
			'header' : 'ui-icon-plus',
			'headerSelected' : 'ui-icon-minus'
		}
	});
	$('.portlet-msg-accordian .head').click(function() {
		$(this).next().toggle('slow');
		return false;
	}).next().hide();
	
	if(<%=newAccountType%>){
		$('#save-button').val('<liferay-ui:message key="SAVE"/>');
	}else{
		$('#save-button').val('<liferay-ui:message key="UPDATE"/>');
	}
	$('input[type=checkbox]').click(function(){
		if($(this).attr('id')!='rejectedPaymentActionCheck'){
			$('input[name='+$(this).attr('id')+']').val($(this).attr('checked'));
		}
	 });
	$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	$('#prePayTime').blur(function(){
		$('input[name=prePayTime]').val($(this).val()*3600);
	});
	
	makeAjaxSubmit('alepo-accounttypes-fm', <%=newAccountType%>, true);
	
});

	function updateClick(){
			if (document.getElementById("billingActionId").value < 2){
				document.getElementById("newAccountIndexId").disabled=false;
				document.getElementById("newAccountIndexId").value=0;
			}

			var selectedAccountPeriod=$('input[name=<portlet:namespace/>cycleDuration]:checked').val();
			if(selectedAccountPeriod==2)
			{
				var billDateWeeklyId=$('#billDateWeeklyId option:selected').val();
			}
			if(selectedAccountPeriod==3)
			{
				var billDateMonthlyId=$('#billDateMonthlyId option:selected').val();
			}
			if($('#<portlet:namespace/>startOnFirstConnect').attr('checked') && $('#<portlet:namespace/>billInAdvance').attr('checked') && (selectedAccountPeriod==2 || selectedAccountPeriod==3))
			{	
				if(billDateMonthlyId!=0 && billDateWeeklyId!=0)
					{
						alert('Can not set Account Type to Bill In Advance , Start On First Connect and on particular date/day, please disable one of these options and try again');
						return false;
					}
			}
		   	/*var accountNumPeriods=$('#checkForCyclesBeforeInvoicing').val();
			if(accountNumPeriods==0){
		  	    $('#checkForCyclesBeforeInvoicing').focus();
				$('.checkForAccountNum').remove();
				$('#checkForCyclesBeforeInvoicing').after("<lable class='error checkForAccountNum'><font color='red'>can not be equal to zero</font> </label>");
		  		return false;
			 }*/
		}

	
function clone(){
	var cloneUrl='<%=actionURL%>';
	cloneUrl=cloneUrl.replace("updateBillingPolicy","cloneBillingPolicy");
	$("#alepo-accounttypes-fm").attr("action", cloneUrl);
	return true; 
}

function onSuccessExecute(data){
	 // resting to defualt value after add and reset
 if (<%=newAccountType%>)
 {	
	setDefualtValue();
 }
}
function setDefualtValue(){
  	
	document.getElementById("newAccountIndexId").disabled=true;
	document.getElementById("newAccountIndexId").value=0;
	 $('#checkForCyclesBeforeInvoicing').val("1");
	 $('[name=_BillingPolicy_WAR_productcatalog5231_maxPaymentDebt]').val("99999999");
	 $('[name=_BillingPolicy_WAR_productcatalog5231_gracePeriodDays]').val("0");
	 $('[name=_BillingPolicy_WAR_productcatalog5231_billingThreshold]').val("0");
	 $('[name=_BillingPolicy_WAR_productcatalog5231_maxBalanceThenBill]').val("0");
	 $('[name=_BillingPolicy_WAR_productcatalog5231_isActive_checkBox]').attr("checked","checked");
	 $('[name=_BillingPolicy_WAR_productcatalog5231_isActive]').val("true");
	 $('[name=_BillingPolicy_WAR_productcatalog5231_isActive_checkBox]').attr("checked","checked");
	 $('#accountPeriodDaily').attr("checked","checked");
	 ShowBillingDate($("[name=cycleDuration]:checked"));
	 
}

</script>
</div>