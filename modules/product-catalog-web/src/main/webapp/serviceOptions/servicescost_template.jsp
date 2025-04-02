<%@ include file="../init.jsp" %>



<%
	String referencetable = ParamUtil.getString(request,"referencetable",StringUtils.EMPTY);
	List<Object> columns =  ServiceOptionsFeesLocalServiceUtil.getReferenceColumns(referencetable);
	
%>

	<div>
		</br>
		<% if(columns!=null){ %>
			<b style="text-align:center"> <%= referencetable %></b>
			<table class="display w-100 pl-1" id="referenceTable alepo-table" >
				<thead>
					<tr class="portlet-section-header results-header">
						<th class="pr-2"><liferay-ui:message key="ContentLabel" /></th>
						<th class="pr-2"><liferay-ui:message key="Category" /></th>
						<th class="pr-2"><liferay-ui:message key="PCITEM_DESCRIPTION" /></th>
						<th class="pr-2"><liferay-ui:message key="Rate1" /></th>
						<th class="pr-2"><liferay-ui:message key="Rate2" /></th>
						<th class="pr-2"><liferay-ui:message key="Rate3" /></th>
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
			<div class="spanMessage mt-6">
				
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
	
		<button type="button" class="cancel-button float-right" onclick="Liferay.Popup.close(this)">
			<i class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL" />
		</button>
	<style>
	.odd td
	{
	 padding-left:5px !important;
	}
	.spanMessage
	{
	 background-color:yellow;
	}
	.moon .spanMessage
	{
	background-color:grey;
	}
	</style>