
<%@page import="java.util.concurrent.ConcurrentHashMap"%>
<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.taglib.util.*"%>
<%@page import="com.alepo.se.extension.model.*"%>
<%@page import="com.alepo.se.extension.service.*"%>
<%
    if (request.getSession().getAttribute("filterKey") == null) {
				Map searchMap = new HashMap();
				searchMap.put("customerId", new ArrayList());
				searchMap.put("recId", new ArrayList());
				request.getSession().setAttribute("filterKey", searchMap);
			}
			Map search = (Map) request.getSession().getAttribute("filterKey");
			if (search.get("customerId") == null) {
				search.put("customerId", new ArrayList());
			}
			if (search.get("recId") == null) {
				search.put("recId", new ArrayList());
			}
			String portletResource = request.getParameter("portletResource");
			//TODO: To be commented
			String portletNameVar = portletResource + "5231";

			PortletMapClass portletMapClass = FetchRoles.getPortletMapClass(portletNameVar, request, user);
			Map<Long, String> roleMap = RoleBasedAccessUtility.getInstance().getRoleMap();
%>
<script>
var oTableImportTemplates;
	jQuery(document).ready(function() {
		oTableImportTemplates = jQuery('#field-permission-table').DataTable({
			"bAutoWidth" : false,
			"bSort" : false,
			"aaSorting" : [ [ 1, "asc" ] ],
			"sDom" : '<\"alptabletop\"lB>r<\"alptablewrapper\"t>ip<\"alptablebottom\">',
			"pagingType" : "full_numbers",
			"serverSide": false,
			"buttons": []
		});
		makeAjaxSubmit('fieldPermission-fm', false, false);
	});
</script>

<script type="text/javascript">
	function checkmandatoryfields() {
		var source = document.getElementById("source").value;
		var destination = document.getElementById("destination").value;
		if ((source == "" && destination == "")
				|| (source != "" && destination != "")) {
			if (source != "" && source == destination) {
				alert("source and destination role can not be same.");
				return false;
			} else {
				var fieldIds = document.getElementsByName("fieldIds");
				var fieldNames = document.getElementsByName("fieldNames");
				var roleIds = document.getElementsByName("roleIds");
				var countIndex = 1;
				var errormsg = '';
				var flag = false;
				for (var i = 0; i < fieldIds.length; i++) {
					if (document.getElementById("mandatory:"
							+ fieldIds[i].value).checked) {
						var flagrole = false;
						for (var j = 0; j < roleIds.length; j++) {
							var per = document.getElementById("permission:"
									+ fieldIds[i].value + ":"
									+ roleIds[j].value).value;

							if (per == "E") {
								flagrole = false;
								break;
							} else {
								flagrole = true;
							}
						}
						if (flagrole) {
							errormsg += "\n" + countIndex + ". "
									+ fieldNames[i].value;
							flag = true;
							countIndex++;
						}
					}
				}
				if (flag) {
					alert("Atleast one role should have update permission for following fields:"
							+ errormsg + ".");
					return false;
				} else {

					return true;
				}

			}

		} else {
			if (source == "") {
				alert("please select source role.");
			}
			if (destination == "") {
				alert("please select destination role.");
			}
			return false;
		}

	}
	function show(id) {
		document.getElementById("select:" + id).style.display = "block";
		document.getElementById("text:" + id).style.display = "none";
	}
</script>
<%
    actionURL.setParameter("struts_action", "/ase/fieldpermission_action");
    actionURL.setParameter("CMD", "edit");
    actionURL.setParameter("ENTITY", PortletFieldsPermission.class.getName());
%>
	<form id="fieldPermission-fm" action="<%=actionURL%>" method="post">

		<div style="display: none">
			Copy permissions from <select name="<portlet:namespace/>source"
				id="source">
				<option value="">--Select--</option>
				<%
				    for (Map.Entry<Long, String> entry1 : roleMap.entrySet())
				    {
				%>
				<option value="<%=entry1.getValue()%>"><%=entry1.getValue()%></option>
				<%
				    }
				%>
			</select> to <select name="<portlet:namespace/>destination" id="destination">
				<option value="">--Select--</option>
				<%
				    for (Map.Entry<Long, String> entry1 : roleMap.entrySet())
				    {
				%>
				<option value="<%=entry1.getValue()%>"><%=entry1.getValue()%></option>
				<%
				    }
				%>
			</select> role. <input type="checkbox" name="<portlet:namespace/>checkAll"
				id="checkAll"></input> Across all the pages.
		</div>

		<%
		    /*if (request.getParameter("portletName") != null)
		    {
		        portletNameVar = request.getParameter("portletName").toString();
		        portletNameVar = portletNameVar.substring(1, portletNameVar.length() - 1);
		    }*/
		    List<PortletFieldsTable> listPortletFields = new ArrayList<PortletFieldsTable>();
		    Map<Long, String> fieldTypeMap = new HashMap<Long, String>();
		    TreeMap<Long, String> fieldMap = new TreeMap<Long, String>();
		    DynamicQuery queryPortletFieldsTable = PortletFieldsTableLocalServiceUtil.dynamicQuery()
		            .add(PropertyFactoryUtil.forName("portletName").eq(portletNameVar)).addOrder(OrderFactoryUtil.asc("controllType"));
		    List<Object> listPortletFieldsTable = new ArrayList<Object>();
		    listPortletFieldsTable = PortletFieldsTableLocalServiceUtil.dynamicQuery(queryPortletFieldsTable);
		    if (null != listPortletFieldsTable && 0 < listPortletFieldsTable.size())
		    {
		        Iterator<Object> pdlitr = listPortletFieldsTable.iterator();
		        while (pdlitr.hasNext())
		        {
		            PortletFieldsTable pd = (PortletFieldsTable) pdlitr.next();
		            //logger.info("field: "+pd.getControllName());
		            listPortletFields.add(pd);
		            fieldMap.put(pd.getId(), pd.getControllKey());
		            fieldTypeMap.put(pd.getId(), pd.getControllType());
		        }
		    }
		    for (Map.Entry<Long, String> entry2 : fieldMap.entrySet())
		    {
		        //logger.info("field: "+entry2.getKey()+" value: "+entry2.getValue());
		    }
		    Map<String, String> fieldPermissionMap = new HashMap<String, String>();
		    DynamicQuery queryPortletFieldsPermission = PortletFieldsPermissionLocalServiceUtil.dynamicQuery()
		            .add(PropertyFactoryUtil.forName("portletName").eq(portletNameVar));
		    List<Object> listPortletFieldsPermission = new ArrayList<Object>();
		    listPortletFieldsPermission = PortletFieldsPermissionLocalServiceUtil.dynamicQuery(queryPortletFieldsPermission);
		    if (null != listPortletFieldsPermission && 0 < listPortletFieldsPermission.size())
		    {
		        Iterator<Object> pdlitr = listPortletFieldsPermission.iterator();
		        while (pdlitr.hasNext())
		        {
		            PortletFieldsPermission pd = (PortletFieldsPermission) pdlitr.next();
		            fieldPermissionMap.put(pd.getPortletFieldId() + ":" + pd.getRoleName(), pd.getPermission());
		        }
		    }
		%>
		<%
		    String divDisplay = "style=\"display: none;\"";
		    //logger.info("session.getAttribute(\"divDisplayAttr\"): "+session.getAttribute("divDisplayAttr"));
		    if (null != session.getAttribute("divDisplayAttr"))
		    {
		        divDisplay = (String) session.getAttribute("divDisplayAttr");
		        session.removeAttribute("divDisplayAttr");
		    }
		    //logger.info("divDisplay: "+divDisplay);
		%>
		<input type="hidden" name="portletName" value="<%=portletNameVar%>" />
		<table id="field-permission-table" class="display">
			<thead>


				<tr class="portlet-section-header results-header">
					<th><liferay-ui:message key="ROLES" /></th>
					<%
					    for (Map.Entry<Long, String> entry1 : roleMap.entrySet())
					    {
					%>
					<th><input type="hidden" name="roleIds"
						value="<%=entry1.getKey()%>" /> <%=entry1.getValue()%></th>
					<%
					    }
					%>
				</tr>


			</thead>
			<tbody>
				<%
				    //for(Map.Entry<Long,String> entry2 : fieldMap.entrySet()){ 
				    Iterator<PortletFieldsTable> pdlitr = listPortletFields.iterator();
				    while (pdlitr.hasNext())
				    {
				        PortletFieldsTable pdf = pdlitr.next();
				        long id = pdf.getId();
				        boolean mandatory = (pdf.getMandatory()) ? pdf.getMandatory() : false;
				        boolean systemmandatory = (pdf.getSystemMandatory()) ? pdf.isSystemMandatory() : false;
				%>
				<tr>
					<td><input type="hidden" name="fieldIds" value="<%=id%>" /> <input
						type="hidden" name="fieldNames" value="<%=pdf.getControllName()%>" />
						<table>
							<tr>
								<td>
									<%
									    if (systemmandatory)
									        {
									%> <input type="checkbox" name="mandatory"
									style="display: none;" id="mandatory:<%=id%>" value="<%=id%>"
									checked /> <input type="checkbox" checked disabled="disabled" />
									<%
									    }
									        else
									        {
									%> <input type="checkbox" name="mandatory" id="mandatory:<%=id%>"
									value="<%=id%>" <%=(mandatory) ? "checked" : ""%> /> <%
     }
 %>
								</td>
								<td>
									<%
									    if (pdf.getControllType().equals("button"))
									        {
									%> <img alt="DATE"
									src="/o/wintersky-theme/images/ase/html/Form Input (Button OK)/Form Input (Button OK)_24x24.png">
									<%
									    }
									        else if (pdf.getControllType().equals("checkbox"))
									        {
									%> <img alt="DATE"
									src="/o/wintersky-theme/images/ase/html/Form Input (Checkbox)/Form Input (Checkbox)_24x24.png">
									<%
									    }
									        else if (pdf.getControllType().equals("text"))
									        {
									%> <img alt="DATE"
									src="/o/wintersky-theme/images/ase/html/Form Input (Text)/Form Input (Text)_24x24.png">
									<%
									    }
									        else if (pdf.getControllType().equals("textarea"))
									        {
									%> <img alt="DATE"
									src="/o/wintersky-theme/images/ase/html/Form Input (Textarea)/Form Input (Textarea)_24x24.png">
									<%
									    }
									        else if (pdf.getControllType().equals("radio"))
									        {
									%> <img alt="DATE"
									src="/o/wintersky-theme/images/ase/html/Form Input (Radio)/Form Input (Radio)_24x24.png">
									<%
									    }
									        else if (pdf.getControllType().equals("select"))
									        {
									%> <img alt="DATE"
									src="/o/wintersky-theme/images/ase/html/Form Input (Select Single)/Form Input (Select Single)_24x24.png">
									<%
									    }
									        else if (pdf.getControllType().equals("date"))
									        {
									%> <img alt="DATE"
									src="/o/wintersky-theme/images/ase/html/Form Input (Text)/Form Input (Text)_24x24.png"">
									<%
									    }
									        else if (pdf.getControllType().equals("popup"))
									        {
									%> <img alt="DATE"
									src="/o/wintersky-theme/images/ase/html/View Source/View Source_24x24.png">
									<%
									    }
									%>

								</td>
								<td nowrap="nowrap"><liferay-ui:message
										key="<%=pdf.getControllKey()%>" /></td>
							</tr>
						</table></td>
					<%
					    for (Map.Entry<Long, String> entry3 : roleMap.entrySet())
					        {
					%>
					<%
					    String permissionValue = fieldPermissionMap.get(id + ":" + entry3.getValue());
					            if (permissionValue == null)
					                permissionValue = "E";
					%>
					<input type="hidden" name="allaccess"
						value="<%=id + ":" + entry3.getKey()%>" />
					<td>
						<div id="text:<%=id + ":" + entry3.getKey()%>"
							style="display: block;">
							<a href="javascript:;;"
								onclick="show('<%=id + ":" + entry3.getKey()%>')"> <%=(permissionValue.equals("E")) ? "Update" : (permissionValue.equals("R")) ? "Read Only" : "Hide"%>
							</a>
						</div>
						<div id="select:<%=id + ":" + entry3.getKey()%>"
							style="display: none;">
							<select id="permission:<%=id + ":" + entry3.getKey()%>"
								name="permission:<%=id + ":" + entry3.getKey()%>">
								<option value="E"
									<%=(permissionValue.equals("E")) ? "selected" : ""%>>Update</option>
								<option value="R"
									<%=(permissionValue.equals("R")) ? "selected" : ""%>>Read
									Only</option>
								<option value="H"
									<%=(permissionValue.equals("H")) ? "selected" : ""%>>Hide</option>
							</select>
						</div>
					</td>
					<%
					    }
					%>
				</tr>
				<%
				    }
				%>
			
		</table>
		<br /> <br />
		<div class="actions">
			<input type="submit" class="save-button" value="<liferay-ui:message key="UPDATE" />"
				onclick="return checkmandatoryfields();">
		<input type="button" class="cancel-button" value="<liferay-ui:message key="CLOSE" />" onclick="closePopup();"/>
		</div>

	</form>
<style>
.portal-popup:not(.article-preview) #main-content{
	top: 50px;
}
</style>