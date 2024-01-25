<%@ include	file="../init.jsp"%>

<%
    
    actionURL2.setParameter("CMD", "delete");
	actionURL2.setParameter("ENTITY", UserDocuments.class.getName());
	
    actionURL.setParameter("CMD", "delete");
	actionURL.setParameter("ENTITY", UserDocuments.class.getName());
	String checkBox1 = "<input type='checkbox' name='check' onClick='" + "checkAll(this);'/>";
	
	String userIndex = request.getParameter("recId");
	
	ResourceURL downloadURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	downloadURL.setParameter("mvcPath", ""); //TODO :Check and add for mvcPath
	downloadURL.setParameter("CMD", "downloadFile");
	
	renderURL.setParameter("mvcPath", "/affiliates/userdocuments_edit.jsp");
	renderURL.setParameter("CMD", "edit");
	renderURL.setParameter("ENTITY", UserDocuments.class.getName());
	renderURL.setWindowState(LiferayWindowState.POP_UP);
%>
<script type="text/javascript">
		
		function onSuccessExecute(data){		
			oTableAffiliateDocument.draw(true);	
			$('#reload-account-summary').click();		
		}
		
		
		function details(obj,documentIndex,description){
			var nTr = obj.parentNode.parentNode;
	       if ( obj.src.match('minus') )
	       {
	           /* This row is already open - close it */
	           obj.src = "/wintersky-theme/images/ase/plus.png";
	           oTableAffiliateDocument.fnClose( nTr );
	           var aData = oTableAffiliateDocument.fnGetData( nTr );
	       }
	       else
	       {
	           obj.src = "/wintersky-theme/images/ase/minus.png";
	           var aData = oTableAffiliateDocument.fnGetData( nTr );			
	           oTableAffiliateDocument.fnOpen( nTr, getTable(aData), 'details' );		   
	       }
		
		}
		function createRenderUrl(documentId){
			modalPopup("<liferay-ui:message key='USERDOCUMENTS_UPDATE' />",'<%=renderURL%>&documentIndex='+documentId);
			return false;
		}
		
			
		function downloadFile(fileIndex){
			window.open('<%=downloadURL%>&documentIndex='+fileIndex)
			return false;
		}
		function getTable(aData){		 
			    var sOut = '<table cellpadding="5" cellspacing="0" border="0" style="padding-left:50px;">';
			    sOut += '<tr><td><liferay-ui:message key="USERDOCUMENTS_DESCRIPTION" />: </td><td>'+row['description']+'</td></tr>';
			    sOut += '</table>';		     
			    return sOut;
		}
		
		function userFilter(formId, data){
			<% if(userIndex!=null && !userIndex.trim().equals("")){%>
				data['appFilter']= "table.parentuser.userIndex:<%=userIndex%>";
			<% } %>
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
	queryId="userdocument.list" 
	languageKeyPrefix="USERDOCUMENTS_LIST"
	entityClass="<%=UserDocuments.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	deleteKeyColumnIndex="1"
	aaSorting="[[ 1, 'asc' ]]"
	hidddenColumnsIndex="1,2,8,9,10,11,12,13"
	beforecallbackfunction="userFilter"
	addVisible="false"
	usePostMethod="true" >
	<fnrender columnIndex="2"> 
		return '<liferay-ui:message key="AFFILIATE_NAME" /> : '+row['userId'];
	</fnrender>
	<fnrender columnIndex="3"> 
		return  '<a href="#" onclick="return createRenderUrl(\''+row['documentIndex']+'\')">'+row['documentType']+'</a>';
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
	<fnrender columnIndex="14"> 
		return '<img class="expand" src="/wintersky-theme/images/ase/plus.png" onclick="details(this,'+row['documentIndex']+')">';
	</fnrender>
	<actionHTML> 
		<alepo-core:span dependson="deletecheckbox">
			<input   class="delete-button" type="Button" style="display: none;"	value="<liferay-ui:message key="USERDOCUMENTS_DELETE"/>" onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL2.toString()%>', oTableAffiliateDocument,'','','json');" />	 
		</alepo-core:span>
	</actionHTML>
</alepo-datatable:datatable>
