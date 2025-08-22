<jsp:directive.include file="../init.jsp" />
<%@page import="com.liferay.portal.kernel.model.Layout"%>
<%@page import="com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil"%>
<%@page import="com.alepo.se.taglib.datatable.SearchCriteriasHelper"%>
<%@page import="java.util.LinkedHashMap"%>


<%
   
    Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    String currencySymbol = constantsMap.get("CurrencySymbol");
    String userIndex = ParamUtil.getString(request, "userIndex");
    String searchColumns = "";
    Map<String, String> paramOption1 = ConfUtil.getInstance().getConfiguration("admin", "", "UserCategory");
    Map<String, String> statusMap = new LinkedHashMap<String,String>();
    statusMap.put("0","Cancelled");
    statusMap.put("1","Others");
     .put("2","Transferred");
    statusMap.put("pending","Pending");
    statusMap.put("paid","Paid");
    statusMap.put("partiallypaid","Partially Paid");
    statusMap.put("overdue","Overdue");
    
	boolean isFromCust360 = GetterUtil.getBoolean(ParamUtil.getString(request, "from360"),false);
        searchColumns = "table.b.UserId,table.a.BillIndex,[d]table.a.CreateDate,table.a.status";
    
    ResourceURL downloadURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	downloadURL.setParameter("CMD", "downloadFile");

	PortletURL openAllocatePaymentPopup = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    openAllocatePaymentPopup.setParameter("mvcPath", "/viewinvoice/paymentallocation_list.jsp");
	openAllocatePaymentPopup.setParameter("CMD", "allocatePaymentPopup"); 
	openAllocatePaymentPopup.setWindowState(LiferayWindowState.POP_UP);
    
	
	ResourceURL sendEmailURL = PortletURLFactoryUtil.create(portletRequest, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE, Copy.NONE);
	sendEmailURL.setParameter("CMD", "sendInvoice");
	sendEmailURL.setParameter("templateName","invoice.rptdesign");
	String currencyPattern = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Constants", "currencyFormat");
    Log logger = LogFactoryUtil.getLog(Bills.class);
    JSONArray billsJsonArray = JSONFactoryUtil.createJSONArray();
    try
    {
        DynamicQuery dynamicQuery = BillsLocalServiceUtil.dynamicQuery();
        if (request.getParameter("userIndex") != null)
        {
            dynamicQuery.add(RestrictionsFactoryUtil.eq("userIndex", GetterUtil.getLong(request.getParameter("userIndex"))));
        }
        List<Bills> billsList = (List) BillsLocalServiceUtil.dynamicQuery(dynamicQuery);
        for (Bills bill : billsList)
        {
            JSONObject billJson = JSONFactoryUtil.createJSONObject();
            billJson.put("billIndex", bill.getBillIndex());
            billJson.put("status",bill.getStatus());
            billsJsonArray.put(billJson);
        }
        request.setAttribute("billsJsonArray", billsJsonArray.toString());
    }
    catch (Exception e)
    {
        logger.info("Error occured : " + e.getStackTrace());
    }

	String pName = "customerview_WAR_subscribermanagement";
	Layout layout1=LayoutLocalServiceUtil.getFriendlyURLLayout(themeDisplay.getScopeGroupId(), true, "/360view");
	PortletURL pUsersURL =PortletURLFactoryUtil.create(request, "customerview_WAR_subscribermanagement", themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    pUsersURL.setWindowState(LiferayWindowState.NORMAL);
    pUsersURL.setParameter("mvcPath", "/bankcrdbview/bankcrdbview_view.jsp");
    pUsersURL.setParameter("CMD", "view");

    String currentTime = String.valueOf(System.currentTimeMillis());
%>

<script>
function pushFunctionInvoices(formId, data){
	<%if(isFromCust360){%>
		data['appFilter']= "table.b.userIndex:<%=userIndex%>";
	<%}%>
	
	console.log('pushFunctionInvoices called with data:', data);
	
	// Handle custom status filtering - check both string and array formats
	var columns = null;
	var values = null;
	
	// Try to get columns and values - handle trailing commas
	if(data['searchColumns']) {
		if(typeof data['searchColumns'] === 'string') {
			// Split by comma but handle date values that contain commas
			var colStr = data['searchColumns'];
			// Remove trailing comma if present
			if(colStr.endsWith(',')) {
				colStr = colStr.substring(0, colStr.length - 1);
			}
			columns = colStr.split(',');
		} else if(Array.isArray(data['searchColumns'])) {
			columns = data['searchColumns'];
		}
	}
	
	if(data['searchValues']) {
		if(typeof data['searchValues'] === 'string') {
			var valStr = data['searchValues'];
			// Remove trailing comma if present
			if(valStr.endsWith(',')) {
				valStr = valStr.substring(0, valStr.length - 1);
			}
			// Split carefully to preserve date values with commas
			values = [];
			var tempVal = '';
			var inDate = false;
			for(var j = 0; j < valStr.length; j++) {
				var char = valStr[j];
				if(char === '[' && valStr[j+1] === 'd' && valStr[j+2] === ']') {
					inDate = true;
				}
				if(char === ',' && !inDate) {
					values.push(tempVal);
					tempVal = '';
				} else {
					tempVal += char;
					// Check if we're at the end of a date value
					if(inDate && j > 2) {
						// Look for the pattern of date ending (two digits after colon)
						if(valStr[j-2] === ':' && !isNaN(valStr[j-1]) && !isNaN(valStr[j])) {
							// Check if next char is comma or end of string
							if(j === valStr.length - 1 || valStr[j+1] === ',') {
								inDate = false;
							}
						}
					}
				}
			}
			if(tempVal) {
				values.push(tempVal);
			}
		} else if(Array.isArray(data['searchValues'])) {
			values = data['searchValues'];
		}
	}
	
	// Process the status values
	console.log('Parsed columns:', columns);
	console.log('Parsed values:', values);
	
	if(columns && values) {
		for(var i = 0; i < columns.length; i++) {
			var column = columns[i];
			if(typeof column === 'string') {
				column = column.trim();
			}
			
			console.log('Checking column[' + i + ']:', column);
			
			if(column === 'table.a.status') {
				var statusValue = values[i];
				if(typeof statusValue === 'string') {
					statusValue = statusValue.trim();
				}
				
				console.log('Found status value at index ' + i + ':', statusValue);
				
				// Check if it's a custom status value
				if(statusValue === 'pending' || statusValue === 'paid' || 
				   statusValue === 'partiallypaid' || statusValue === 'overdue') {
					
					console.log('Custom status detected:', statusValue);
					
					// Store the original filter
					sessionStorage.setItem('customInvoiceStatusFilter', statusValue);
					
					// Change to status=1 for database query
					values[i] = '1';
					console.log('Changed values[' + i + '] to 1');
					
					// Rebuild the searchValues string with trailing comma if original had it
					var rebuiltValues = values.join(',');
					if(data['searchValues'].endsWith(',')) {
						rebuiltValues += ',';
					}
					data['searchValues'] = rebuiltValues;
					console.log('Updated searchValues to:', data['searchValues']);
					
					// Add additional filter conditions based on the status type
					var today = new Date();
					var dd = String(today.getDate()).padStart(2, '0');
					var mm = String(today.getMonth() + 1).padStart(2, '0');
					var yyyy = today.getFullYear();
					var todayStr = yyyy + '-' + mm + '-' + dd;
					
					var additionalFilter = '';
					
					switch(statusValue) {
						case 'pending':
							// Pending: unpaidAmount > 0 and dueDate >= today
							additionalFilter = ' AND a.unpaidAmount > 0 AND a.DUEDATE >= \'' + todayStr + '\'';
							break;
						case 'paid':
							// Paid: unpaidAmount = 0
							additionalFilter = ' AND a.unpaidAmount = 0';
							break;
						case 'partiallypaid':
							// Partially Paid: unpaidAmount > 0 and < total
							additionalFilter = ' AND a.unpaidAmount > 0 AND a.unpaidAmount < a.total';
							break;
						case 'overdue':
							// Overdue: unpaidAmount > 0 and dueDate < today
							additionalFilter = ' AND a.unpaidAmount > 0 AND a.DUEDATE < \'' + todayStr + '\'';
							break;
					}
					
					console.log('Additional filter:', additionalFilter);
					
					// Append the filter
					if(additionalFilter) {
						if(data['appFilter']) {
							data['appFilter'] += additionalFilter;
						} else {
							data['appFilter'] = additionalFilter.substring(5); // Remove leading ' AND '
						}
					}
					
					console.log('Modified appFilter:', data['appFilter']);
				} else {
					// Clear custom filter for standard status values
					sessionStorage.removeItem('customInvoiceStatusFilter');
				}
				break;
			}
		}
	}
	
	console.log('Final data being sent:', data);
}

jQuery(document).ready(function() {
	  $("input").remove("#delete-button");

	<%if(isFromCust360 ){%>
           $("[for='table.b.UserId']").parent().css("display", "none");
    <%}else{%>
          $("[for='table.b.UserId']").parent().css("display", "");
    <%}%>
	
	// Override the DataTable's ajax.data to intercept and modify status values
	setTimeout(function() {
		if(typeof oTableInvoices !== 'undefined' && oTableInvoices.settings) {
			var originalAjaxData = oTableInvoices.settings()[0].ajax.data;
			
			oTableInvoices.settings()[0].ajax.data = function(d) {
				// Call original function if it exists
				if(typeof originalAjaxData === 'function') {
					originalAjaxData.call(this, d);
				}
				
				console.log('Intercepting DataTable AJAX data:', d);
				
				// First check if status column is present
				var hasStatusColumn = false;
				var columns = d.searchColumns ? d.searchColumns.split(',') : [];
				for(var i = 0; i < columns.length; i++) {
					if(columns[i].trim() === 'table.a.status') {
						hasStatusColumn = true;
						break;
					}
				}
				
				// If no status column, clear the filter
				if(!hasStatusColumn) {
					console.log('No status column found, clearing custom filter');
					sessionStorage.removeItem('customInvoiceStatusFilter');
				}
				
				// Check if searchValues contains custom status
				if(d.searchValues && typeof d.searchValues === 'string' && hasStatusColumn) {
					// Parse the searchValues
					var values = d.searchValues.split(',');
					
					// Find status column
					for(var i = 0; i < columns.length; i++) {
						if(columns[i].trim() === 'table.a.status') {
							var statusValue = values[i] ? values[i].trim() : '';
							console.log('Found status value in AJAX interceptor:', statusValue);
							
							// Check for custom status values
							if(statusValue === 'pending' || statusValue === 'paid' || 
							   statusValue === 'partiallypaid' || statusValue === 'overdue') {
								
								console.log('Custom status detected, changing to 1');
								
								// Store original value
								sessionStorage.setItem('customInvoiceStatusFilter', statusValue);
								
								// Change to status=1
								values[i] = '1';
								d.searchValues = values.join(',');
								
								// Add SQL filter conditions
								var today = new Date();
								var todayStr = today.getFullYear() + '-' + 
								              String(today.getMonth() + 1).padStart(2, '0') + '-' + 
								              String(today.getDate()).padStart(2, '0');
								
								var additionalFilter = '';
								switch(statusValue) {
									case 'pending':
										// Pending: unpaidAmount > 0 and not overdue
										additionalFilter = ' AND a.unpaidAmount > 0 AND a.DUEDATE >= \'' + todayStr + '\'';
										break;
									case 'paid':
										// Paid: fully paid (unpaidAmount = 0)
										additionalFilter = ' AND a.unpaidAmount = 0';
										break;
									case 'partiallypaid':
										// Partially Paid: unpaidAmount > 0 but less than total, and NOT overdue
										additionalFilter = ' AND a.unpaidAmount > 0 AND a.unpaidAmount < a.total AND a.DUEDATE >= \'' + todayStr + '\'';
										break;
									case 'overdue':
										// Overdue: any unpaid amount (including partially paid) and past due date
										additionalFilter = ' AND a.unpaidAmount > 0 AND a.DUEDATE < \'' + todayStr + '\'';
										break;
								}
								
								if(additionalFilter) {
									d.appFilter = d.appFilter ? d.appFilter + additionalFilter : additionalFilter.substring(5);
									console.log('Added appFilter:', d.appFilter);
								}
								
								console.log('Modified searchValues:', d.searchValues);
							} else {
								// Clear filter for standard status values (0, 1, 2) or empty
								console.log('Standard status value, clearing custom filter');
								sessionStorage.removeItem('customInvoiceStatusFilter');
							}
							break;
						}
					}
				}
				
				return d;
			};
			
			console.log('DataTable AJAX interceptor installed');
		}
		
		// Add draw callback for client-side filtering
		if(typeof oTableInvoices !== 'undefined') {
			oTableInvoices.on('draw.dt', function() {
				var customFilter = sessionStorage.getItem('customInvoiceStatusFilter');
				if(customFilter) {
					console.log('Applying client-side filter for:', customFilter);
					
					// Get today's date for comparison
					var today = new Date();
					today.setHours(0,0,0,0);
					
					$('#oTableInvoices-table tbody tr').each(function() {
						var $row = $(this);
						var shouldShow = false;
						
						// Get the row data
						var rowData = oTableInvoices.row(this).data();
						if(rowData) {
							// Get invoice details
							var totalAmount = parseFloat(rowData['total@InvoiceAmount'] || rowData[6] || 0);
							var unpaidAmount = parseFloat(rowData['unpaidAmount@UnpaidAmount'] || rowData[7] || 0);
							var dueDateStr = rowData['DUEDATE'] || rowData[10] || '';
							var status = rowData['status'] || rowData[11] || '';
							
							// Only process status=1 records
							if(status == '1') {
								// Parse due date
								var dueDate = null;
								if(dueDateStr) {
									// Try to parse the date (format: "August 22, 2025 00:00:00")
									dueDate = new Date(dueDateStr);
									if(isNaN(dueDate.getTime())) {
										// Try alternative parsing
										var parts = dueDateStr.match(/(\w+)\s+(\d+),\s+(\d+)/);
										if(parts) {
											dueDate = new Date(parts[3], getMonthNumber(parts[1]), parseInt(parts[2]));
										}
									}
									if(dueDate) {
										dueDate.setHours(0,0,0,0);
									}
								}
								
								// Apply filter logic based on selected status
								switch(customFilter) {
									case 'pending':
										// Pending: unpaidAmount > 0 and not overdue
										shouldShow = unpaidAmount > 0 && dueDate && dueDate >= today;
										break;
									case 'paid':
										// Paid: fully paid (unpaidAmount = 0)
										shouldShow = unpaidAmount === 0;
										break;
									case 'partiallypaid':
										// Partially Paid: unpaidAmount > 0 and < total, but NOT overdue
										shouldShow = unpaidAmount > 0 && unpaidAmount < totalAmount && dueDate && dueDate >= today;
										break;
									case 'overdue':
										// Overdue: any unpaid amount (including partially paid) and past due date
										shouldShow = unpaidAmount > 0 && dueDate && dueDate < today;
										break;
									default:
										shouldShow = true;
								}
							}
						}
						
						// Show or hide the row
						if(shouldShow) {
							$row.show();
						} else {
							$row.hide();
						}
					});
					
					// Update the info text to show filtered count
					var visibleRows = $('#oTableInvoices-table tbody tr:visible').length;
					var totalRows = $('#oTableInvoices-table tbody tr').length;
					if(visibleRows < totalRows) {
						// Update the displayed entries count
						var infoText = $('.dataTables_info').text();
						// Replace the total count with visible count
						var startEntry = 1;
						var endEntry = Math.min(10, visibleRows); // Assuming 10 per page
						if(visibleRows > 0) {
							$('.dataTables_info').text('Showing ' + startEntry + ' to ' + endEntry + ' of ' + visibleRows + ' entries');
						} else {
							$('.dataTables_info').text('Showing 0 to 0 of 0 entries');
						}
					}
				}
			});
		}
	}, 500);
	
	// Helper function to convert month name to number
	function getMonthNumber(monthName) {
		var months = ['january', 'february', 'march', 'april', 'may', 'june',
		              'july', 'august', 'september', 'october', 'november', 'december'];
		var month = monthName.toLowerCase();
		for(var i = 0; i < months.length; i++) {
			if(months[i].indexOf(month) === 0) {
				return i;
			}
		}
		return 0;
	}

});

function sendEmail(billIndex, ele) {
	   var postData = {};
	   var selectedBill;
       var renderUrl = "<%=sendEmailURL%>";
       var finalUrl;
       console.log("parsedbilljsonrray",parsedBillsJsonArray);
       for (var i = 0; i < parsedBillsJsonArray.length; i++) {
           var bill = parsedBillsJsonArray[i];
           if(parseInt(bill.billIndex) == billIndex){
               selectedBill = bill;
               if (selectedBill.status) {
                   finalUrl='<%=sendEmailURL%>'+'&templateName=invoice.rptdesign'+
                   '&billIndex='+billIndex;
               }
               else {
                   finalUrl='<%=sendEmailURL%>'+'&templateName=cancelledinvoice.rptdesign'+
                   '&billIndex='+billIndex;
               }
               break;
           }
       }
		$.ajax({
		url: finalUrl,
		type: 'POST',
		dataType: 'json',
		data:postData,
		beforeSend: function(){
			$('.response').remove();
			return true;
		},
		success: function(data) {
			if(data.code === "100"){
				alert('\nEmail address not found. Please update subscriber\'s email address\n');
			}else if(data.downloadFilePath!=null || data.downloadFilePath!='undefined'){
			alert("\nInvoice is successfully sent to registered email address\n");}
		},
		error: function(data)
		{
			alert('\nEmail address not found. Please update subscriber\'s email address\n');
		}

	});
}

$(document).ready(function() {
	// Add event listener for opening and closing details
	$('#oTableInvoices-table tbody').on('click', 'td.dt-control', function() {
		var tr = $(this).closest('tr');
		var row = oTableInvoices.row(tr);

		if (row.child.isShown()) {
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
		} else {
			// Open this row
			row.child(getTable(row.data())).show();
			tr.addClass('shown');
			loadDataTable(row.data());
		}
	});
});

var parsedBillsJsonArray = <%= request.getAttribute("billsJsonArray") %>;

function openInvoicePopUp(billIndex, ele) {

    var selectedBill;
    var renderUrl = "<%=downloadURL%>";
    var finalUrl;
    for (var i = 0; i < parsedBillsJsonArray.length; i++) {
        var bill = parsedBillsJsonArray[i];
        if(parseInt(bill.billIndex) == billIndex){
            selectedBill = bill;
            if (selectedBill.status) {
                console.log("select bill is active");
                finalUrl='<%=downloadURL%>'+'&templateName=invoice.rptdesign'+
                '&billIndex='+billIndex;
            }
            else {
                console.log("Selected bill is not active");
                finalUrl='<%=downloadURL%>'+'&templateName=cancelledinvoice.rptdesign'+
                '&billIndex='+billIndex;
            }
            break;
        }
    }
    window.open(finalUrl);
    return false;
}

    function renderURL(userId, userIndex) {
        var url = '<%=pUsersURL%>' +
            '&userIndex=' + userIndex +
            '&_' + '<%=pName%>' +
            '_recId=' + userIndex +
            '&userId=' + userId +
            '&refreshTime=<%=currentTime%>';
        return '<a href="' + url + '">' + userId + '</a>'
    }

	function openPostPaymentPopUp(userIndex, invoiceNumber) { <% PortletURL pUsersURL_1 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
        pUsersURL_1.setWindowState(LiferayWindowState.POP_UP);
        pUsersURL_1.setParameter("mvcPath", "/ase/postpayment_action");
        pUsersURL_1.setParameter("CMD", "form"); %>
        var url_1 = '<%=pUsersURL_1%>' +
            '&userIndex=' + userIndex +
            '&_' + '<%=pName%>' +
            '_recId=' + userIndex +
            '&outstandingInvoiceNumber=' + invoiceNumber +
            '&refreshTime=<%=currentTime%>';
        modalPopup("Post Payment", url_1);
    }


	function redirectToUser(recId) { <% PortletURL userDetails = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
        userDetails.setParameter("recId", "<recId>");
        userDetails.setParameter("mvcPath", "<mvcPath>");
        userDetails.setParameter("CMD", "edit");
        userDetails.setParameter("Source", "<Source>"); %>
        var userDetails = "<%=userDetails%>";
        var unescaped = unescape(userDetails)
        unescaped = unescaped.replace("<recId>", recId);

        if ($('[name=queryType]').val() == 'user') {
            unescaped = unescaped.replace("<mvcPath>", "/ase/customerdetails_action");
            unescaped = unescaped.replace("<Source>", "viewInvoices");
        }
        window.location = unescaped;
    }


    function UserCategory(index) {
        if (index == '') {
            return '';
        }
        var categorymap = new Object(); <% Iterator < Map.Entry < String, String >> category = paramOption1.entrySet().iterator();
        while (category.hasNext()) {
            Map.Entry < String, String > entry = category.next(); %>
            categorymap['<%=entry.getKey()%>'] = ('<%=StringEscapeUtils.escapeJavaScript(entry.getValue())%>'); <%
        } %>
        return categorymap[index];
    }

    function showStatus(newinvoiceamount,newPaidAmount,newDUEDATE,status){
        var newcurrencySymbol = '<%=currencySymbol%>';
        var total = $.trim(newinvoiceamount.replace(newcurrencySymbol, ''));
        var paid = $.trim(newPaidAmount.replace(newcurrencySymbol, ''));
        var invoiceamount = parseFloat(currencyFormater(parseFloat(total),'<%=currencyPattern%>'));
        var PaidAmount = parseFloat(currencyFormater(parseFloat(paid),'<%=currencyPattern%>'));
        var currAmount ='<%=currencyPattern%>'.replace(/#/g, '0');
        var currentDate = new Date();
        var DueDate = '--';
         if(newDUEDATE)
         {
           DueDate = new Date(newDUEDATE.replace(/<\/?[^>]+(>|$)/g, ''));
         }
		 if(status == '1'){
            if(DueDate == '--')
            {
            	if(invoiceamount == PaidAmount)
                {
                    return 'Paid';
                }
                return 'Overdue';
            }
			if(DueDate > currentDate  &&  PaidAmount == parseFloat(currAmount))
            {
             return 'Pending';
            }
            else if(invoiceamount == PaidAmount)
            {
                return 'Paid';
            }
             else if (PaidAmount < invoiceamount)
            {
                if (DueDate > currentDate)
                {
                    return 'Partially Paid';
                }
                if (DueDate < currentDate )
                {
                return 'Overdue';
                }
            }
		 }
		  else if (status =="0"){
         			return 'Cancelled';
          }
          else if(status =="2")
          {
              return "Transferred";
           }

	}

    function loadDataTable(row){

    	oTableChildMbrUsers = jQuery('#alepo-bills-table-'+row['BillIndex']).DataTable({
	        'processing': true,
	        'serverSide': true,
	        'colReorder': true,
	        'paging': false,
	        'info': false,
	        'dom': '<"alptabletopa">r<"alptablewrappers"t>ip<"alptablebottoms">',
	        'autoWidth': false,
	        'aaSorting': [[0, "asc"]],
	        'sTaglibTable': 'true',
	        'ajax': {
	            'url': '<%=cleanResourceURL.toString()%>',
	            'type': 'POST',
	            'data': function(data, callback) {
	                data['processorType'] = 'com.alepo.se.administrator.datatable.list.DataTableAjaxProcessor';
	                data['queryId'] = 'ase.invoice.child.query';
	                data['appFilter'] = 'table.a.billindex:'+row['BillIndex'];
	                data['ADD_NO_SELECT'] = 'ADD_NO_SELECT';
	                return data;
	            }
	        },
	        'columnDefs': [{
	            'targets': 0,
	            'visible': true,
	            'orderable': true
	        },{
	            'targets': 1,
	            'visible': true,
	            'orderable': true
	        },{
	            'targets': 2,
	            'visible': false,
	            'orderable': false
	        },{
	            'targets': 3,
	            'visible': true,
	            'orderable': true
	        },{
	            'targets': 4,
	            'visible': false,
	            'orderable': false
	        },{
	            'targets': 5,
	            'visible': false,
	            'orderable': false
	        },{
	            'targets': 6,
	            'visible': false,
	            'orderable': false
	        },{
	            'targets': 7,
	            'visible': false,
	            'orderable': false
	        },{
	            'targets': 8,
	            'visible': false,
	            'orderable': false
	        }],
			'columns': [{
	            'data': 'billsectionindex',
	            'name': 'table.a.billsectionindex',
	        },
	        {
	            'data': 'configvalue',
	            'name': 'table.b.configvalue',
	        },
	        {
	            'data': 'remark',
	            'name': 'table.a.remark',
	        },
	        {
	            'data': 'charge',
	            'name': 'table.a.charge',
	        },
	        {
	            'data': 'type',
	            'name': 'table.a.type',
	        },
	        {
	            'data': 'info1',
	            'name': 'table.a.info1',
	        },
	        {
	            'data': 'info2',
	            'name': 'table.a.info2',
	        },
	        {
	            'data': 'info3',
	            'name': 'table.a.info3',
	        },
	        {
	            'data': 'foreigncurrencycharge',
	            'name': 'table.a.foreigncurrencycharge',
	        }]
	    });
	}

    function getTable(row) {
        var str = "";
        str = str + "<table id='alepo-bills-table-" + row['BillIndex'] + "' class='display' >";
        str = str + "<thead>";
        str = str + "	<tr class='portlet-section-header results-header'>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="SR_NO" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="ITEM_CODE" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="ITEM_DESCRIPTION" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="AMOUNT" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="TYPE" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="INFO_1" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="INFO_2" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="INFO_3" />";
        str = str + "</th>";
        str = str + "<th>";
        str = str + "<liferay-ui:message key="FOREIGN_CURRENCY_CHARGE" />";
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

	function viewAllocatedPayments()
    {
      var invoiceArray = new Array();
      invoiceArray = getInvoiceList();
      if(invoiceArray.length > 0)
      {
        var allocatePaymentUrl = '<%=openAllocatePaymentPopup%>' +
              '&billIndex=' + invoiceArray;
          modalPopup("View Payment Allocations", allocatePaymentUrl,'800','500');
      }
      else
        return false;
    }


    function getInvoiceList()
  {
    var tempArray = new Array();
    var index = 0;
    var checkedCount = 0;

    var items = document.getElementsByName("deleteItem");

    for (i = 0; i < items.length; i++)
    {
          if(items[i].checked)
          {
        checkedCount++;
        if(checkedCount > 1)
        {
          alert("Please select single invoice to view payments");
          return false;
        }
        else
        {
          var src = items[i].value;
          tempArray[index++] = src;
        }
      }
    }
    return tempArray;
  }

    function returnMenu(index) {
        var str = '';
        str += '<div class="ml-3" onclick="toggleDropdown(this);">';
        str += '<i id="invoiceActionmenu" class="fa-solid fa-bars"></i>';
        str += '<ul class ="context-menu">';
        str += '<li class="pb-1">';
        str += '<a href="javascript:;;" onclick="return openInvoicePopUp(' + index + ', this);"><liferay-ui:message key="VIEW_DOWNLOAD" /></a>';
        str += '</li>';
        <% if (isShowable("EmailUserInvoice")) { %>
        str += '<li class="pb-1">';
        str += '<a href="javascript:;;" id="sendInvoice" onclick="return sendEmail(' + index + ', this);"><liferay-ui:message key="SEND_EMAIL" /></a>';
        str += '</li>';
        <% } %>
        str += '</ul>';
        str += '</div>';
        return str;
    }

    function toggleDropdown(element) {
        var dropdown = element.querySelector('ul');
        dropdown.style.display = (dropdown.style.display === 'none' || dropdown.style.display === '') ? 'block' : 'none';
    }

	function getPaidAmount(row)
	{
		var total = row["total@InvoiceAmount"];
	    var unPaid = row["unpaidAmount@UnpaidAmount"];
	    var currencySymbol = '<%=currencySymbol%>';
	    total = $.trim(total.replace(currencySymbol, ''));
	    unPaid = $.trim(unPaid.replace(currencySymbol, ''));
	    return currencySymbol + ' ' + currencyFormater((parseFloat(total) - parseFloat(unPaid)), '<%=currencyPattern%>');
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableInvoices"
	datatableColumns="
		checkBox,
		table.a.BillIndex@InvoiceNumber,
		table.b.UserId,
		table.a.BillIndex,
		[d]table.a.BillStartDate,
		[d]table.a.BillEndDate,
		table.a.total@InvoiceAmount,
		table.a.unpaidAmount@UnpaidAmount,
		[d]table.a.createdate,
	    table.ud.userCategory,
		[d]table.a.DUEDATE,
        table.a.status,
		viewInvoice@InvoiceAction,
		table.b.UserIndex"
	searchColumns="<%=searchColumns %>"
	queryId="ase.invoice.user"
	languageKeyPrefix="InvoiceList"
	entityClass="<%= Bills.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	hiddenColumnsIndex="1,4,5,9,13"
	sortedColumnIndex="1,2,4,5,6,8,13"
	aaSorting="[[ 8, 'desc' ]]"
	addVisible="false"
	deleteVisible="false"
	defaultDate="1"
	autoAlignDates="true"
	beforecallbackfunction="pushFunctionInvoices"
	dataColumnToAddDefaultDateSearch="table.a.CreateDate"
	usePostMethod="true">

    <searchColumnValues columnName="table.b.userIndex"><%=ParamUtil.getString(request,"userIndex") %>=<%=ParamUtil.getString(request,"userIndex")  %></searchColumnValues>
    <searchColumnValues columnName="table.a.status">
        <%=SearchCriteriasHelper.getCriteriaByMap(statusMap, true) %>
    </searchColumnValues>
     <searchColumnCriterias columnName="table.a.status">
    </searchColumnCriterias>

    <fnrender columnIndex="6">
    return '<%=currencySymbol%>' + ' ' + currencyFormater(row["total@InvoiceAmount"], '<%=currencyPattern%>');
    </fnrender>

    <fnrender columnIndex="7">
    return '<%=currencySymbol%>' + ' ' + currencyFormater(row["unpaidAmount@UnpaidAmount"], '<%=currencyPattern%>');
    </fnrender>

    <fnrender columnIndex="11">
    	return showStatus(row["total@InvoiceAmount"],getPaidAmount(row),row["DUEDATE"],row["status"]);
  	</fnrender>
    <fnrender columnIndex="12">
    	return returnMenu(row["BillIndex@InvoiceNumber"]);
  	</fnrender>
  	
  	
  	<actionHTML>
    	<alepo-core:button id="paymentallocation-button" class="oTableInvoices_delete-button viewAllocationButton float-right btn btn-primary" iconClass="fa-solid fa-eye btn-icon" style="display:none;" languageKey="VIEW_PAYMENTS" onClick="return viewAllocatedPayments();"/>
    </actionHTML>
	
</alepo-datatable:datatable>
<style>
th[aria-label^="User ID:"]::after {
  content: ""; /* Create a pseudo-element for spacing */
  margin-left: 0.7em; /* Adjust the spacing as needed */
}
</style>