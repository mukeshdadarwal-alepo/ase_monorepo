<%@page import="com.alepo.product.ase.service.AffiliatesLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@ include file="../../init.jsp"%>

<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<jsp:directive.page import="com.alepo.utils.SqlQueriesUtil" />


<%@page import="org.apache.commons.lang.StringUtils"%><script type="text/javascript">
<%

	String customerHierarchyControlValue = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc","CustomerHierarchyControl");
 
    Log logger = LogFactoryUtil.getLog("user_popup.jsp");
    boolean enableParentQuery = GetterUtil.getBoolean(request.getParameter("ENABLE_MBQ_QUERY"), true);
    boolean isQuickPayment = GetterUtil.getBoolean(request.getParameter("isQuickPayment"), false);
    String affiliateName = "";
    Long affiliateIndex = 0L;
    boolean isViewEnabled = GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("ViewAllSubscriber", "ViewAllSubscriber", "Message.properties"));
    if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null && !isViewEnabled)
    {
        affiliateIndex = (Long) session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);
        affiliateName = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex).getAffiliateName();
        logger.info("affiliate index and affiliate name is == " + affiliateIndex + "--"+ affiliateName );
    }
    
    logger.info("isQuickPayment : "+isQuickPayment);
%>
    function returnJavascript( userIndex, userName, paymentresponsible)
    {
        jQuery("#index").val(userIndex);
        jQuery("#name").val(userName);
		if(paymentresponsible==0 && <%=customerHierarchyControlValue%> == "1") {
			jQuery("#payRes").attr('checked', true);
			jQuery("#payRes").attr('disabled', true);
			jQuery("#paymentResponsible").val('true');
		} else {
			jQuery("#payRes").attr('checked', false);
			jQuery("#payRes").attr('disabled', false);
			jQuery("#paymentResponsible").val('false');
		}
        $('.cancel-button-userpopu').click();
        setUser(userIndex , userName );
    }

 

    var oTableCustomerDetails;
    jQuery(document).ready(function() {
        TableToolsInit.sSwfPath = swfPath;
        TableToolsInit.oFeatures.bPrint = false;
        TableToolsInit.oFeatures.bCopy = false;
        TableToolsInit.oFeatures.bXls = false;
        TableToolsInit.oFeatures.bCsv = false;
        oTableCustomerDetails = jQuery('#alepo-customerdetails-table').dataTable({
            "bProcessing": true,
            "bServerSide": true,
            "sAjaxSource": serverProcessingPath,
            "fnServerData": function ( sSource, aoData, fnCallback ) {
                var searches = getSearchCriteria('tt-searchCustomerDetails');
                aoData.push( 
                        { "name": "processorType", "value": '<%=SQLTableAjaxProcessor.class.getName()%>' },
                        <%if (enableParentQuery && (customerHierarchyControlValue.equals("0") || customerHierarchyControlValue.equals("1"))){%>
                            { "name": "queryId",            "value": "customerMbr0_1.query"},
                        <%}%>
                      
                        <%if (enableParentQuery && customerHierarchyControlValue.equals("2")){%>
                            { "name": "queryId",            "value": "customerMbr2.query"},
                        <%}else{%>
                            { "name": "queryId",            "value": "customerTroubleTicekt.query"},
                        <%}%>
						
                        <%if(!isQuickPayment) if(!StringUtils.isEmpty(affiliateName)) { %>
                        { "name" : "appFilter","value": 'table.userDetails.affiliateindex:'  + '<%=affiliateIndex%>' },                                    
                        <%}%>
                        { "name": "searchColumns",         "value": searches['SEARCH_COLUMNS']},
                        { "name": "searchValues",         "value": searches['SEARCH_VALUES']},
                        { "name": "searchConditions",     "value": searches['SEARCH_CONDITIONS']}
                        );
                jQuery.getJSON( sSource, aoData, function (json) {
                    fnCallback(json)
                } );
            },
            "sPaginationType": "full_numbers",
            "sDom": 'lCTrRtip',
            "bAutoWidth": false,
            "aaSorting": [[ 1, "asc" ]],
            "aoColumnDefs": [
                                {"sName" : "table.users.userIndex", "bVisible": false, "bSortable": false,  "aTargets": [0]},
                                {"sName" : "table.users.userId", "bVisible": true, "bSortable": true,  "aTargets": [1],
                                    "fnRender": function ( oObj ) {
                                        return "<a href=\"#\" onclick=\"returnJavascript(\'"+ oObj.aData[0] + "\',\'" + oObj.aData[1] + "\',\'" + oObj.aData[6] +"\');\">" + oObj.aData[1] + "</a>";
                                    }
                                },
                                {"sName" : "table.userDetails.firstName", "bVisible": false, "bSortable": false ,"aTargets": [2]},
                                {"sName" : "table.userDetails.lastName", "bVisible": false, "bSortable": false,  "aTargets": [3]},
                                
                                {"sName" : "table.userDetails.email", "bVisible": false, "bSortable": false,  "aTargets": [4]},
                                
                                {"sName" : "completeName", "bVisible": true, "bSortable": false,  "aTargets": [5],
                                    "fnRender": function ( oObj ) {
                                    return  oObj.aData[2] + " " + oObj.aData[3];
                                    }
                                },
								{"sName" : "table.userDetails.paymentresponsible", "bVisible": false, "bSortable": false,  "aTargets": [6]}
                             ]
        });
    });
</script>
<fieldset>
    <legend>Search</legend>
    <jsp:include page="/html/360customerview/accountsummary/userpopupsearch.jsp" />
</fieldset>
<form id="alepo-customerdetails-list"  name="<portlet:namespace/>fm" action="<%=actionURL%>"
    method="post">
    <fieldset>
        <legend>Users List</legend>
    <table id="alepo-customerdetails-table" class="display" >
        <thead>
            <tr class="portlet-section-header results-header">
                <th>
                    <liferay-ui:message key="UserIndex" />
                </th>
                <th>
                    <liferay-ui:message key="UserID" />
                </th>
                <th>
                    <liferay-ui:message key="FIRST_NAME" />
                </th>
                <th>
                    <liferay-ui:message key="Last Name" />
                </th>
                <th>
                    <liferay-ui:message key="Email ID" />
                </th>
                <th>
                    <liferay-ui:message key="Complete Name" />
                </th>
				<th>
                    <liferay-ui:message key="Payment Responsible" />
                </th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td colspan="4" class="dataTables_empty" >
                    Loading data from server
                </td>
            </tr>
        </tbody>
    </table>
    </fieldset>
</form>
