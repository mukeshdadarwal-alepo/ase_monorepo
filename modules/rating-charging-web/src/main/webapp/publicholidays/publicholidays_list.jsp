<jsp:directive.include file="../init.jsp" />

<%
	String mode = request.getParameter("CMD");

	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setParameter("mvcPath", "/publicholidays/publicholidays_form.jsp");
	addURL.setParameter("CMD", "publicHolidaysForm");
	addURL.setParameter("ENTITY",PublicHolidays.class.getName());
	addURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	editURL.setParameter("mvcPath", "/publicholidays/publicholidays_form.jsp");
	editURL.setParameter("CMD","edit");
	editURL.setParameter("ENTITY",PublicHolidays.class.getName());
	editURL.setWindowState(LiferayWindowState.POP_UP);
%>

<script type="text/javascript">
	function returnRenderURL(recId, holidayTitle)
	{
		var holidayPolicyIndex = document.getElementById('holidayPolicyIndex').value;
		var URL = '<%=editURL%>' ;
		URL = URL +'&recId=' +recId ;
		URL = URL +'&recordId=' +holidayPolicyIndex;
		var return_url = 'onclick="modalPopup(\'<liferay-ui:message key="PUBLIC_HOLIDAYS_INFORMATION"/>\',\'' + URL + '\',\'380\',\'380\')"';
		return "<a href='javascript:;;' "+return_url +">"+ holidayTitle+ "</a>";
	}
	
	function addPublicHolidays()
	{	
		var holidayPolicyIndex = document.getElementById('holidayPolicyIndex').value;
		var url = "<%= addURL%>";
		url = url +'&recordId=' +holidayPolicyIndex;
		modalPopup('<liferay-ui:message key="PUBLIC_HOLIDAYS_INFORMATION"/>',url,'380','380');
	}
	
	function getHolidayPolicyIndex(formId, data){
		var holidayPolicyIndex = $("#holidayPolicyIndex").val() == "" ? "-1" : $("#holidayPolicyIndex").val();
		data['appFilter']="table.publicHolidays.holidayPolicyIndex:"+ holidayPolicyIndex;
	}
	
</script>
<alepo-datatable:datatable tableIdentifier="oTablePublicHolidays"	
	datatableColumns="
		checkbox,
		table.publicHolidays.publicHolidayIndex,
		table.publicHolidays.holidayTitle,
		[d]table.publicHolidays.holidayDate,
		table.publicHolidays.holidayPolicyIndex"
	queryId="PUBLICHOLIDAYS.LIST" 	
	languageKeyPrefix="PUBLICHOLIDAYS"
	entityClass="<%=PublicHolidays.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	beforecallbackfunction="getHolidayPolicyIndex"	
	deleteCMD="deletePublicHolidays"
	hiddenColumnsIndex="1,4"
	deleteKeyColumnIndex="1"
	addVisible="false"
	deleteVisible="true" showUpdateLink="false" addUpdateWithPopup="false" >	
	
	<fnrender columnIndex="2"> 
		return returnRenderURL(row['publicHolidayIndex'],row['holidayTitle']);
	</fnrender>
	
	<fnrender columnIndex="3">
		var holidayDate = row['holidayDate'] ;
		try{
		 holidayDate = row['holidayDate'].split(' ')[0];
		}catch(e){} 
		return  holidayDate ;
	</fnrender>
	
	<actionHTML>
		<%if(mode.equals("form")){%>
			<button type="button" id="add-button" class="add-button float-right" onclick="addPublicHolidays();" disabled dependson="add-publicholidays-button">
              <i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key="PUBLICHOLIDAY_ADD"/>
            </button>
		<%}else{ %>
			<button type="button" id="add-button" class="add-button float-right" onclick="addPublicHolidays();" dependson="add-publicholidays-button">
              <i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key="PUBLICHOLIDAY_ADD"/>
            </button>
		<%}%>
	</actionHTML>
	
</alepo-datatable:datatable>