<%@ include file="../init.jsp" %>



<form id="variables-fm" class="crudform" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		
	<table class="taglib-search-iterator" style="width: 50%">
		<tr>
			<td><label><liferay-ui:message key="TYPENAME"/> <font color="red">*</font></label> </td>
			<td><input type="text" name="<portlet:namespace/>typename"  class="required"></td>
		</tr>	
		
		<tr>
			<td><label><liferay-ui:message key="CLASS"/> <font color="red">*</font></label> </td>
			
			<td><select name="<portlet:namespace/>classname" class="required selectClass" >
				<option value=""><liferay-ui:message key="SELECT"/></option>
				
			</select></td>
			
		</tr>
		<tr>
			<td><label><liferay-ui:message key="ISHTML"/></label></td>
			<td>
				<input type="radio" name="<portlet:namespace/>htmlcontents" value="1" checked="checked"/> Yes 
				<input type="radio" name="<portlet:namespace/>htmlcontents" value="0" /> No
			</td>			
		</tr>	
		<tr>
			<td><label><liferay-ui:message key="FIELDS_CONFIG"/></label></td>
			<td><textarea name="<portlet:namespace/>fieldconfig" class="description"  class="required"  ></textarea></td>
		</tr>		
	</table>
	<br/>
	<hr/>
	<br/>
	<input type="submit" id="save-button" class="add-button" value="Save" />
	<input type="hidden" id="eventtypeid" name="<portlet:namespace/>eventtypeid" value="" />
	<input type="hidden"  name="<portlet:namespace/>uniqueCheckColumns" value="typename" />
	<input type="hidden"  name="<portlet:namespace/>CMD" value="addNotificationEventType" />
	
	<input id="reset-button" type="reset" value="Reset" onClick="resetTemplateForm()">	
			
</form>
