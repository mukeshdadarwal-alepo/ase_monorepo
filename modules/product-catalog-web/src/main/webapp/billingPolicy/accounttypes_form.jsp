<jsp:directive.include file="../init.jsp"/>
<%@page import="com.alepo.se.crm.subscriber.model.Subscriber" %>
<%@page import="com.alepo.se.crm.subscriber.service.SubscriberLocalServiceUtil" %>

<%
    String recId = (String) request.getParameter("recId");
    String clone = (String) request.getParameter("CMD");
    BillingPolicy accountType = BillingPolicyLocalServiceUtil.createBillingPolicy(0L);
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
    actionURL.setParameter("mvcPath", "/ase/accounttypes9_1_view");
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
    request.setAttribute(BillingPolicy.class.getName(), accountType);
    String flag="";
	if(accountType.getBillingPolicyIndex()!=0){
		
		DynamicQuery queryToCheckWhetherItIsAssociatedWithUserOrNot = SubscriberLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("billingPolicyIndex").eq(accountType.getBillingPolicyIndex()));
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


<alepo-core:div class="card">
<form id="alepo-accounttypes-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" >
<h4 class="alepo-card-header generic-text-color"><alepo-core:message key="ACCOUNTING_LOG_ACCOUNT_TYPE"/></h4>
<alepo-core:div class="alepo-card-body">
	<alepo-core:div class="container">
		<alepo-core:div class="accordion" id="alepo-search-accordion">
			<alepo-core:div class="card">
				<alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseOne" aria-expanded="true">
					<a class="accordion-toggle generic-text-color" data-toggle="collapse" href="#collapseOne">
						<liferay-ui:message key="GENERAL"/>
					</a>
				</alepo-core:div>
				<alepo-core:div id="collapseOne" class="collapse show" data-parent="#alepo-search-accordion">
					<alepo-core:div class="card-body">
						<jsp:include page="accounttypes_general.jsp" />
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="card">
				<alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseTwo" aria-expanded="false">
					<a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" href="#collapseTwo">
						<liferay-ui:message key="PERIOD"/>
					</a>
				</alepo-core:div>
				<alepo-core:div id="collapseTwo" class="collapse" data-parent="#alepo-search-accordion">
					<alepo-core:div class="card-body">
						<jsp:include page="accounttypes_period.jsp" />
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>
</alepo-core:div>
<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
    	<%if(clone.equalsIgnoreCase("clone")){%>	
    	<button type="submit" id="clone-button" class="save-button" onclick="return clone();" dependson="save-button">
          <i class="fa-regular fa-copy btn-icon"></i> <alepo-core:message key="CLONE"/>
        </button>
		<%}else{%>
      	<button type="submit" id="save-button" onclick="return updateClick();" dependson="save-button">
          <i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key="SAVE"/>
        </button>
      	<%}%>
			<button type="reset" id="reset-button">
              <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET" />
            </button>
			<button type="button" class="cancel-button" onclick="location.href='<%=renderURL.toString()%>'">
              <i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL" />
            </button>
</alepo-core:div>
</form>
</alepo-core:div>

<script type="text/javascript">

jQuery(document).ready(function() {
	
	jQuery("#accordion").accordion( {
		header : 'h5',
		autoHeight : true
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
	 $('[name=_BillingPolicy_WAR_productcatalog_maxPaymentDebt]').val("99999999");
	 $('[name=_BillingPolicy_WAR_productcatalog_gracePeriodDays]').val("0");
	 $('[name=_BillingPolicy_WAR_productcatalog_billingThreshold]').val("0");
	 $('[name=_BillingPolicy_WAR_productcatalog_maxBalanceThenBill]').val("0");
	 $('[name=_BillingPolicy_WAR_productcatalog_isActive_checkBox]').attr("checked","checked");
	 $('[name=_BillingPolicy_WAR_productcatalog_isActive]').val("true");
	 $('[name=_BillingPolicy_WAR_productcatalog_isActive_checkBox]').attr("checked","checked");
	 $('#accountPeriodDaily').attr("checked","checked");
	 ShowBillingDate($("[name=cycleDuration]:checked"));
	 
}

</script>

