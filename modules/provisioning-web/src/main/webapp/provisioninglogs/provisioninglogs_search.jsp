<%@ include file="../init.jsp" %>

<%@page import="com.liferay.portal.kernel.dao.orm.Order"%>
<%@page import="com.liferay.portal.kernel.dao.orm.OrderFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil"%>

<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.product.ase.model.ProvisioningTargets"%>
<%@page import="com.alepo.product.ase.service.ProvisioningTargetsLocalServiceUtil"%>
<script type="text/javascript">
jQuery(document).ready(function() {
	if(<%=request.getParameter("from360")%> == true)
	{
		$("[name=table.userId]").attr('readonly', true);
	}
	else
	{
		$("[name=table.userId]").attr('readonly', false);
	}	
});

function setValues(){
    var data=$('#errorCodeVal').val();
    if(data.toLowerCase() === "pass") {
        $('#errorCodeVal').val('0');
    }else if(data.toLowerCase() === "pending") {
        $('#errorCodeVal').val('-1');
    }else if(data.toLowerCase() === "fail") {
        $('#errorCodeVal').val('0');
        if($('#errorCode').val()=='eq') {
            $('#errorCode').val('ne');
        }    
    }
    
}
</script>

<fieldset>
    <legend>
        <liferay-ui:message key="SEARCH" />
    </legend>
    <form id="searchProvisioningLog" class="searchForm">
        <input class="search" name="table.ProvisioningLogs.userIndex" searchCondition="userIndex" type="hidden">
        <table class="taglib-search-iterator">
            <tr>
                <td>
                    <table class="taglib-search-iterator">
                        <tr>
                            <td>
                                <label>
                                    <liferay-ui:message key="PROVISIONINGLOGS_USER"/>
                                </label>
                                <br />
                                <select id="userId">
                                    <option value="eq">Is</option>
                                    <option value="like">Contains</option>
                                    <option value="sw">Starts With</option>
                                    <option value="ew">Ends With</option>
                                </select>
                                <input class="search" name="table.userId" searchCondition="userId" type="text" size="20">
                            </td>
                            <td>
                                <label>
                                    <liferay-ui:message key="PROVISIONINGLOGS_ERRORCODE"/>
                                </label>
                                <br />
                                <select id="errorCode">
                                    <option value="eq">Is</option>
                                    <option value="ne">Not Equals</option>
                                    <option value="sw">Starts With</option>
                                    <option value="ew">Ends With</option>
                                </select>
                                <input class="search" name="table.ProvisioningLogs.errorCode" id="errorCodeVal" searchCondition="errorCode" type="text" size="20">
                            </td>
								<td>
											<label ><liferay-ui:message key="PROVISIONINGLOGS_PROVISIONINGDATE" /></label>
											<br/>
                                            <select id="fromDateCheck" style="display: none;">
                                                <option value="ge">Greater Than Equals</option>
                                            </select>
                                            <input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.ProvisioningLogs.dateOfProvisioning" searchCondition="fromDateCheck">
											<label>
                                                <liferay-ui:message key="TO" />
                                            </label>
                                            <select id="toDateCheck" style="display: none;">
                                                <option value="le">Less Than Equals</option>
                                            </select>
                                            <input type="text" class="toDate search sqlDate" readonly="readonly" name="table.ProvisioningLogs.dateOfProvisioning" searchCondition="toDateCheck">
								</td>						
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    <liferay-ui:message key="PROVISIONINGLOGS_COMMAND"/>
                                </label>
                                <br />
                                <select id="command">
                                    <option value="eq">Is</option>
                                    <option value="like">Contains</option>
                                    <option value="sw">Starts With</option>
                                    <option value="ew">Ends With</option>
                                </select>
                                <input class="search" name="table.ProvisioningLogs.command" searchCondition="command" type="text" size="20">
                            </td>
                            <td>
                                <label>
                                    <liferay-ui:message key="PROVISIONINGLOGS_IDENTIFIER"/>
                                </label>
                                <br />
                                <select id="errorMessage">
                                    <option value="eq">Is</option>
                                    <option value="like">Contains</option>
                                    <option value="sw">Starts With</option>
                                    <option value="ew">Ends With</option>
                                </select>
                                <input class="search" name="table.ProvisioningLogs.provisioningLogIdentifier" searchCondition="errorMessage" type="text" size="20">
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>
                                    <liferay-ui:message key="PROVISIONINGTARGET_NAME"/>
                                </label>
                                <br />
                                <select id="ProvisioningTargetIndex" style="width: 80px;">
                                    <option value="eq">Is</option>
                                </select>
                                <select id="provisioningTargetName" style="width: 150px;" class="search" name="table.ProvisioningLogs.provisioningTargetIndex" searchCondition="ProvisioningTargetIndex" >
                                    <option value="">All</option>
								<%	
									List<ProvisioningTargets> provisioningTargetsList = ProvisioningTargetsLocalServiceUtil.getActiveProvisioningTargets();
                                    
                                    	for(ProvisioningTargets provTargets : provisioningTargetsList) 
                                    	{ 
								%>
                                   			<option value="<%=provTargets.getProvisioningTargetIndex() %>"><%=provTargets.getProvisioningTargetName() %></option>
								<% 		}
										%>
                                </select>
                            </td>
                            <td>&nbsp;</td>
                        </tr>
                    </table>
                </td>
            </tr>
        </table>
        <br/>
        <hr/>
        <br/>
        <input class="search-button"  TYPE="submit" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="setValues();oTableProvisioningLogs.fnDraw(true); return false;"/>
        <input class="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('searchProvisioningLog'); oTableProvisioningLogs.fnDraw(true);"/>
        <input class="hide-search" TYPE="button" value="<liferay-ui:message key="HIDE_SEARCH"/>" onclick="hideSearch('#searchProvisioningLog','#alepo-provisioninglog-fm');"/>
    </form>
</fieldset>

