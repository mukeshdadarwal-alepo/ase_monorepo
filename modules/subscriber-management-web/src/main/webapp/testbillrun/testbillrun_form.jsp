<%@ include file="../init.jsp"%>




<%
    Log logger = LogFactoryUtil.getLog("testbillrun_form_jsp");
	actionURL.setParameter("CMD", "executeTestBill");
 %>
<script type="text/javascript">
jQuery(document).ready(function() {
     	makeAjaxSubmit('testbillrun-form', true, true);
		
		$( ".datePicker" ).datepicker({
			showButtonPanel: true,
			showOn: "both",
			changeMonth: true,
			changeYear: true,
	        buttonImage: "/wintersky-theme/images/ase/calendar.png",
	        dateFormat: "MM dd, yy",
	        buttonImageOnly: true,
	        onSelect: function(selectedDate) {	
	        	 if(selectedDate != '') {
	            	$(this).val(displayDateFormat.format(new Date(selectedDate + " 00:00:00")));
	            	$("#"+$(this).attr("id")+"_Field").val(searchDateFormat.format(new Date(selectedDate + " 00:00:00")));
	        	 }
	        	 else
	        	 {
	        		 $("#"+$(this).attr("id")+"_Field").val("");
	        	 }
	         }
		});
    });
	<%
	List<BillTestTarget> billTestTargetList = null;
	
	try {
		billTestTargetList = BillTestTargetLocalServiceUtil.getBillTestTargets(0,BillTestTargetLocalServiceUtil.getBillTestTargetsCount());
	} catch (SystemException e) {
		// TODO Auto-generated catch block
		logger.error("Error occurred: "+e.getMessage());

	}
%>
function onSuccessExecute(data){
}
function onFocus(){
	//alert("OnFocus");
	$( "#effectivestartdate" ).addClass( "focus" );
}
</script>


<div class="uploadContentsDiv">
    <div class="card">
        <form id="testbillrun-form" class="crudform searchForm" action="<%=actionURL %>" method="POST">

                <div class="alepo-card-body">
                    <div class="row px-4 taglib-search-iterator">
                        <alepo-core:div class="col-md-6 pb-2">
                            <alepo-core:div class="row">
                                <label><alepo-core:message key="SELECT_TEST_TARGET" /></label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <select name="testTargetName">
                                    <%for(BillTestTarget billTestTarget : billTestTargetList){%>
                                    <option value="<%=billTestTarget.getBillTestTargetName()%>">
                                        <%=billTestTarget.getBillTestTargetName()%>
                                    </option>
                                    <%}%>
                                </select>
                            </alepo-core:div>
                        </alepo-core:div>
						<%--<alepo-core:tr>
					<alepo-core:td>
						<label><alepo-core:message key="RUN_TEST_BILL_ON" /></label>

					</alepo-core:td>
					 <alepo-core:td>
						<select name="testTargetList">


							<option value="Now">Now</option>
							<option value="Later">Scheduled</option>
						</select>



					</alepo-core:td> 
				</alepo-core:tr>--%>
                        <alepo-core:div class="col-md-6 pb-2">
                            <alepo-core:div class="row">
                                <label><alepo-core:message key="EFFECTIVE_DATES" /><font color="red">*</font></label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="effectivestartdate" id="effectivestartdate" readonly="readonly" class="datePicker notPastDate required" />
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <b>To</b>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                                <alepo-core:input name="effectiveenddate" id="effectiveenddate" readonly="readonly" class="datePicker notPastDate required" />
                            </alepo-core:div>
                        </alepo-core:div>
                    </div>
                    <div class="actions alepo-card-footer p-3 mx-2">
                        <alepo-core:submit id="run-button" languageKey="RUN_TEST_BILL" />
                    </div>
                </div>
        </form>
    </div>
</div>