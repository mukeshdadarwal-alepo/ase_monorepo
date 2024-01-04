<%@page import="com.liferay.portal.kernel.util.HtmlUtil"%>
<%@page import="java.util.Map.Entry"%>
<%@page import="java.util.Map"%>
<%@page import="com.alepo.product.ase.service.SystemConfigurationsLocalServiceUtil"%>
<jsp:directive.page import="com.liferay.portal.kernel.util.HttpUtil"/>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import= "com.alepo.product.ase.common.utils.LiferayExtensionHelper"/>
<jsp:directive.page	import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor" />
<jsp:directive.page import="com.alepo.product.ase.service.CustomQueryLocalServiceUtil"/>
<jsp:directive.page import="java.util.List"/>
<jsp:directive.page import="java.util.ArrayList"/>
<script type="text/javascript">
var transferTypeMap = new Map();
<%
	String strutsPath="/ase/stocktransfer_view";
    ResourceURL generateStockNote = renderResponse.createResourceURL();
	generateStockNote.setParameter("CMD", "generateStockTransferNote");
	generateStockNote.setParameter("struts_action", strutsPath);
	generateStockNote.setParameter("generateOperation", "generateOperation");
	generateStockNote.setParameter("downloadRequest", "downloadRequest");
	generateStockNote.setParameter("fileName", "fileName");
	generateStockNote.setParameter("responseAttribute", "pdfFile");
	
	String serviceProviderName=PropsUtil.get("ServiceProviderName");
	PortletURL sendStockNoteMail = renderResponse.createActionURL();
	sendStockNoteMail.setParameter("CMD", "sendStockNoteMail");
	sendStockNoteMail.setParameter("struts_action", strutsPath);
	
	Map<String, String> transferTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "StockTransferType");
	Set<Entry<String,String>> transferTypeSet = transferTypeMap.entrySet();
	for(Entry<String,String> entry:transferTypeSet){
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
	PortletURL acceptRejectActionURL = renderResponse.createActionURL();
	acceptRejectActionURL.setParameter("struts_action", strutsPath);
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
	
	PortletURL affListURL = renderResponse.createRenderURL();
	affListURL.setParameter("struts_action", strutsPath);
	affListURL.setParameter("CMD", "affiliateList");	
	affListURL.setWindowState(LiferayWindowState.POP_UP);	
	affListURL.setParameter("affiliateDisplayELE", "#transferFromAffiliates");
	
	PortletURL affListURL2 = renderResponse.createRenderURL();
	affListURL2.setParameter("struts_action", strutsPath);
	affListURL2.setParameter("CMD", "affiliateList");	
	affListURL2.setWindowState(LiferayWindowState.POP_UP);	
	affListURL2.setParameter("affiliateDisplayELE", "#transferTo");
%>
</script>

<alepo-datatable:datatable tableIdentifier="oTableStockTransferNotes"  
  datatableColumns="
	details,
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
    checkBox"
  searchColumns="<%=searchColumns%>"
  queryId="STOCKTRANSFERNOTES.LIST"   
  pushVariables="<%=pushVariables%>"
  sortedColumnIndex="5"
  aaSorting='[[5, "desc" ]]'
  languageKeyPrefix="STOCKTRANSFERNOTES"
  entityClass="<%=StockTransferNotes.class.getName()%>"
  addVisible="false"
  deleteVisible="false"
  hidddenColumnsIndex="1,3,4">
  <fnrender columnIndex="0"> 
  return '<img class="expand" src="/wintersky-theme/images/ase/plus.png"	onclick="details(this,'+oObj.aData[1]+')">';
  </fnrender>
  <fnrender columnIndex="2">
    return transferTypeMap.get(oObj.aData[2]);
  </fnrender>
	
	   <searchFieldHTML columnName="table.StockTransferNotes.TRANSFERFROM">
	   <select id="transferFromAffiliateCheck"  style="display:none;">
					 <option value="in">In</option>
		</select>
		 <input class="search" readonly="readonly" id="transferFromAffiliates" type="text" value="" name="table.StockTransferNotes.TRANSFERFROM"   searchcondition="transferFromAffiliateCheck" />
		<input id="affiliate-TRANSFERFROM-search" class="search-button" type="button" value="&nbsp;" onclick="javascript:modalPopup('Select Affiliate','<%=affListURL%>');"/>									
	 </searchFieldHTML>
  
   	<searchFieldHTML columnName="table.StockTransferNotes.STATUS">
				<select id="statusCheck"  style="display:none;">
					 <option value="in">In</option>
				</select>
		<select class="search" multiple="multiple" name="table.StockTransferNotes.STATUS" searchcondition="statusCheck" style="max-width:256px;width:150px;">
		 <%
		  for (Entry<String, String> entry : transferStatusMap.entrySet()) {				
              %>
			<option value="<%=entry.getKey()%>"><%=entry.getValue()%></option>
			<%	}
			%>
		</select>		
	</searchFieldHTML>

	   <searchFieldHTML columnName="table.StockTransferNotes.TRANSFERTO">
	   <select id="transferToAffiliate"  style="display:none;">
					 <option value="in">In</option>
		</select>
		<input class="search" readonly="readonly" id="transferTo" type="text" value="" searchcondition="transferToAffiliate" name="table.StockTransferNotes.TRANSFERTO"/>		
		<input id="affiliate-TRANSFERTO-search" class="search-button" type="button" value="&nbsp;" onclick="javascript:modalPopup('Select Affiliate','<%=affListURL2%>');"/>		
	  </searchFieldHTML>


  <fnrender columnIndex="10">
    return "<a href='javascript:;;' onclick=openTransferNotePopUp('"+oObj.aData[1]+"',this);><liferay-ui:message key="VIEW_DOWNLOAD" /></a>";
  </fnrender>
  <fnrender columnIndex="11">
    return "<a href='javascript:;;' onclick=sendStockNoteMail('"+oObj.aData[1]+"',this);><liferay-ui:message key="SEND_MAIL" /></a>";
  </fnrender>
  <fnrender columnIndex="12">
    return getTransferStatus(oObj.aData[12]);
  </fnrender>
  <fnrender columnIndex="13">
    var disabled='disabled';
    if('<%=isAffiliate %>'=='true'){
      if(oObj.aData[8]=='<%=affiliateName %>'){
        if(oObj.aData[12]=='In-Transit'){
          disabled='';
        }
      }else if(oObj.aData[7]=='<%=affiliateName %>'){
        if(oObj.aData[12]=='Rejected'){
          disabled='';
        }
      }
    }else{
      if(oObj.aData[12]=='Rejected'){
        disabled='';
      }
	  <%if(isShowable("canChangeInTransit")){%>
			if(oObj.aData[8] == '<%=serviceProviderName%>'){
				if(oObj.aData[12]=='In-Transit'){
					disabled='';
				}
			}
	  <%}%>
    }
	
    return '<input '+disabled+'  type="checkbox" onclick="checkAllRev();" value="'+ oObj.aData[1] +'" name="deleteItem" title="Only In-Transit transfer can be accepted!" >'; 
  </fnrender>
  <actionHTML>
      <alepo-core:button id="accept-button" class="delete-button apply-button" style="display:none;" languageKey="ACCEPT" onClick="return acceptTransfer(this);"/>
      <%if(isAffiliate) {%>
      <alepo-core:button id="reject-button" class="delete-button reject-button" style="display:none;" languageKey="REJECT" onClick="return rejectTransfer(this);"/>
      <%} %>
      <%if(!isAffiliate) {%>
		      <label class="delete-button" style="display:none;padding-left: 0px !important;background: none !important"><liferay-ui:message key="INV_STATUS"  /></label>
		      <select id="destInventoryStatus" class="delete-button" style="display:none;padding-left: 0px !important;background: none !important">
		      <option value="">None</option>
			  <%for(Entry<String, String> entrySet : statusList.entrySet()){%>
		          	<option value="<%=entrySet.getKey()%>"><%=entrySet.getValue()%></option>
			  <%}%>
    			</select>
    	<%} %>
    </actionHTML> 
</alepo-datatable:datatable>

<script type="text/javascript">
 jQuery(document).ready(function(){		
		$("select[name=table.StockTransferNotes.STATUS]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });	
   });	

function openTransferNotePopUp(noteIndex,ele){
	window.open('<%=generateStockNote%>&noteIndex='+noteIndex+'&userId=<%=user.getScreenName()%>');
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
			$(ele).html('<span class="processing">&nbsp;</span>');
		},
		success: function(data)
		{
			var msgString='';
			if(data.additional && data.additional.additionalAttributes){
				msgString+='<span class="response portlet-msg-success">Mail added to queue</span>';	
			}else{
				msgString+='<span class="response portlet-msg-success">Mail added to queue</span>';
			}
			$("#oTableStockTransferNotes-list").before(msgString);
			$(ele).html(downloading);
			$('.response').fadeOut(10000);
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
						$("#oTableStockTransferNotes-list").before('<span class="response portlet-msg-error">Please select inventory status to mark!</span>');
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
					$(ele).html('<span class="processing">&nbsp;</span>');
					$('.portlet-msg-error').remove();
					$('.portlet-msg-success').remove();
				},
				success: function(data)
				{
					var msgString='<span class="response portlet-msg-success"> ';
					if(data.statusCode==0){
							msgString +=data.statusText+'</span>';
					}else{
						msgString ='<span class="response portlet-msg-error">'+data.statusText+'</span>';
					}					
					$("#oTableStockTransferNotes-list").before(msgString);
					$(ele).html(downloading);
					oTableStockTransferNotes.fnDraw(true);
					$('.response').fadeOut(10000);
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
 
	function details(obj, stockTransferIndex) {
        var nTr = obj.parentNode.parentNode;
        if (obj.src.match('minus')) {
            /* This row is already open - close it */
            obj.src = "/wintersky-theme/images/ase/plus.png";
            oTableStockTransferNotes.fnClose(nTr);
            var aData = oTableStockTransferNotes.fnGetData(nTr);
        } else {
            obj.src = "/wintersky-theme/images/ase/minus.png";
            var aData = oTableStockTransferNotes.fnGetData(nTr);
            oTableStockTransferNotes.fnOpen(nTr, getTable(stockTransferIndex), 'details');
            loadDataTable(stockTransferIndex);
        }
    }
	function getTable(stockTransferIndex) {
        var str = "";
        str = str + "<table id='alepo-transfer-history-table-" + stockTransferIndex + "' class='display' >";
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
	function loadDataTable(stockTransferIndex) {
        var oTableChildMbrUsers;
        var searchColumnsChild = '';
        var searchValuesChild = '';
        var searchConditionsChild = '';
        //code to start data Table

        TableToolsInit.sSwfPath = swfPath;
        TableToolsInit.oFeatures.bPrint = false;
        TableToolsInit.oFeatures.bCopy = false;
        TableToolsInit.oFeatures.bXls = false;
        oTableChildMbrUsers = jQuery('#alepo-transfer-history-table-' + stockTransferIndex + '').dataTable({
            "bProcessing": true,
            "bServerSide": true,
            "sAjaxSource": serverProcessingPath,
            "fnServerData": function(sSource, aoData, fnCallback) {
                aoData.push({
                    "name": "processorType",
                    "value": '<%=SQLTableAjaxProcessor.class.getName()%>'
                }, {
                    "name": "queryId",
                    "value": "stockTransferHistory.list"
                }, {
                    "name": "appFilter",
                    "value": 'table.stockTransferHistory.stockTransferid:' + stockTransferIndex
                }, {
                    "name": "ADD_NO_SELECT",
                    "value": "ADD_NO_SELECT"
                });
                jQuery.getJSON(sSource, aoData, function(json) {
                    fnCallback(json);
                });
            },
            "sPaginationType": "full_numbers",
            "sDom": 'rRt',
            "iDisplayLength": 1000,
            "bAutoWidth": false,
            "aaSorting": [[3, "asc"]],
            "aoColumnDefs": [{
                "sName": "table.stockTransferHistory.id",
                "bVisible": true,
                "bSortable": false,
                "aTargets": [0]
            }, {
                "sName": "table.stockTransferHistory.stockTransferid",
                "bVisible": false,
                "bSortable": false,
                "aTargets": [1]
				
            }, {
                "sName": "table.stockTransferHistory.status",
                "bVisible": true,
                "bSortable": true,
                "aTargets": [2],
				"fnRender": function(oObj) {
                    return getTransferStatus(oObj.aData[2]);
                }
            }, {
                "sName": "table.stockTransferHistory.transactionDate",
                "bVisible": true,
                "bSortable": false,
                "aTargets": [3]
            }, {
                "sName": "table.stockTransferHistory.performedBy",
                "bVisible": true,
                "bSortable": false,
                "aTargets": [4]
            }]
        });
        // code end to populate dataTable
    }</script>