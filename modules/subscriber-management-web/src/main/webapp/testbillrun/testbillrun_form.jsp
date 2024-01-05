<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<jsp:directive.page import="com.liferay.portal.SystemException" />
<jsp:directive.page isELIgnored="false" />
<%
	actionURL.setParameter("struts_action", "/ase/testbillrun_view");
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
		e.printStackTrace();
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
	<form id="testbillrun-form" class="crudform searchForm"
		action="<%=actionURL %>" method="POST">
		<fieldset>

			<table width="90%" class="taglib-search-iterator">

				<alepo-core:tr>
					<alepo-core:td width="10%">
						<label><alepo-core:message key="SELECT_TEST_TARGET" /></label>

					</alepo-core:td>
					<alepo-core:td width="20%">
						<select name="testTargetName">
							<%for(BillTestTarget billTestTarget : billTestTargetList){%>

							<option value="<%=billTestTarget.getBillTestTargetName()%>">
								<%=billTestTarget.getBillTestTargetName()%>
							</option>
							<%}%>
						</select>


					</alepo-core:td>
				</alepo-core:tr>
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
				<alepo-core:tr>
					<alepo-core:td>
						<label><alepo-core:message key="EFFECTIVE_DATES" /><font
							color="red">*</font></label>

					</alepo-core:td>
					<alepo-core:td>

						<alepo-core:input name="effectivestartdate"
							id="effectivestartdate" readonly="readonly"
							class="datePicker notPastDate required" />
					</alepo-core:td>
					<alepo-core:td>
						<b>To</b>
					</alepo-core:td>
					<alepo-core:td width="75%">
						<alepo-core:input name="effectiveenddate" id="effectiveenddate"
							readonly="readonly" class="datePicker notPastDate required" />
					</alepo-core:td>
				</alepo-core:tr>
			</table>
			<br />
			<hr />
			<br />
			<div class="actions">
				<alepo-core:submit id="run-button" languageKey="RUN_TEST_BILL" />
			</div>

		</fieldset>
	</form>
</div>
