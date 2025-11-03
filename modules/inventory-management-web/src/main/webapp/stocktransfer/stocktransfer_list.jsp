
<jsp:directive.include file="../init.jsp" />

<script type="text/javascript">
var transferTypeMap = new Map();
<%
    ResourceURL generateStockNote = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	generateStockNote.setParameter("CMD", "generateStockTransferNote");
	generateStockNote.setParameter("generateOperation", "generateOperation");
	generateStockNote.setParameter("downloadRequest", "downloadRequest");
	generateStockNote.setParameter("fileName", "fileName");
	generateStockNote.setParameter("responseAttribute", "pdfFile");
	String serviceProviderName;
	String webId = company.getWebId();
	if (webId != null) {
	    StringBuilder builder = new StringBuilder();
	    int dotIndex = webId.indexOf('.');
	    if (dotIndex > 0) {
	        builder.append(webId, 0, dotIndex);
	    } else {
	        builder.append(webId);
	    }
	    builder.append("ISP");
	    serviceProviderName = builder.toString();
	} else {
		serviceProviderName = "rootISP";
	}
	PortletURL sendStockNoteMail = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	sendStockNoteMail.setParameter("CMD", "sendStockNoteMail");
	
	Map<String, String> transferTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "StockTransferType");
	Set<Map.Entry<String,String>> transferTypeSet = transferTypeMap.entrySet();
	for(Map.Entry<String,String> entry:transferTypeSet){
	%>
		transferTypeMap.set('<%=HtmlUtil.escape(entry.getKey()) %>','<%=HtmlUtil.escape(entry.getValue())%>');
	<%}
	String pushVariables="appFilter=1:1";
	String affiliateName="";
	boolean isAffiliate=false;
	if(LiferayExtensionHelper.getLoggedInAffiliateIndex()>0){
	    Affiliates affiliate=AffiliatesLocalServiceUtil.getAffiliates(LiferayExtensionHelper.getLoggedInAffiliateIndex());
	    affiliateName=affiliate.getAffiliateName();
        pushVariables+=",table.STOCKTRANSFERNOTES.TRANSFERFROM:"+affiliateName+",table.STOCKTRANSFERNOTES.TRANSFERTO:"+affiliateName+":or";
	    isAffiliate=true;		
	}
	PortletURL acceptRejectActionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	acceptRejectActionURL.setParameter("CMD", "ACTION"); 
	
	Map<String, String> transferStatusMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "TransferStatus");
	String[] statusOnList = new String[]{"0","2","3","4","7"};
	Map<String, String> inventoryStatusMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "InventoryStatus");
	Map<String,String> statusList = new HashMap<String,String>();
	for(String key:statusOnList){
		statusList.put(key,inventoryStatusMap.get(key));
	}
	
	 Map<String,String>  affiliateMap=new LinkedHashMap<String,String>();
	 String searchColumns="";
	 if(!isAffiliate) {
	 affiliateMap.put(serviceProviderName, serviceProviderName);	 	
		/*List<Affiliates> affiliateList = AffiliatesLocalServiceUtil.getAffiliateses(0, 
		        AffiliatesLocalServiceUtil.getAffiliatesesCount());
		for (Affiliates affiliates: affiliateList)
		{
			affiliateMap.put(affiliates.getAffiliateName(),affiliates.getAffiliateName());
		}
		*/
		    searchColumns+="table.StockTransferNotes.TRANSFERFROM,";
			searchColumns+="table.StockTransferNotes.TRANSFERTO,";
	}
	searchColumns+="table.StockTransferNotes.STATUS,";
	searchColumns+="[d]table.STOCKTRANSFERNOTES.CREATIONTIME";
	
	PortletURL affListURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	affListURL.setParameter("mvcPath", "/stocktransfer/affiliates_popup.jsp");
	affListURL.setParameter("CMD", "affiliateList");	
	affListURL.setWindowState(LiferayWindowState.POP_UP);	
	affListURL.setParameter("affiliateDisplayELE", "#transferFromAffiliates");
	
	PortletURL affListURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	affListURL2.setParameter("mvcPath", "/stocktransfer/affiliates_popup.jsp");
	affListURL2.setParameter("CMD", "affiliateList");	
	affListURL2.setWindowState(LiferayWindowState.POP_UP);	
	affListURL2.setParameter("affiliateDisplayELE", "#transferTo");
%>
</script>


<alepo-datatable:datatable tableIdentifier="oTableStockTransferNotes"  
  datatableColumns="
    checkBox,
    table.STOCKTRANSFERNOTES.NOTEINDEX,
    table.STOCKTRANSFERNOTES.TRANSFERTYPE,
    [d]table.STOCKTRANSFERNOTES.CREATIONTIME,
    table.STOCKTRANSFERNOTES.CREATEDBY,
    [d]table.STOCKTRANSFERNOTES.ISSUEDWHEN,
    table.STOCKTRANSFERNOTES.ISSUEDBY,
    table.STOCKTRANSFERNOTES.TRANSFERFROM,
    table.STOCKTRANSFERNOTES.TRANSFERTO,
    table.STOCKTRANSFERNOTES.REMARK,
    download,
    sendMail,
	table.STOCKTRANSFERNOTES.STATUS,
	null"
	searchColumns="<%=searchColumns%>"
	queryId="STOCKTRANSFERNOTES.LIST"   
	pushVariables="<%=pushVariables%>"
	sortedColumnIndex="5"
	aaSorting='[[5, "desc" ]]'
	languageKeyPrefix="STOCKTRANSFERNOTES"
	entityClass="<%=StockTransferNotes.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addVisible="false"
	deleteVisible="false"
	hiddenColumnsIndex="1,3,4">
	
  <fnrender columnIndex="2">
    return transferTypeMap.get(row['TRANSFERTYPE']);
  </fnrender>
	
	   <searchFieldHTML columnName="table.StockTransferNotes.TRANSFERFROM">
	   <div class="input-group">
			<select id="transferFromAffiliateCheck"  style="display:none;">
						<option value="in">In</option>
			</select>
			<alepo-core:buttonsearch id="transferFromAffiliates" buttonId="affiliate-TRANSFERFROM-search"  buttonClass="" readOnly="readonly" name="table.StockTransferNotes.TRANSFERFROM" searchcondition="transferFromAffiliateCheck" popuptitle="SELECT_AFFILIATE" modalurl="<%=affListURL.toString()%>" popupwidth="700" popupheight="600" popupId="affiliatesPopup" />
		</div>									
	 </searchFieldHTML>
  
   	<searchFieldHTML columnName="table.StockTransferNotes.STATUS">
		<select id="statusCheck"  style="display:none;">
			<option value="in">In</option>
		</select>
		<div class="form-group search-field-group input-group ">
				<select class="search" multiple="multiple" name="table.StockTransferNotes.STATUS" searchcondition="statusCheck">
				<%
				for (Map.Entry<String, String> entry : transferStatusMap.entrySet()) {				
					%>
					<option value="<%=entry.getKey()%>"><%=entry.getValue()%></option>
					<%	}
					%>
				</select> 
		</div> 		
	</searchFieldHTML>

	   <searchFieldHTML columnName="table.StockTransferNotes.TRANSFERTO">
	   <div class="input-group">
			<select id="transferToAffiliate"  style="display:none;">
				<option value="in">In</option>
			</select>
			<alepo-core:buttonsearch id="transferTo" readOnly="readonly" buttonId="affiliate-TRANSFERTO-search" buttonClass="" name="table.StockTransferNotes.TRANSFERTO" searchcondition="transferToAffiliate" popuptitle="SELECT_AFFILIATE" modalurl="<%=affListURL2.toString()%>" popupwidth="700" popupheight="600" popupId="affiliatesPopup" />
		</div>	
	  </searchFieldHTML>


  <fnrender columnIndex="10">
    return "<a href='javascript:;;' onclick=openTransferNotePopUp('"+row['NOTEINDEX']+"',this);><liferay-ui:message key="VIEW_DOWNLOAD" /></a>";
  </fnrender>
  <fnrender columnIndex="11">
    return "<a href='javascript:;;' onclick=sendStockNoteMail('"+row['NOTEINDEX']+"',this);><liferay-ui:message key="SEND_MAIL" /></a>";
  </fnrender>
  <fnrender columnIndex="12">
    return getTransferStatus(row['STATUS']);
  </fnrender>
  <fnrender columnIndex="0">
    var disabled='disabled';
    if('<%=isAffiliate %>'==='true'){
      if(row['TRANSFERTO']=='<%=affiliateName %>'){
        if(row['STATUS']==='0'){
          disabled='';
        }
      }else if(row['TRANSFERFROM']=='<%=affiliateName %>'){
        if(row['STATUS']==='2'){
          disabled='';
        }
      }
    }else{
      if(row['STATUS']=='2'){
        disabled='';
      }
	  <%if(isShowable("canChangeInTransit")){%>
			if(row['TRANSFERTO'] == '<%=serviceProviderName%>'){
				if(row['STATUS']==='0'){
					disabled='';
				}
			}
	  <%}%>
    }
	
    return '<input ' + disabled + ' type="checkbox" onclick="checkAllRev(\'deleteItem\',\'check\',\'oTableStockTransferNotes_delete-button\',\'oTableStockTransferNotes-table\');" value="' + row['NOTEINDEX'] + '" name="deleteItem" title="Only In-Transit transfer can be accepted!" >';
  </fnrender>
  <actionHTML>
      <alepo-core:button id="accept-button" class="delete-button apply-button oTableStockTransferNotes_delete-button" style="display:none;" languageKey="ACCEPT" onClick="return acceptTransfer(this);"/>
      <%if(isAffiliate) {%>
      <alepo-core:button id="reject-button" class="delete-button reject-button oTableStockTransferNotes_delete-button" style="display:none;" languageKey="REJECT" onClick="return rejectTransfer(this);"/>
      <%} %>
      <%if(!isAffiliate) {%>
		      <select id="destInventoryStatus" class="InvStatus w-25 oTableStockTransferNotes_delete-button" style="display:none;">
		      <option value="">None</option>
			  <%for(Map.Entry<String, String> entrySet : statusList.entrySet()){%>
		          	<option value="<%=entrySet.getKey()%>"><%=entrySet.getValue()%></option>
			  <%}%>
    		  </select>
    		<label class="InvStatus p-2 oTableStockTransferNotes_delete-button" style="display:none;"><liferay-ui:message key="INV_STATUS"  /></label>
    	<%} %>
    </actionHTML> 
</alepo-datatable:datatable>


<script type="text/javascript">
$(document).ready(function() {
		// Add event listener for opening and closing details
		$('#oTableStockTransferNotes-table tbody').on('click', 'td.dt-control', function() {
			var tr = $(this).closest('tr');
			var row = oTableStockTransferNotes.row(tr);
            var icon = $(this).find('i');
			if (row.child.isShown()) {
				// This row is already open - close it
				row.child.hide();
				tr.removeClass('shown');
				icon.removeClass('fa-angle-up').addClass('fa-angle-down');
			} else {
				// Open this row
				row.child(getTable(row.data())).show();
				tr.addClass('shown');
				icon.removeClass('fa-angle-down').addClass('fa-angle-up');
				loadDataTable(row.data());
			}
		});
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });	
	});
function openTransferNotePopUp(noteIndex,ele){
	window.open('<%=generateStockNote%>&noteIndex='+noteIndex+'&userId=<%=user.getScreenName()%>');
	return false;
}

function sendStockNoteMail(noteIndex,ele){
	var downlading;
	$.ajax({
		type: "POST",
		url: '<%=sendStockNoteMail.toString()%>',
	//	async:   false,
		dataType: 'json',
		data: {'noteIndex':noteIndex, 'userId' : '<%=user.getScreenName()%>'},
		beforeSend: function(){
			downloading = $(ele).html();
			$(ele).html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
		},
		success: function(data)
		{
			var msgString='';
			if(data.additional && data.additional.additionalAttributes){
				msgString+='Mail added to queue';	
			}else{
				msgString+='Mail added to queue';
			}
			showSuccessAlert('oTableStockTransferNotes-list', msgString, 10000);
			$(ele).html(downloading);
		},
		error: function(data)
		{
			$(ele).html(downloading);
		}
	});
}


		function acceptTransfer(ele) 
		{
			  var transferIndexArray = new Array();
			  transferIndexArray = getSelectedTransfer();
			  var destInventoryStatus=0;
			  <%if(!isAffiliate){%>
			//If it is admin , ask for destination status.	
			  		$('.portlet-msg-error').remove();				  
				  if($('#destInventoryStatus').val()==''){
					  	var errmsg='Please select inventory status to mark!';
						showErrorAlert('oTableStockTransferNotes-list', errmsg);
						return false;
				  }
				  destInventoryStatus=$('#destInventoryStatus').val();
			  <%}%>
				  
			  if(transferIndexArray.length > 0)
			  {
			    var acceptActionURL = '<%=acceptRejectActionURL.toString()%>' +
			          '&transferIndex=' + transferIndexArray;
			     acceptActionURL=acceptActionURL.replace('ACTION','acceptTransfer');
				 executeTransferAcceptOrReject(acceptActionURL,ele,destInventoryStatus);
			  }
			  else
			    return false;
		}
		
		function rejectTransfer(ele) 
		{
			  var transferIndexArray = new Array();
			  transferIndexArray = getSelectedTransfer();
			  if(transferIndexArray.length > 0)
			  {
			    var rejectActionURL = '<%=acceptRejectActionURL.toString()%>' +
			          '&transferIndex=' + transferIndexArray;
			      rejectActionURL=rejectActionURL.replace('ACTION','rejectTransfer');
				  executeTransferAcceptOrReject(rejectActionURL,ele,0);
			  }
			  else
			    return false;
		}
		
		function executeTransferAcceptOrReject(acceptURL,ele,destInventoryStatus){
			$.ajax({
				type: "POST",
				url: acceptURL,
				dataType: 'json',
				data: {'destInventoryStatus':destInventoryStatus},
				beforeSend: function(){
					downloading = $(ele).html();
					$(ele).html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
					$('.portlet-msg-error').remove();
					$('.portlet-msg-success').remove();
				},
				success: function(data)
				{
					var msgString='';
					if(data.statusCode==0){
							msgString +=data.statusText;
							showSuccessAlert('oTableStockTransferNotes-list', msgString);
					}else{
						msgString +=data.statusText;
						showErrorAlert('oTableStockTransferNotes-list', msgString);
					}					
					$(ele).html(downloading);
					oTableStockTransferNotes.draw(true);
				},
				error: function(data)
				{
					$(ele).html(downloading);
				}
			});
		}
		
		function getSelectedTransfer()
		{
			var tempArray = new Array();
			var index = 0;
			
			var items = document.getElementsByName("deleteItem");
			
			for (i = 0; i < items.length; i++)
			{
				if(items[i].checked)
				{
					var src = items[i].value;
					tempArray[index++] = src;
				}
			}
			return tempArray;
		}
		
		var transferStatusMap = new Map();
		function getTransferStatus(transferKey) 
		{
			<%	
			Set<String> transferStatusKeySet = transferStatusMap.keySet();
			Iterator<String> setIterator = transferStatusKeySet.iterator();
			while(setIterator.hasNext()) 
			{
				String key = setIterator.next();
				String value = transferStatusMap.get(key);
			%>
				transferStatusMap.set('<%=key%>','<%=value %>');
			<%	}	
			%>
			return transferStatusMap.get(transferKey);
		}
 
	

	function getTable(row) {
        var str = "";
        str = str + "<table id='alepo-transfer-history-table-" + row['NOTEINDEX'] + "' class='display' >";
        str = str + "<thead>";
        str = str + "	<tr class='portlet-section-header results-header'>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="SR_NO" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="STOCKTRANSFERID" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="STATUS" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="TRANSACTIONDATE" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="PERFORMEDBY" />";
        str = str + "</th>";
        str = str + "</tr>";
        str = str + "</thead>";
        str = str + "<tbody>";
        str = str + "<tr class='odd'>";
        str = str + "<td colspan='14' class='dataTables_empty' >Loading data from server</td>";
        str = str + "</tr>";
        str = str + "</tbody>";
        str = str + "</table>";
        return str;
    }
	function loadDataTable(row){
		oTableChildMbrUsers = jQuery('#alepo-transfer-history-table-'+row['NOTEINDEX']).DataTable({
	        'processing': true,
	        'serverSide': true,
	        'colReorder': true,
	        'pagingType': 'numbers',
	        'dom': '<"alptabletop">r<"alptablewrapper"t>ip<"alptablebottom">',
	        'autoWidth': false,
	        'sTaglibTable': 'true',
	        'ajax': {
	            'url': '<%=cleanResourceURL.toString()%>',
	            'type': 'POST',
	            'data': function(data, callback) {
	                data['processorType'] = 'com.alepo.se.administrator.datatable.list.DataTableAjaxProcessor';
	                data['queryId'] = 'stockTransferHistory.list';
	                data['appFilter'] = 'table.stockTransferHistory.stockTransferid:'+row['NOTEINDEX'];
	                return data;
	            }
	        },
	        'drawCallback': function(settings) {
	            var api = this.api();
	        },
	        'columnDefs': [{
	            'targets': 0,
	            'visible': true,
	            'orderable': false
	        },{
	            'targets': 1,
	            'visible': false,
	            'orderable': false
	        },{
	            'targets': 2,
	            'visible': true,
	            'orderable': true
	        },{
	            'targets': 3,
	            'visible': true,
	            'orderable': false
	        },{
	            'targets': 4,
	            'visible': true,
	            'orderable': false
	        }
			],
			'columns': [{
	            'data': 'id',
	            'name': 'table.stockTransferHistory.id',
	            'title': 'Sr.No.'
	        },
	        {
	            'data': 'stockTransferid',
	            'name': 'table.stockTransferHistory.stockTransferid',
	            'title': 'StockTransferId'
	        },
	        {
	            'data': 'status',
	            'name': 'table.stockTransferHistory.status',
	            'title': 'Status',
				'render': function (  data, type, row  ) { return getTransferStatus(data); }
	            
	        },
	        {
	            'data': 'transactionDate',
	            'name': 'table.stockTransferHistory.transactionDate',
	            'title': 'Transaction Date',
	        },
	        {
	            'data': 'SERVICEOPTIONNAME',
	            'name': 'table.stockTransferHistory.performedBy',
	            'title': 'Performed By',
	        }]
	    });
	}
	</script>