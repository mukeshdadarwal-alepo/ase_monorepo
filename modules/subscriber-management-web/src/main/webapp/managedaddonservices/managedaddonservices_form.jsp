
<%@ include file="../init.jsp" %>
<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>
<%@page import="com.alepo.se.workflow.constants.Operations"%>

<%
    Log logger = LogFactoryUtil.getLog("managedaddonservices_form_jsp");
    PortletURL updateURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    updateURL.setParameter("CMD", "updateSubscriberService");
    String serviceName = request.getParameter("Name");
    String serviceOptionName = request.getParameter("OptionName");
    String userIndex = (String) request.getParameter("userIndex");
    String serviceTransactionIndex =  request.getParameter("serviceTransactionIndex");
    boolean isAlreadyScheduled = ParamUtil.getBoolean(request, "isAlreadyScheduled");
    String cancellationDate = ParamUtil.getString(request, "cancellationDate");
    System.out.println("userIndex : " + userIndex);
    String userIdd = (String) request.getParameter("subscriberId");
    String expiredServiceCall =  (String) request.getParameter("expiredServiceCall");
    System.out.println("userIdd : " + userIdd);
    Services service=ServicesLocalServiceUtil.getServices(serviceName);
    //getting all the services of user
    //logger.info("------------usersservices.jsp-------------");
    Map<String, Object> responseMap = new HashMap<String, Object>();
    Set<String> serviceSet = new HashSet<String>();
    int tempCount = 1;
    Map<String, String>[] rowMap = new Map[0];
    DelegateContext context = new DelegateContext();
	if(StringUtils.isNotEmpty(expiredServiceCall))
	{
		context.setOperationCode("getUsersExpiredServices");
	}
	else
	{
    context.setOperationCode(Operations.GET_USERS_SERVICES);
	}
    context.setValue("subscriberId", userIdd);
    DelegateResponse delegateResponse = DelegateHandler.getInstance().process(context);
    if (delegateResponse.getStatusCode() == 0)
    {
        if (delegateResponse.getKeyparamMap().size() != 0)
        {
            responseMap = delegateResponse.getKeyparamMap();
            if (responseMap.containsKey("rowMap"))
            {
                rowMap = (Map<String, String>[]) responseMap.get("rowMap");
                logger.debug("rowmap size---" + rowMap.length);
            }
        }
    }
    
    String inv="inventoryrepository_WAR_inventorymanagement";
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, inv);
	
	PortletURL url = PortletURLFactoryUtil.create(request, inv, plidVal, PortletRequest.RENDER_PHASE);
	url.setParameter("mvcPath", "/inventoryrepository/inventory_popup.jsp");
	url.setParameter("CMD", "popup");
    url.setParameter("subscriberIndex", ""+userIndex);
	url.setWindowState(LiferayWindowState.POP_UP);
	url.setParameter("counter", "");
	int counter = 0;
	boolean callingJSPFlag=false;

    PortletURL esimURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    esimURL.setWindowState(LiferayWindowState.POP_UP);
    esimURL.setParameter("mvcPath", "/managedaddonservices/esimswitchservice.jsp");
    esimURL.setParameter("userId", userIdd);
%>

<script type="text/javascript">

    jQuery(document).ready(function() {
        makeAjaxSubmit('alepo-manageservice-fm', false, true,false,false,false,false,true);
    });

    function onSuccessExecute(data){
        loadLeftTreePane();
        <%if(service.isExternalActivationRequired()){%>
            $('.response').remove();
            $('#alepo-manageservice-fm').parent('<fieldset>').before('<span class="response portlet-msg-success"> <liferay-ui:message key="EXTERNAL_ORDER_MESSAGE"/></span>');
        <%}%>
        $('#savebutton').hide();
        $('#reload-account-summary').click();
        parent.oTableManageAddonServices.draw(true);
        parent.oTableAddonServices.draw(true);
    }

    function onErrorExecute(data)
    {
        if (data.statusCode == 900100206){

            modalPopup('<liferay-ui:message key="ESIM_SWITCH_SERVICES"/>', '<%=esimURL%>','500','310','esimPopup');
        }
        else{
            showErrorAlert('', data.statusText);
        }
    }

    function forceCancellationOfEsimService()
    {
        var actionForm = document.getElementById('alepo-manageservice-fm');
        actionForm.action = actionForm.action + '&forceCancellationOfEsimService=true';
        document.getElementById('savebutton').click();
    }
</script>
<style type="text/css">		
@import "<%=ctxPath%>/css/css_wizard/smart_wizard.css";
</style>

<% if (isAlreadyScheduled) { %>
        <div class="note-message">
        	<label>
        		<%=LanguageUtil.format(Locale.getDefault(), "SERVICE_UPDATE_WITH_PENDING_EOP_CANCELLATION", cancellationDate) %>
    		</label>
        </div>
        <br/>
        <br/>
<% } %>

<div class="container-fluid">
<form id="alepo-manageservice-fm" name="<portlet:namespace/>mangeservice-fm" action="<%=updateURL%>" method="POST">
	
	<%@ include file="addonservices_content.jsp"%>
	<div class="actions alepo-card-footer pt-2 mr-0 pr-0">
		<button type="submit" id="savebutton" class="save-button"><i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="UPDATE"/>
        </button>
        <button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
        </button>
	</div>
</form>
</div>