<%@ include	file="../init.jsp"%>
<jsp:directive.page import="com.alepo.se.taglib.datatable.SearchCriteriasHelper"/>

<%

	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    addURL.setParameter("mvcPath", "/affiliates/userdocuments_form.jsp");
    addURL.setParameter("CMD", "form");
    addURL.setParameter("from360","true");
    addURL.setWindowState(LiferayWindowState.POP_UP);

	String pName = "userdocuments_WAR_subscribermanagement"; 
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pName);
	actionURL2 = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.ACTION_PHASE);	
    actionURL2.setParameter("CMD", "delete");
	actionURL2.setParameter("ENTITY", UserDocuments.class.getName());
	
	actionURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.ACTION_PHASE);	
    actionURL.setParameter("CMD", "delete");
	actionURL.setParameter("ENTITY", UserDocuments.class.getName());
	String checkBox1 = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
	
	String userIndex = request.getParameter("recId");
	
	ResourceURL downloadURL = PortletURLFactoryUtil.create(request, pName, plidVal, PortletRequest.RESOURCE_PHASE);
	downloadURL.setParameter("CMD", "downloadFile");
	
	renderURL.setParameter("mvcPath", "/affiliates/userdocuments_edit.jsp");
	renderURL.setParameter("CMD", "edit");
	renderURL.setParameter("ENTITY", UserDocuments.class.getName());
	renderURL.setWindowState(LiferayWindowState.POP_UP);
	
	Map<String,String> userDocumentsDocNames = ConfUtil.getConfiguration("admin","","AffiliateDocumentNames");	
	Map<String,String> userDocumentsDocTypes = ConfUtil.getConfiguration("admin","","AffiliateDocumentTypes");	
	Map<String,String> userDocumentsVerificationStatus = ConfUtil.getConfiguration("admin","","UserDocuments_VerificationStatus");
%>
<script type="text/javascript">
$(document).ready(function() {
	// Add event listener for opening and closing details
	$('#oTableAffiliateDocument-table tbody').on('click', 'td.dt-control', function() {
		var tr = $(this).closest('tr');
		var row = oTableAffiliateDocument.row(tr);
		if (row.child.isShown()) {
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
		} else {
			// Open this row
			row.child(getTable(row.data())).show();
			tr.addClass('shown');
		}
	});

	$("select[name='table.ud.documentType']").change(function(){
    		var val = $(this).val();
			var attrVal = $("option[value='"+val+"']",$(this)).attr("systemKey");
			$("[name='table.ud.document'] option").each(function() {
	    	$(this).remove();
			});
			$("select[name='table.ud.document']").append('<option value=""><liferay-ui:message key="ALL"/></option>');
			if(val!=""){
				<%
				if(userDocumentsDocNames!=null){
						Iterator<String> iter = userDocumentsDocTypes.keySet().iterator();
							while(iter.hasNext()){
								String key = iter.next();
								if(userDocumentsDocNames.containsKey(key)){
									String values[] =userDocumentsDocNames.get(key).split(","); 
									for(String value :values){
									%>	
									if(attrVal == '<%=key%>'){
										$("select[name='table.ud.document']").append("<option value=<%=value%>><%=value%></option>");
								}
								<%
							}
						}
					}
				}%>
			}
  		});
	
	
		if(<%=request.getParameter("from360")%> == true)
		{
			$("[name='table.u.userId']").prop('readonly', true);
		}
		else
		{
			$("[name='table.u.userId']").prop('readonly', false);
		}
	});
		function onSuccessExecute(data){		
			oTableAffiliateDocument.draw(true);	
			$('#reload-account-summary').click();		
		}
		
		
		function createRenderUrl(documentId){
			modalPopup("<liferay-ui:message key='USERDOCUMENTS_UPDATE' />",'<%=renderURL%>&documentIndex='+documentId,'900','480');
			return false;
		}
		
			
		function downloadFile(fileIndex){
			window.open('<%=downloadURL%>&documentIndex='+fileIndex)
			return false;
		}
		function getTable(row){	
				var sOut = '';
			    sOut = "<table cellpadding='5' cellspacing='0' border='0' style='padding-left:50px;'>";
			    sOut += "<tr>"
				sOut += "<td width='5%'><label><liferay-ui:message key='USERDOCUMENTS_DESCRIPTION' /></label></td><td>" + row['description'] + "</td>";
			    sOut += "</tr>";
			    sOut += "</table>";		     
			    return sOut;
		}
		
		function userFilter(formId, data){
			<% if(userIndex!=null && !userIndex.trim().equals("")){%>
				data['appFilter']= "table.parentuser.userIndex:<%=userIndex%>,table.ud.isAffiliateDocument:1";
			<% }else {%>
				data['appFilter']= "table.ud.isAffiliateDocument:1";
			<% } %>
		}
		function deleteuserDocument()
		{
			javascript:confirmDelRecords('delmultiple', '<%=actionURL2.toString()%>', oTableAffiliateDocument,'','','json');
		}

	function addDocuments()
    {
		modalPopup('Add Document', '<%= addURL %>&recId=' + '<%= userIndex %>', 900, 470);
        return false;
    }
</script>

<alepo-datatable:datatable tableIdentifier="oTableAffiliateDocument"
	datatableColumns="
		checkbox,
		table.t1.documentIndex,
		table.t1.userId,
		table.t1.documentType,
		table.t1.document,
		table.t1.verificationStatus,
		table.t1.verifiedBy,
		table.t1.verifiedBy@link,
		table.t1.subscriberindex,
		table.t1.description,
		[d]table.t1.createdDate,
		[d]table.t1.lastModifiedDate,
		table.t1.createdBy,
		table.t1.lastUpdatedBy,
		details"
	searchColumns="
		table.ud.documentType,
		table.ud.document,
		table.u.userId@affiliate,
		table.ud.verificationStatus,
		[d]table.ud.createdDate,
		[d]table.ud.lastModifiedDate"
	queryId="userdocument.list" 
	languageKeyPrefix="USERDOCUMENTS_LIST"
	entityClass="<%=UserDocuments.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	deleteKeyColumnIndex="1"
	aaSorting="[[ 1, 'asc' ]]"
	hiddenColumnsIndex="1,2,8,9,10,11,12,13"
	beforecallbackfunction="userFilter"
	addVisible="false"
	usePostMethod="true"
	deleteVisible="false" >
	<searchColumnValues columnName="table.ud.document">
		=All
	</searchColumnValues>
	<searchColumnCriterias columnName="table.ud.document"> 
		[hidden]like=Contains
	</searchColumnCriterias>
	<searchColumnValues columnName="table.ud.verificationStatus">
		<%=SearchCriteriasHelper.getCriteriaByMap(userDocumentsVerificationStatus, true) %>
	</searchColumnValues>
	<searchFieldHTML columnName="table.ud.documentType">
	<select class="search form-control" name="table.ud.documentType" searchcondition="UD_DOCUMENTTYPE">
		<option value=""><liferay-ui:message key="ALL"/></option>
		<%
		if(userDocumentsDocTypes!=null){
			Iterator<String> iter = userDocumentsDocTypes.keySet().iterator();
			while(iter.hasNext()){
				String key = iter.next();
		%>
				<option systemKey="<%=key %>" value="<%=userDocumentsDocTypes.get(key)%>"><%= userDocumentsDocTypes.get(key)%></option>
		<%}}%>
		</select>		
	</searchFieldHTML>
	<searchFieldHTML columnName="[d]table.ud.lastModifiedDate">
		<div class="pt-3"></div>
	</searchFieldHTML>

	<fnrender columnIndex="2"> 
		return '<liferay-ui:message key="AFFILIATE_NAME" /> : '+row['userId'];
	</fnrender>
	<fnrender columnIndex="4"> 
		return  '<a href="#" onclick="return createRenderUrl(\''+row['documentIndex']+'\')">'+row['document']+'</a>';
	</fnrender>
	
	<fnrender columnIndex="6"> 
		if(row['verificationStatus']=="Verified"){
          	return row['verifiedBy'];
       	}else{
      		return '';
       	}
	</fnrender>
	<fnrender columnIndex="7"> 
		return  '<a href="#" onclick="return downloadFile(\''+row['documentIndex']+'\')">Download Doc</a>';
	</fnrender>
	<fnrender columnIndex="10"> 
		return toDateTimeFormat(row['createdDate']);
	</fnrender>
	<fnrender columnIndex="11"> 
		return toDateTimeFormat(row['lastModifiedDate']);
	</fnrender>
	
	<actionHTML> 
		<alepo-core:button id="add-button" class="add-button float-right" iconClass="fa-solid fa-plus btn-icon mr-1" languageKey="Add" onclick="addDocuments();" dependson="add"></alepo-core:button>
		<alepo-core:span dependson="deletecheckbox">
			<alepo-core:button id="oTableAffiliateDocument_delete-button" iconClass="fa-regular fa-trash-can btn-outline-icon"  languageKey="USERDOCUMENTS_DELETE" class="delete-button float-right" onClick="deleteuserDocument();" style="display: none;" />
		</alepo-core:span>
	</actionHTML>
</alepo-datatable:datatable>