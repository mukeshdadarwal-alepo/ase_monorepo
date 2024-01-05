
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../../init.jsp"%>
<form id="tt-searchCustomerDetails">
	<table class="taglib-search-iterator">
		<tr align="left">
			<td>
				<label><liferay-ui:message key="User Id" /></label><br/>
				<select id="userIdCheck" >
					<option value="eq">Is</option>
					<option value="sw">StartsWith</option>
					<option value="ew">EndsWith</option>
					<option value="like">Contains</option>
				</select>
				<input class="search" type="text" size="20" name="table.users.userId" searchCondition="userIdCheck">
			</td>
			<td>
				<label><liferay-ui:message key="CUSTOMFIELD4" /></label><br/>
				<select id="customField4Check1" >
					<option value="eq">Is</option>
					<option value="sw">StartsWith</option>
					<option value="ew">EndsWith</option>
					<option value="like">Contains</option>
				</select>
				<input class="search" type="text" size="20" name="table.users.customField4" searchCondition="customField4Check1">
			</td>
		</tr>
		<tr>
			<td>
				<label><liferay-ui:message key="First Name" /></label><br/>
				<select id="firstNameCheck1" >
					<option value="eq">Is</option>
					<option value="sw">StartsWith</option>
					<option value="ew">EndsWith</option>
					<option value="like">Contains</option>
				</select>
				<input class="search" type="text" size="20" name="table.userDetails.firstName" searchCondition="firstNameCheck1">
			</td>
			<td>
				<label><liferay-ui:message key="Last Name" /></label><br/>
				<select id="lastNameCheck1" >
					<option value="eq">Is</option>
					<option value="sw">StartsWith</option>
					<option value="ew">EndsWith</option>
					<option value="like">Contains</option>
				</select>
				<input class="search" type="text" size="20" name="table.userDetails.lastName" searchCondition="lastNameCheck1">
			</td>
		</tr>
		<tr>
			<td>
				<label><liferay-ui:message key="Mobile" /></label><br/>
				<select id="mobileCheck1" >
					<option value="eq">Is</option>
					<option value="sw">StartsWith</option>
					<option value="ew">EndsWith</option>
					<option value="like">Contains</option>
				</select>
				<input class="search" type="text" size="20" name="table.userDetails.mobile" searchCondition="mobileCheck1">
			</td>
			<td>
				<label><liferay-ui:message key="Email" /></label><br/>
				<select id="emailCheck1" >
					<option value="eq">Is</option>
					<option value="sw">StartsWith</option>
					<option value="ew">EndsWith</option>
					<option value="like">Contains</option>
				</select>
				<input class="search" type="text" size="20" name="table.userDetails.email" searchCondition="emailCheck1">
			</td>
		</tr>
	</table>
	<br/>
	<hr>
	<br/>
	<input id="search-button" TYPE="button"	value="<liferay-ui:message key="SEARCH"/>" onclick="oTableCustomerDetails.fnDraw(true);"/>
	<input id="reset-button" TYPE="button"	value="<liferay-ui:message key="RESET"/>" onclick="resetForm('tt-searchCustomerDetails');oTableCustomerDetails.fnDraw(true);"/>
	<input type="button" id='cancel-button' class="cancel-button-userpopu" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
</form>
