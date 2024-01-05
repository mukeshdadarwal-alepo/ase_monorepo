<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<jsp:directive.page import="com.liferay.portal.SystemException" />
<jsp:directive.page isELIgnored="false" />

<script type="text/javascript">



	
	
	var billTestTargetMap = new Map();
	<%
	
	actionURL.setParameter("struts_action", "/ase/billtesttarget_import");
	actionURL.setParameter("CMD", "importUserList");
	List<BillTestTarget> billTestTargetList = null;
	
	try {
		billTestTargetList = BillTestTargetLocalServiceUtil.getBillTestTargets(0,BillTestTargetLocalServiceUtil.getBillTestTargetsCount());
		
		for(BillTestTarget billTestTarget : billTestTargetList){%>
		
			billTestTargetMap.set("<%=billTestTarget.getBillTestTargetName()%>",
			"<%=billTestTarget.getBillTestTargetDescription()%>");
			//alert("qwerty");
			
		<%}
		
	} catch (SystemException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
 %>
	//alert(billTestTargetMap.keys);
	var dataList = document.getElementById("testTargetNameList");
	var keys = new String(billTestTargetMap.keys);
	var names = keys.split(",");
	names.forEach(function(item){
		//alert(item);
		var option = document.createElement('option');
		option.value = item;
		dataList.appendChild(option);
	});



function submitForm(){
	
	var actionURL = '${actionURL}';
	var append = 'true';
	if(document.getElementById("append").checked){
		append = 'false';
	}
	//alert(append);
	document.getElementById("append").value = append;
	jQuery(document).ready(function() {
   	makeAjaxSubmit('alepo-usersimport-form', true,true);
   });
}




function showImportOptions(){
	console.log(billTestTargetMap);
	var key = document.getElementById("testTargetName").value;
	if(billTestTargetMap.contains(key)){
		document.getElementById("description").value = billTestTargetMap.get(key);
		document.getElementById("importOptions").style.display = 'table-row';
	}
	else{
		document.getElementById("description").value = '';
		document.getElementById("importOptions").style.display = 'none';
	}
}
function onSuccessExecute(data){
		$('#alepo-usersimport-form').find('#cancel-button').click();	
		<%session.setAttribute("success", "true");%>
		$(location).attr('href', '/group/admin/test-bill-view')
		
		
	}

</script>
<div class="uploadContentsDiv">
	<form id="alepo-usersimport-form" class="crudform"
		enctype="multipart/form-data" action="<%=actionURL %>" method="POST"
		onLoad="onLoad()">
		<fieldset>

			<div class="flipbox">
				<table class="taglib-search-iterator" width="90%">
					<col width="80">
					<col width="80">
					<tr>
						<td><label><alepo-core:message key="TEST_TARGET" /><font
								color="red">*</font> </label></td>
						<td><input type="text" list="testTargetNameList"
							id="testTargetName" name="testTargetName"
							onchange="showImportOptions()" class="required"> <datalist
								id="testTargetNameList">

							</datalist> </input></td>
					</tr>
					<tr>
						<td><label> <liferay-ui:message key="DATA_FILE" /> <font
								color="red">*</font> (Only *.txt file)
						</label></td>
						<td><input type="file" name="<portlet:namespace/>dataFile"
							class="required" accept="txt" style="width: 200px"></td>
					</tr>
					<tr>
						<td><label><liferay-ui:message key="Description" /><font
								color="red">*</font></label></td>
						<td><textarea name="<portlet:namespace/>description"
								id="description" class="required" maxchars="750"></textarea></td>
					</tr>
					<tr id="importOptions" style="display: none">
						<td><label><input type="checkbox" id="append"
								name="append"></label></td>
						<td><label style="text-align: left"><alepo-core:message
									key="OVERWRITE" /><label>
									<td>
					</tr>

					<tr class="uploadProgressDiv" style="display: none">
						<td><label> <liferay-ui:message
									key="FILE_UPLOAD_STATUS" /></label></td>
						<td>
							<div class="progress">
								<div class="bar"></div>
								<div class="percent">0%</div>
							</div>
							<div id="status"></div>
							<div style="clear: both"></div>
						</td>
					</tr>
				</table>
				<br />
				<hr />
				<br />
				<div class="actions">
					<alepo-core:submit id="save-button" class="save-button"
						value="Save" languageKey="SAVE" onClick="submitForm();" />
					<input type="reset" class="reset-button" id="reset-button"
						value="<liferay-ui:message key="RESET"/>" />
					<alepo-core:button id="cancel-button" languageKey="Cancel"
						dependson="cancel" onclick="Liferay.Popup.close(this);" />
				</div>
			</div>
		</fieldset>
	</form>
</div>
