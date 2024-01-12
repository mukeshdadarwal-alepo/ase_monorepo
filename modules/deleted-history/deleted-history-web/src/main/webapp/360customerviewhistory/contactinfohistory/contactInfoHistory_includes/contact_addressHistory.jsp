<script type="text/javascript">
                  jQuery(
                        function () {
                              new Liferay.DynamicSelect(
                                    [
                                          {
                                                select: "<portlet:namespace/>country",
                                                selectId: "countryId",
                                                selectDesc: "name",
                                                selectVal: "<%=userDetailsHistoryObject.getCountry() %>",
                                                selectData: Liferay.Address.getCountries
                                          },
                                          {
                                                select: "<portlet:namespace/>state",
                                                selectId: "regionId",
                                                selectDesc: "name",
                                                selectVal: "<%=userDetailsHistoryObject.getState()%>",
                                                selectData: Liferay.Address.getRegions
                                          }
                                    ]
                              );
                        }
                  );
</script>
<style type="text/css">
.addressdetails-fm input[type="text"],input[type="password"] {
	width: 185px;
}
.addressdetails-fm textarea 
{
    height: 30px;
	width: 185px;
    min-width: 80px;
}
.addressdetails-fm select {
 min-width: 192px;
 width: 185px;
 max-width: 192px;
}
</style>
<div id="addressdetails<%=updatePage%>">
<%@page import="javax.portlet.PortletURL"%>
<fieldset>
	<legend><liferay-ui:message key="ADDRESS_DETAILS"/></legend>
	<form id="addressdetails-fm<%=updatePage%>" name="<portlet:namespace/>fm" method="POST" class="addressdetails-fm">
		<input type="hidden" name="<portlet:namespace/>userIndex" value="<%=usersHistoryObject.getUserIndex()%>" />
		<table class="taglib-search-iterator" width="100%">
			<tr>
				<td width="50%">
					<table>
						<tr <%=getDisplay("address1")%>>
							<td width="25%"><label><liferay-ui:message key="ADDRESS1" /></label><%=getRequiredFont("address1")%></td>
							<td width="25%">
								<input type="text" name="<portlet:namespace/>address1"
								class="<%=getRequiredClass("address1")%>"
								<%=getDisabled("address1")%>
								value="<%=userDetailsHistoryObject.getAddress1()%>" />
							</td>
							
						</tr>
						<tr <%=getDisplay("address2")%>>
							<td><label><liferay-ui:message key="ADDRESS2" /></label><%=getRequiredFont("address2")%></td>
							<td>
								<input type="text" name="<portlet:namespace/>address2"
									class="<%=getRequiredClass("address2")%>"
									<%=getDisabled("address2")%>
									value="<%=userDetailsHistoryObject.getAddress2()%>" />
							</td>
						</tr>
						<tr <%=getDisplay("city")%>>
							<td><label><liferay-ui:message key="CITY" /></label><%=getRequiredFont("city")%></td>
							<td>
								<input type="text" name="<portlet:namespace/>city"
									class="<%=getRequiredClass("city")%>" <%=getDisabled("city")%>
									value="<%=userDetailsHistoryObject.getCity()%>" />
							</td>
						</tr>
					</table>
				</td>
				<td width="50%">
					<table>
						<tr <%=getDisplay("country")%>>
							<td width="25%">
								<label for="country"><liferay-ui:message key="COUNTRY" />
								<%=getRequiredFont("country")%></label></td>
							<td width="25%"> 
								<select name="<portlet:namespace/>country" id="<portlet:namespace/>country"  class="<%=getRequiredClass("country")%>" <%=getDisabled("country")%>>
							    </select>
							</td>
						</tr>
						<tr <%=getDisplay("state")%>>
							<td>
								<label for="state"><liferay-ui:message key="STATE" /><%=getRequiredFont("state")%></label></td>
							<td>
								<select id="<portlet:namespace/>state"  class="<%=getRequiredClass("state")%>" 
										name="<portlet:namespace/>state" <%=getDisabled("state")%>></select>
							</td>
						</tr>
						<tr <%=getDisplay("zip")%>>
							<td><label><liferay-ui:message key="ZIP" /></label><%=getRequiredFont("zip")%></td>
							<td>
								<input type="text" name="<portlet:namespace/>zip"
									class="<%=getRequiredClass("zip")%> digits" <%=getDisabled("")%>
									value="<%=userDetailsHistoryObject.getZip()%>" />
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
	</form>
</fieldset>
</div>

<script>
<% if(!updatePage.equals("")){%>
$(document).ready(function() {
	makeAjaxSubmit('addressdetails-fm<%=updatePage%>', false, true);
	$('#addressdetails-fm<%=updatePage%> [name=<portlet:namespace/>country]').val('<%=userDetailsHistoryObject.getCountry()%>');
	loadState('<%=userDetailsHistoryObject.getCountry()%>', $('#addressdetails-fm<%=updatePage%> [name=<portlet:namespace/>country]').attr('stateElementName'));
	$('#addressdetails-fm<%=updatePage%> [name=<portlet:namespace/>state]').val('<%=userDetailsHistoryObject.getState()%>');
});	
function onSuccessExecute(data){		
	$("#addressdetails-fm<%=updatePage%> input,#addressdetails-fm<%=updatePage%> textarea").each(function(){
		$("#addressdetails-fm [name="+jQuery(this).attr('name')+"]").val(jQuery(this).val());			
	});	
	$("#addressdetails-fm<%=updatePage%> select").each(function(){
		var val = jQuery(":selected",this).text();
		if(val =='-- Select --')val="";
		$("#addressdetails-fm [name="+jQuery(this).attr('name')+"]").hide().next().html("<input type='text' readonly='readonly' value='"+val+"' />");
	});
	
	
}
<% }else{%>
$(document).ready(function() {
	$('#addressdetails-fm<%=updatePage%> [name=<portlet:namespace/>country]').val('<%=userDetailsHistoryObject.getCountry()%>');
	loadState('<%=userDetailsHistoryObject.getCountry()%>', $('#addressdetails-fm<%=updatePage%> [name=<portlet:namespace/>country]').attr('stateElementName'));
	$('#addressdetails-fm<%=updatePage%> [name=<portlet:namespace/>state]').val('<%=userDetailsHistoryObject.getState()%>');
	jQuery(".changeBut1").click(function(){
		popup('<liferay-ui:message key="ADDRESS_DETAILS"/>','<%=updateUrl%>');			
});
$("#addressdetails-fm<%=updatePage%> input,#addressdetails-fm<%=updatePage%> textarea").each(function(){
	jQuery(this).attr('readonly','readonly');			
});	
$("#addressdetails-fm<%=updatePage%> select").each(function(){
	var val = jQuery(":selected",this).text();
	if(val =='-- Select --')val="";
	$("#addressdetails-fm [name="+jQuery(this).attr('name')+"]").hide().next().html("<input type='text' readonly='readonly' value='"+val+"' />");	
});	
});	
<% }%>
</script>
