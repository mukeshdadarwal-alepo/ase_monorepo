


<%@ include file="../../init.jsp"%>

<%
    long userIndex = GetterUtil.getLong(request.getParameter("recId"));
    Map<String, String> fieldInfo = ConfUtil.getConfiguration("admin", "", "UserFieldsUpdateFor");
    UserDetails detailsObj = UserDetailsLocalServiceUtil.getUserDetails(userIndex);
    List<String> currentValue = Arrays.asList(GetterUtil.getString(detailsObj.getUserFieldsUpdateFor()).split(",")) ;
    
    String struts_path = "/ase/userupdatefields_action";
	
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

         <div class="card">
<form id="alepo-fields-form" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
<h4 class="alepo-card-header generic-text-color">
		<liferay-ui:message key="PROFILE_FIELDS_FOR_UPDATE" />
</h4>
<div class="alepo-card-body">
	<%if(fieldInfo.size()>0){ %>
		<div class="display row px-4" id="alepo-fields-form-table">
		<thead>
			<div align="left" class="portlet-section-header results-header col-md-6 pb-2">
					<th><label><liferay-ui:message key="PROFILE_FIELDS_FOR_UPDATE_FIELDNAME"/></label></th>
					<th><center><label><liferay-ui:message key="PROFILE_FIELDS_FOR_UPDATE_FORCEUPDATE"/></label></center></th>
			</div>	
		</thead>
		<tbody>	
			<%			
			    for (Iterator<String> fieldInfoIterator = fieldInfo.keySet().iterator(); fieldInfoIterator.hasNext();)
			    {
			        String iteratorKey = fieldInfoIterator.next();
			        String[] iteratorValues = fieldInfo.get(iteratorKey).split(":");
			        String languageKey = iteratorValues[0];
			%>
				<div class="col-md-6 pb-2">
						<div class="row"><%=LanguageUtil.get(pageContext,languageKey) %></div>
						<div class="row"><center><input type="checkbox" class="checkFields" value="<%=iteratorKey %>" <%=currentValue.contains(iteratorKey)?"checked=checked":"" %> name="<portlet:namespace/>userFieldsUpdateForChk" /></center></div>
				</div>
			<%		   
			    }
			%>
		</tbody>		
		</div>
	<%}else{%>
		<span class='response portlet-msg-error'><liferay-ui:message key="PROFILE_FIELDS_FOR_UPDATE_NO_FIELD" /></span>
	<%
	    }
	%>
	<br/>
	<hr/>
	<br/>
	<div class="actions alepo-card-footer p-3 mx-2">
		<button type="submit" class="save-button">
			<i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="SAVE"/>
		</button>		
		<input type="hidden" name="<portlet:namespace/>userFieldsUpdateFor" value="<%=GetterUtil.getString(detailsObj.getUserFieldsUpdateFor()) %>" >
		<button type="reset" class="reset-button"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET"/>
		</button>
	</div>
</div>
</form>
</div>