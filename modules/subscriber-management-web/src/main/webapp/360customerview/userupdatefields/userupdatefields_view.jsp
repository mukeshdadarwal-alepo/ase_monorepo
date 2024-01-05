<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>
<%@page import="com.alepo.action.LanguageResourcesAction"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@ include file="../../init.jsp"%>

<%
    long userIndex = GetterUtil.getLong(request.getParameter("recId"));
    Map<String, String> fieldInfo = ConfUtil.getConfiguration("admin", "", "UserFieldsUpdateFor");
    UserDetails detailsObj = UserDetailsLocalServiceUtil.getUserDetails(userIndex);
    List<String> currentValue = Arrays.asList(GetterUtil.getString(detailsObj.getUserFieldsUpdateFor()).split(",")) ;
    
    String struts_path = "/ase/userupdatefields_action";
	actionURL.setParameter("struts_action", struts_path);
	actionURL.setParameter("CMD","edit");
	actionURL.setParameter("userIndex",""+userIndex);
	actionURL.setParameter("ENTITY",UserDetails.class.getName());
%>
<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-fields-form', false, false);
		try{
			$('#alepo-fields-form-table').dataTable({
				"bAutoWidth": false,
				"aaSorting": [[ 0, "asc" ]],
				"iDisplayLength": 100,
				"bSort": false,
				"sDom": 'rRt'
			});	
		}
		catch(err){
		}
		$("[name=<portlet:namespace/>userFieldsUpdateForChk]").click(function(){
			var value = "";
			$("[name=<portlet:namespace/>userFieldsUpdateForChk]").each(function(){
				if($(this).is(":checked")){
					value += value==""?$(this).val():","+$(this).val();
				}				
			});
			$("[name=<portlet:namespace/>userFieldsUpdateFor]").val(value);
		});
	});
</script>
<form id="alepo-fields-form" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
<fieldset>
	<legend>
		<liferay-ui:message key="PROFILE_FIELDS_FOR_UPDATE" />
	</legend>
	<%if(fieldInfo.size()>0){ %>
		<table class="display" width="90%" id="alepo-fields-form-table">
		<thead>
			<tr align="left" class="portlet-section-header results-header">
					<th><label><liferay-ui:message key="PROFILE_FIELDS_FOR_UPDATE_FIELDNAME"/></label></th>
					<th><center><label><liferay-ui:message key="PROFILE_FIELDS_FOR_UPDATE_FORCEUPDATE"/></label></center></th>
			</tr>	
		</thead>
		<tbody>	
			<%			
			    for (Iterator<String> fieldInfoIterator = fieldInfo.keySet().iterator(); fieldInfoIterator.hasNext();)
			    {
			        String iteratorKey = fieldInfoIterator.next();
			        String[] iteratorValues = fieldInfo.get(iteratorKey).split(":");
			        String languageKey = iteratorValues[0];
			%>
				<tr>
						<td><%=LanguageUtil.get(pageContext,languageKey) %></td>
						<td><center><input type="checkbox" class="checkFields" value="<%=iteratorKey %>" <%=currentValue.contains(iteratorKey)?"checked=checked":"" %> name="<portlet:namespace/>userFieldsUpdateForChk" /></center></td>
				</tr>
			<%		   
			    }
			%>
		</tbody>		
		</table>
	<%}else{%>
		<span class='response portlet-msg-error'><liferay-ui:message key="PROFILE_FIELDS_FOR_UPDATE_NO_FIELD" /></span>
	<%
	    }
	%>
	<br/>
	<hr/>
	<br/>
	<div class="actions">
		<input type="submit" class="save-button" value="<liferay-ui:message key="SAVE"/>" >
		<input type="hidden" name="<portlet:namespace/>userFieldsUpdateFor" value="<%=GetterUtil.getString(detailsObj.getUserFieldsUpdateFor()) %>" >
		<input type="reset" class="reset-button" value="<liferay-ui:message key="RESET"/>" >
	</div>
</fieldset>
</form>
