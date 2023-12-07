<%@ include file="../init.jsp" %>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<jsp:directive.page import="com.alepo.product.ase.service.ServiceOptionsFeesLocalServiceUtil" />
<%
	String referencetable = ParamUtil.getString(request,"referencetable",StringUtils.EMPTY);
	List<Object> columns =  ServiceOptionsFeesLocalServiceUtil.getReferenceColumns(referencetable);
	
%>

	<div style="background-color:#EFEFEF">
		</br>
		<% if(columns!=null){ %>
			<b style="text-align:center"> Table MetaData </b></br>
				
			<table class="display" id="referenceTable alepo-table" >
				<thead>
					<tr class="portlet-section-header results-header">		
						<th><liferay-ui:message key="ContentLabel" /><br></th>
						<th><liferay-ui:message key="Category" /><br></th>
						<th><liferay-ui:message key="PCITEM_DESCRIPTION" /><br></th>
						<th><liferay-ui:message key="Rate" /><br></th>
						<th><liferay-ui:message key="Rate2" /><br></th>
						<th><liferay-ui:message key="Rate3" /><br></th>
					<tr>
				</thead>
				<tbody>				
					<% for ( Object columnData : columns){
						 Object[] columnValues = (Object[]) columnData; %>
					<tr class="odd dynamicrow">		
						<td><%=columnValues[1] %></td>
						<td><%=columnValues[2] %></td>
						<td><%=columnValues[3] %></td>
						<td><%=columnValues[4] %></td>
					<% if ( columnValues[5] != null){ %>
						<td><%=columnValues[5] %></td>
					<% } %>
					<% if ( columnValues[6] != null){ %>
						<td><%=columnValues[6] %></td>
					<% } %>
					<tr>
				<% } %>
				</tbody>
			</table>
			</br>
			<div style="background-color:yellow">
				
				<b>	Note </b> : 
				<span>Use any of above column name as reference column.</span> </br>
				<span>To do that use following format</span>
						<b>	$column name </b> 
				<span>	in reference column field
				</span>
			</div>
	</div>
	</br>
			
		<% }else{ %>
			<span class="response portlet-msg-error"> Data Not Present </span>
		<% } %>	
	
	<input type="button" class="cancel-button" value="<liferay-ui:message key="CANCEL" />" onclick="Liferay.Popup.close(this)" />