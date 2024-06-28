<%@ include file="../init.jsp"%>

<%
    Log logger = LogFactoryUtil.getLog("testbillrun_form_jsp");
	actionURL.setParameter("CMD", "executeTestBill");
 %>
<script type="text/javascript">
jQuery(document).ready(function() {
     	makeAjaxSubmit('testbillrun-form', true, true);
     	
     	//datepickerDestroyandRecreate();
     	$( ".datePicker" ).datepicker({
			showButtonPanel: true,
			changeMonth: true,
			changeYear: true,
	        dateFormat: "MM dd, yy",
	        buttonImageOnly: false,
	        yearRange: "1900:2100",
	        onSelect: function(selectedDate) {	
	        	 if(selectedDate != '') {
	            	$(this).val(getDisplayDateFormat().format(new Date(selectedDate + " 00:00:00")));
	            	$("#"+$(this).attr("id")+"_Field").val(getSearchDateFormat().format(new Date(selectedDate + " 00:00:00")));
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
		logger.error("Error occurred: "+e.getMessage());

	}
%>

function onFocus(){
	$( "#effectivestartdate" ).addClass( "focus" );
}
</script>


<div class="uploadContentsDiv">
    <div class="card">
        <form id="testbillrun-form" class="crudform searchForm" action="<%=actionURL %>" method="POST">

                <div class="alepo-card-body">
                    <div class="row px-4">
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
                        <alepo-core:div class="col-md-12 pb-2">
                            <alepo-core:div class="row">
                                <label><alepo-core:message key="EFFECTIVE_DATES" /><font color="red">*</font></label>
                            </alepo-core:div>
                            <alepo-core:div class="row">
                            	<alepo-core:div class="col-3 px-0">
                            		<alepo-core:input name="effectivestartdate" id="effectivestartdate" readonly="readonly" class="datePicker required" />
                            	</alepo-core:div>
                            	<alepo-core:div class="pr-4 pt-2">To</alepo-core:div>
                            	<alepo-core:div class="col-3 px-0">
                            		<alepo-core:input name="effectiveenddate" id="effectiveenddate" readonly="readonly" class="datePicker required" />
                            	</alepo-core:div>
                            </alepo-core:div>
                        </alepo-core:div>
                    </div>
                    <div class="actions alepo-card-footer p-3 mx-2">
                        <alepo-core:submit class="btn btn-primary" id="run-button" iconClass ="fa-solid fa-play btn-icon" languageKey="RUN_TEST_BILL" />
                    </div>
                </div>
        </form>
    </div>
</div>