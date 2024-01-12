<%@page language="java" import="java.util.*" pageEncoding="ISO-8859-1"%>

<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.PropertyFactoryUtil"%>
<%@page import="com.liferay.portal.service.PortletLocalServiceUtil"%>
<%@page import="com.liferay.portal.kernel.dao.orm.DynamicQuery"%>
<%@page import="com.liferay.portal.model.Portlet"%>

<%@page import="com.alepo.product.ase.service.PortletFieldsPermissionLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.service.PortletFieldsTableLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.PortletFieldsPermission"%>
<%@page import="com.alepo.product.ase.model.PortletFieldsTable"%>

<%@ include file="../init.jsp" %>

<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + path + "/";
%>
<script type="text/javascript">
	jQuery(document).ready(function() 
	{
		oTableImportTemplates = jQuery('#field-permission-table').dataTable({
			"bAutoWidth": false,
			"bSort": false,
			"aaSorting": [[ 1, "asc" ]],
			"sDom": 'flCrRtip',
			"sPaginationType": "full_numbers"
		});
		
		makeAjaxSubmit('fieldPermission-fm', false, false);
	});

	function checkmandatoryfields()
	{
		var source = document.getElementById("source").value;
		var destination = document.getElementById("destination").value;
		if((source == "" && destination == "") || (source != "" && destination != ""))
		{
 			if(source!="" && source==destination)
 			{
				alert("source and destination role can not be same.");
 				return false;
 			}
 			else
 			{
		 		var fieldIds = document.getElementsByName("fieldIds");
				var fieldNames = document.getElementsByName("fieldNames");
				var roleIds = document.getElementsByName("roleIds");
				var countIndex = 1;
				var errormsg = '';
				var flag = false;
				for(var i = 0; i < fieldIds.length; i++)
				{
					if(document.getElementById("mandatory:"+fieldIds[i].value).checked)
					{
						var flagrole = false;
						for(var j = 0; j < roleIds.length; j++)
						{
							var per = document.getElementById("permission:"+fieldIds[i].value+":"+roleIds[j].value).value;
							if(per == "E")
							{
								flagrole = false;
								break;
							}
							else
							{
								flagrole = true;
							}
						}
						if(flagrole)
						{
							errormsg += "\n" + countIndex + ". " + fieldNames[i].value;
							flag = true;
							countIndex++;
						}
					}
				}
				if(flag)
				{ 
					alert("Atleast one role should have update permission for following fields:" + errormsg + ".");
					return false;
				}
				else
				{
					return true;
				}
			}
		}
		else
		{
			if(source == "")
			{
				alert("please select source role.");
			}
			if(destination == "")
			{
				alert("please select destination role.");
			}
			return false;
		}
	}

	function show(id)
	{
		document.getElementById("select:"+id).style.display = "block";
		document.getElementById("text:"+id).style.display = "none";
	}
</script>


<%
	actionURL.setParameter("struts_action", "/history/fieldpermission_action");
	actionURL.setParameter("CMD", "edit");
	actionURL.setParameter("ENTITY", PortletFieldsPermission.class.getName());
%>

<fieldset>
	<legend>Field Permissions</legend>
	<form id="fieldPermission-fm" action="<%= actionURL %>" method="post">
		<div>
			Copy permissions from 
			<select name="<portlet:namespace/>source" id="source" >
				<option value="">--Select--</option>
			<%	for(Map.Entry<Long,String> entry1 : roleMap.entrySet()){ %>
			    	<option value="<%=entry1.getValue() %>"><%=entry1.getValue() %></option>
			<%	} %>
			</select>
			to
			<select name="<portlet:namespace/>destination" id="destination" >
				<option value="">--Select--</option>
			<%	for(Map.Entry<Long,String> entry1 : roleMap.entrySet()){ %>
				    <option value="<%=entry1.getValue() %>"><%=entry1.getValue() %></option>
			<%	} %>
			</select>
			role.
			<input type="checkbox" name="<portlet:namespace/>checkAll" id="checkAll" ></input> Across all the pages.
		</div>
		<div class="actions">
			<input type="submit" value="<liferay-ui:message key="UPDATE" />" onclick="return checkmandatoryfields();">
		</div>
		<br/>
		<hr/>
		<br/>
		<% 	List<PortletFieldsTable> listPortletFields = new ArrayList<PortletFieldsTable>();
			Map<Long, String> fieldTypeMap = new HashMap<Long, String>();
			TreeMap<Long, String> fieldMap = new TreeMap<Long, String>();
			DynamicQuery queryPortletFieldsTable = DynamicQueryFactoryUtil.forClass(PortletFieldsTable.class)
			        .add(PropertyFactoryUtil.forName("portletName").eq(portletNameVar)).addOrder(OrderFactoryUtil.asc("controllType"));
			List<Object> listPortletFieldsTable = new ArrayList<Object>();
			listPortletFieldsTable = PortletFieldsTableLocalServiceUtil.dynamicQuery(queryPortletFieldsTable);
			
			if(null != listPortletFieldsTable && 0 < listPortletFieldsTable.size())
			{
				Iterator<Object> pdlitr = listPortletFieldsTable.iterator();
				while(pdlitr.hasNext())
				{
					PortletFieldsTable pd = (PortletFieldsTable)pdlitr.next();
					listPortletFields.add(pd);
					fieldMap.put(pd.getId(),pd.getControllKey());
					fieldTypeMap.put(pd.getId(),pd.getControllType());
				}
			} 
				
			Map<String, String> fieldPermissionMap = new HashMap<String, String>();
			DynamicQuery queryPortletFieldsPermission = DynamicQueryFactoryUtil.forClass(PortletFieldsPermission.class)
			        .add(PropertyFactoryUtil.forName("portletName").eq(portletNameVar));
			List<Object> listPortletFieldsPermission = new ArrayList<Object>();
			listPortletFieldsPermission = PortletFieldsPermissionLocalServiceUtil.dynamicQuery(queryPortletFieldsPermission);
			
			if(null != listPortletFieldsPermission && 0 < listPortletFieldsPermission.size())
			{
				Iterator<Object> pdlitr = listPortletFieldsPermission.iterator();
				while(pdlitr.hasNext())
				{
					PortletFieldsPermission pd =(PortletFieldsPermission)pdlitr.next();
					fieldPermissionMap.put(pd.getPortletFieldId()+":"+pd.getRoleName(),pd.getPermission());
				}
			}
			String divDisplay="style=\"display: none;\"";
			if(null != session.getAttribute("divDisplayAttr"))
			{
		 		divDisplay = (String)session.getAttribute("divDisplayAttr");
		 		session.removeAttribute("divDisplayAttr");
		 	}
		%>
		<table id="field-permission-table" class="display">
			<thead>
				<tr class="portlet-section-header results-header">
					<th><liferay-ui:message key="ROLES"/></th>
				    	<input type="hidden" name="portletName" value="<%=portletNameVar %>"/>
				    <%	for(Map.Entry<Long,String> entry1 : roleMap.entrySet()){ %>
				    		<input type="hidden" name="roleIds" value="<%=entry1.getKey() %>"/>
							<th><%=entry1.getValue() %></th>
					<%	} %>
				</tr>
			</thead>
			<tbody>
			<%	Iterator<PortletFieldsTable> pdlitr=listPortletFields.iterator();
				while(pdlitr.hasNext()) {
					PortletFieldsTable pdf = pdlitr.next();
					long id = pdf.getId();
					boolean mandatory = (pdf.getMandatory())? pdf.getMandatory() : false;
					boolean systemmandatory = (pdf.getSystemMandatory())? pdf.isSystemMandatory() : false;
			%>
				<tr>
		   			<td>
					   <input type="hidden" name="fieldIds" value="<%=id %>"/>
		   				<input type="hidden" name="fieldNames" value="<%=pdf.getControllName() %>"/>
		   				<table>
		   					<tr>
		   						<td>
		   						<% if(systemmandatory) { %>
		   							<input type="checkbox" name="mandatory" style="display:none;" id="mandatory:<%=id %>" value="<%=id %>" checked />
		   							<input type="checkbox" checked disabled="disabled"/>
		   						<% } else { %>
		   							<input type="checkbox" name="mandatory" id="mandatory:<%=id %>" value="<%=id %>" <%= (mandatory)? "checked" : "" %> />
		    					<% } %>
		   						</td>
		  						<td>
		   						<%	if(pdf.getControllType().equals("button")) { %>
									<img alt="DATE" src="/wintersky-theme/images/ase/html/Form Input (Button OK)/Form Input (Button OK)_24x24.png">
								<%	} else if(pdf.getControllType().equals("checkbox")) { %>
									<img alt="DATE" src="/wintersky-theme/images/ase/html/Form Input (Checkbox)/Form Input (Checkbox)_24x24.png">
								<%	} else if(pdf.getControllType().equals("text")) { %>
									<img alt="DATE" src="/wintersky-theme/images/ase/html/Form Input (Text)/Form Input (Text)_24x24.png">
								<%	} else if(pdf.getControllType().equals("textarea")) { %>
									<img alt="DATE" src="/wintersky-theme/images/ase/html/Form Input (Textarea)/Form Input (Textarea)_24x24.png">
								<%	} else if(pdf.getControllType().equals("radio")) { %>
									<img alt="DATE" src="/wintersky-theme/images/ase/html/Form Input (Radio)/Form Input (Radio)_24x24.png">
								<%	} else if(pdf.getControllType().equals("select")) { %>
									<img alt="DATE" src="/wintersky-theme/images/ase/html/Form Input (Select Single)/Form Input (Select Single)_24x24.png">
								<%	} else if(pdf.getControllType().equals("date")) { %>
									<img alt="DATE" src="/wintersky-theme/images/ase/html/Form Input (Text)/Form Input (Text)_24x24.png"">
								<%	} else if(pdf.getControllType().equals("popup")) { %>
									<img alt="DATE" src="/wintersky-theme/images/ase/html/View Source/View Source_24x24.png">
								<%	} %>
								</td>
								<td nowrap="nowrap">
		   							<liferay-ui:message key="<%=pdf.getControllKey() %>"/>
		   						</td>
		   					</tr>
		   				</table>
					</td>
					<%	for(Map.Entry<Long,String> entry3 : roleMap.entrySet()) {
							String permissionValue = fieldPermissionMap.get(id + ":" + entry3.getValue());
							if(permissionValue == null)
								permissionValue = "E";
					%>
		 					<input type="hidden" name="allaccess" value="<%=id + ":" + entry3.getKey() %>"/>
							<td>
								<div id="text:<%=id + ":" + entry3.getKey() %>" style="display:block;">
									<a href="javascript:;;" onclick="show('<%=id + ":" + entry3.getKey() %>')" >
									<%=(permissionValue.equals("E")) ? "Update" : (permissionValue.equals("R")) ? "Read Only" : "Hide" %>
									</a>
								</div>
								<div id="select:<%=id + ":" + entry3.getKey() %>" style="display:none;">
									<select id="permission:<%=id + ":" + entry3.getKey() %>" name="permission:<%=id + ":" + entry3.getKey() %>" >
										<option value="E" <%= (permissionValue.equals("E"))?"selected" : "" %>>Update</option>
										<option value="R" <%= (permissionValue.equals("R"))?"selected" : "" %>>Read Only</option>
										<option value="H" <%= (permissionValue.equals("H"))?"selected" : "" %>>Hide</option>
									</select>
								</div>
							</td>
					<%	} %>
				</tr>
			<%	} %>
		</table> 
	</form>
 </fieldset>