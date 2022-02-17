
<%@page import="com.alepo.product.ase.model.Configurations"%>
<%@page import="com.alepo.product.ase.service.ConfigurationsLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>

<%@page import="com.alepo.product.ase.model.ConfNode"%>
<%@page import="com.alepo.product.ase.service.ConfNodeLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.alepo.product.ase.model.ConfigurationNodes"%>
<%@ include file="../init.jsp"%>
<%
String strutsPath = "/ase/nodetypes_action"; 
actionURL.setParameter("struts_action", strutsPath); 
actionURL.setParameter("CMD", "delete"); 
actionURL.setParameter("ENTITY", ConfigurationNodes.class.getName());
String checkBox2 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";

ConfNode node = ConfNodeLocalServiceUtil.getConfNode(GetterUtil.getLong(request.getParameter("nodeId")));


//ConfigurationsLocalServiceUtil.dynamicQuery(dynamicQuery);
DynamicQuery query1 = DynamicQueryFactoryUtil.forClass(Configurations.class);
query1.setProjection(ProjectionFactoryUtil.distinct(ProjectionFactoryUtil.property("configurationFile")));
List<Object> list = ConfigurationsLocalServiceUtil.dynamicQuery(query1);


%>

<div>
	<span class="portlet-title"><label><liferay-ui:message key="NODETYPES_HOST" /></label><%=node.getHost()%></span>
</div>
<br />
<div class="accordion">
	<h5 class="portlet-msg-accordian">
		<a href="#"><liferay-ui:message key="NODETYPES_CONFIG_CHANGE_LOGS" /></a>
	</h5>
	<div class="ui-accordion ui-accordion-content ui-widget-content">			
		
		<fieldset>
	<legend><liferay-ui:message key="SEARCH" /></legend>
	<form id="searchAnnouncement" name="<portlet:namespace/>fm1" action="<%=actionURL%>" method="POST">
		<table class="taglib-search-iterator" width="100%">
			<tr>
				<td>
					<table class="taglib-search-iterator">
						
						<tr align="left">
							<td>
								<label><liferay-ui:message key="NODETYPES_FILE" /></label>				
							
							
								<select id="configurationsfileCheck" >
									<option value="eq">Equals</option>
									<option value="ne">Not Equals</option>
								</select>
							
								<select class="search" name="table.c.configurationfile"  searchCondition="configurationsfileCheck" style="width: 125px;">
									<option value="">All</option>
									<%
									for(Object obj :list ) {
									String cnf =(String) obj;
									%>
									<option value="<%=cnf %>"><%=cnf%></option>
									<%} %>
								</select>
							</td>
						</tr>
					</table>
				</td>
				<td>
					<table class="taglib-search-iterator">
						
						<tr align="left">
							<td>
								<label><liferay-ui:message key="NODETYPES_ISUPDATED" /></label>
								<select id="ISPROCESSEDCheck" >
									<option value="eq">Equals</option>
									<option value="ne">Not Equals</option>
								</select>
								<select class="search" name="table.cn.ISPROCESSED"  searchCondition="ISPROCESSEDCheck" style="width: 125px;">
									<option value="">--Select --</option>
									<option value="1">Yes</option>
									<option value="0">No</option>
								</select>
							</td>
						</tr>
					</table>
				</td>
				
			</tr>
		</table>
		<br />
		<hr/>
		<br/>
		<div class="actions">
			<input TYPE="button" value="<liferay-ui:message key="SEARCH"/>" onclick="oTableevent.fnDraw(true);" />
			<input TYPE="button" value="<liferay-ui:message key="RESET"/>" onclick="resetForm('searchAnnouncement');oTableevent.fnDraw(true);" />
		</div>
	</form>
</fieldset>
		<div class="contents contact-form">
		<form id="alepo-nodes-list" name="<portlet:namespace/>fm" action="<%=actionURL%>"
			method="post">
			<div class="colapse-section">	
			<input type="button" id="delete-button" style="display:none" value='Delete Logs' onclick="javascript: confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableevent,'#alepo-nodes-list','','json');">
		    	<br/><br />
			<table id="alepo-nodes-table" style="width:100%;">
				<thead>
					<tr class="portlet-section-header results-header">
						<th>
							<liferay-ui:message key="NODETYPES_RECORDID" />
						</th>
						<th>
							<liferay-ui:message key="NODETYPES_CONFIGID" />
						</th>
						<th>
							<liferay-ui:message key="NODETYPES_FILE" />
						</th>
						<th>
							<liferay-ui:message key="NODETYPES_HOST" />
						</th>	
						<th>
							<liferay-ui:message key="NODETYPES_UPDATED_DATE" />
						</th>			
						<th>
							<liferay-ui:message key="NODETYPES_UPDATED" />
						</th>	
						<th>
							<liferay-ui:message key="NODETYPES_HOST_UPDATED" />
						</th>
						<th>
							<liferay-ui:message key="NODETYPES_SVN_VERSION" />
						</th>	
						
						<th>
							<liferay-ui:message key="NODETYPES_UPDATEDBY" />
						</th>				
						<!--<th>
							Configuration Type
						</th>
						<th width="1">
							<center><%=checkBox2%></center>
						</th>	-->			
					</tr>
				</thead>
				<tbody>
					<tr>
						<td colspan="2" class="dataTables_empty">
							Loading data from server
						</td>
					</tr>
				</tbody>
			</table>
			</div>
		</form>	
	</div>
	   <div style="clear:both"></div>
	</div>
</div>
<script>


jQuery(document).ready(function(){
	createAccordian();
});

var searchColumns='';
var searchValues='';
var searchConditions='';
	var oTableevent	;
	jQuery(document).ready(function() {			
		TableToolsInit.sSwfPath = swfPath;
		TableToolsInit.oFeatures.bPrint = false;
		TableToolsInit.oFeatures.bCopy = false;
		TableToolsInit.oFeatures.bXls = false;
		oTableevent = jQuery('#alepo-nodes-table').dataTable({
			"bProcessing": true,
			"bServerSide": true,
			"sAjaxSource": serverProcessingPath,
			"fnServerData": function ( sSource, aoData, fnCallback ) {
							jQuery("#delete-button").css('display', 'none');
							var search = getSearchCriteria('searchAnnouncement');
							
							
							aoData.push(						
							{ "name": "queryId",			"value": "conf.configuration.list"},
							{ "name": "appFilter",			"value": 'table.cn.nodeid:'+<%=node.getRecId()%>},
							{ "name": "searchColumns", 		"value": search['SEARCH_COLUMNS']},
							{ "name": "searchValues", 		"value": search['SEARCH_VALUES']},
							{ "name": "searchConditions", 	"value": search['SEARCH_CONDITIONS']}
							
							);
				jQuery.getJSON( sSource, aoData, function (json) { 				
					fnCallback(json);
				} );
			},
			"sPaginationType": "full_numbers",
			"sDom": 'lCTrRtip',
			"bAutoWidth": false,
			"aaSorting": [[ 0, "asc" ]],
			"aoColumnDefs": [
								{"sName" : "table.cn.recId"  , "aTargets": [0],"bVisible": false},															
								{"sName" : "table.c.configId"  ,"aTargets":[1]},								
								{"sName" : "table.c.configurationfile"  ,"aTargets":[2]},								
								{"sName" : "table.n.host"  ,"aTargets":[3],"bVisible":false},								
								{"sName" : "table.cn.UPDATEDDATE"  ,"aTargets":[4]},								
								{"sName" : "table.cn.ISPROCESSED"  ,"aTargets":[5],
									"fnRender": function ( oObj ) {										
										return oObj.aData[5]==1?"Yes":"No";
									}},								
								{"sName" : "table.c.UPDATINGHOST"  ,"aTargets":[6]},
								{"sName" : "table.cn.SVNVERSION"  ,"aTargets":[7]},								
								{"sName" : "table.c.updatingUser"  ,"aTargets":[8]}
								/*,{"sName" : "checkBox" , "bSortable": false, "aTargets": [8],
									"fnRender": function ( oObj ) {
										var checkboxHtml =  '<input type="checkbox" onclick="checkAllRev(this);"  value="'+oObj.aData[0]+'" name="deleteItem">';
                  						return checkboxHtml;
									}
								}*/
				     		]
		});
	});	
	

</script>
<style>
	#alepo-nodes-table td{
		padding:5px;
	}
</style>