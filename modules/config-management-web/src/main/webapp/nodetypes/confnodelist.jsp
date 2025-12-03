<%@ include file="../init.jsp"%>
<%
 	String struts_path = "/ase/nodetypes_action";
    actionURL.setParameter("mvcPath", "/nodetypes/confnodelist.jsp");
    actionURL.setParameter("CMD", "delete");
    actionURL.setParameter("ENTITY", ConfNode.class.getName());
	String checkBox1 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";

	resourceURL.setParameter("BLOCK_MODE", "true");
	resourceURL.setParameter("queryId", "CONFNODES.LIST");
	String allowedExtensions=".lic";
	ResourceURL downloadURL = renderResponse.createResourceURL();
	downloadURL.setParameter("downloadRequest", "downloadRequest");
	downloadURL.setParameter("mvcPath", "/nodetypes/logslistview.jsp");
	downloadURL.setParameter("dir", "logs");
	downloadURL.setParameter("fileName", "LicenseStatus.txt");
	
	//added ajax specific code
	String strutsActionPath = "/ase/confmanage_action";
	actionURL2.setParameter("mvcPath","/nodetypes/readlogs.jsp");
	actionURL2.setParameter("CMD", "savelic");
%>

<fieldset><h3><liferay-ui:message key="APPLY_LICENSE" /></h3>
<script type="text/javascript">
jQuery(document).ready(function() {	
	$("input[name='check']").each( function () {
		if($(this).attr('checked')==true){
		$(".action").show();
		}else{
		$(".action").hide();
		}
	});
	$("#entityName").hide();
	makeAjaxSubmit('alepo-confnodes-fm',false,true);		
	});
	
	function checkAllRev(elementName, checkBoxName, buttonIdToHideShow) {
	      	if (typeof(elementName) == "undefined" || typeof(elementName) != "string"){
			elementName = "deleteItem";
			}
		if(typeof(checkBoxName) == "undefined"){
				checkBoxName = "check";
		}
		var items = document.getElementsByName(elementName);
		size = items.length;
		if(size == getCheckedCount(elementName)) 
		{
			for(var i=0;i<document.getElementsByName(checkBoxName).length; i++)
			{
				document.getElementsByName(checkBoxName)[i].checked = true;
			}	
		} 
		else 
		{     for(var i=0;i<document.getElementsByName(checkBoxName).length; i++)
			{
				document.getElementsByName(checkBoxName)[i].checked = false;
			}	
		}
		checkDeleteAll(elementName,buttonIdToHideShow);
	}

	function checkDeleteAll(elementName,buttonIdToHideShow) {
		if (typeof(elementName) == "undefined"){
			elementName = "deleteItem";
		}
		var items = document.getElementsByName(elementName);
		checkedCount=0;
		for (i=0; i< items.length; i++)
		{
	        if(items[i].checked)
	        {
	            checkedCount += 1;
	        }
		}
	   	if(checkedCount >= 1){
	   		if(typeof(buttonIdToHideShow) == "undefined"){
	   			$('#delete-button').css('display', '');
	   	   		$('.delete-button').css('display', '');
				$(".action").show();
	   			
	   		}else{
	   			$("#"+buttonIdToHideShow).show();
	   		}
	   	}else{
	   		if(typeof(buttonIdToHideShow) == "undefined"){
	   			$('#delete-button').css('display', 'none');
	   	   		$('.delete-button').css('display', 'none');
				$(".action").hide();
				$(".response").hide();
	   		}else{
	   			$("#"+buttonIdToHideShow).hide();
				$(".response").hide();
	   		}
	   	}
		return false;
	}

	function checkExtension(){
		$.validator.addMethod("configFile", function(value, element) {
					var param = '<%=allowedExtensions%>'.replace('.','');
					return this.optional(element) || value.match(new RegExp("(.(" + param + "))$", "i"));	
								
			 }, "Incorrect file type");
			 
			 jQuery.validator.addClassRules("configFile", {
			configFile: true,
			required:true
		}, "Field is required");
		
	}
	
	function downloadLicenseStatusFile(){
		var servername = '<%=request.getServerName()%>';
		var serverport = '<%=request.getServerPort()%>';
    	var urlpath="<a href="<%=downloadURL%>" + "Download File to view license's status of selected node/nodes" +"</a>";
    	$("#downloadFile").html('<span class="response portlet-msg-success"> '+ urlpath +' </span>').css('display','block');
	}

	$('#alepo-confnodes-fm').ajaxForm({
			dataType: 'json',
			beforeSubmit: function(){		
					$('.response').remove();
					if($('#alepo-confnodes-fm').valid()){
						$.blockUI({ message: '<h4><img src="/o/alepo-theme/images/ase/wait30trans.gif" /> Applying license on selected node.It might takes several minutes.Please Wait ...</h3>'});
						return true;
					}
						return false;
				},
		    success:  function(data) {		    	
				 $.unblockUI();
				 if(isSucceeded(data.statusCode)){	    			
			    		$("#statusdiv").html('<span class="response portlet-msg-success"> '+ data.statusText +' </span>').css('display','block');
			    		downloadLicenseStatusFile();
			    	}
			    	else{
			    		if(data.statusText != undefined)
			    		{
			    			$("#statusdiv").before().html('<span class="response portlet-msg-error"> '+ data.statusText +' </span>').css('display','block');
				    		downloadLicenseStatusFile();
			    		}
			    	}
				},
			error: function(data){
				 $.unblockUI();	
				}
	});	
	
	function <portlet:namespace/>getCheckedCounts() {
		var items = document.getElementsByName("<portlet:namespace/>deleteItem");
		checkedCount=0;
		for (i=0; i< items.length; i++)
		{
	        if(items[i].checked)
	        {
	        	checkedCount += 1;
	        }
		}
		return checkedCount;
	}

	function onSuccessExecute(data){
		oTableConfnodes.draw(true);
	}

	</script>
	
	<alepo-datatable:datatable tableIdentifier="oTableConfnodes"
		datatableColumns="table.confnodetypes.TYPENAME,
			table.confnodes.RECID,
			table.confnodes.HOST,
			table.confnodes.HOSTADDRESS,
			table.confnodes.JMXURI,
			checkBox"
		sDom="<\\'alptabletop\\'lf>r<\\'alptablewrapper\\'t>ip<\\'alptablebottom\\'>"
		sAjaxSource="<%=resourceURL.toString() %>"
		queryId="ConfNodes.list"
		languageKeyPrefix="NODETYPES_NODELIST"
		entityClass="<%=ConfNode.class.getName() %>"
		addVisible="true"
		addMvcPath="/nodetypes/addnode.jsp"
		updateMvcPath="/nodetypes/addnode.jsp"
		processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
		deleteVisible="true" 
		showUpdateLink="true" 
		addUpdateWithPopup="true"
		linkColumnIndex="1"
		popupWidthHeight="550,450"
		sortedColumnIndex="1"
		aaSorting="[[1,'asc']]">
	</alepo-datatable:datatable>
	
	
	
	
<div id="statusdiv" style="display:none"></div>
<div id="downloadFile" style="display:none"></div>
<form id="alepo-confnodes-fm" name="<portlet:namespace/>fm" action="<%=actionURL2 %>" method="post">
	<div class="action">
		<table class="taglib-search-iterator" style="width:50%;">
			<tr>				
				<td>
					<label><liferay-ui:message key="UPLOAD_LICENCE_FILE"/><font color="red">*</font></label>
				</td>
				<td>
					<input type="file" name="licensefile"  size="35" value="upload" id="uploadFile" style="display:none;" class=" dataInputFile configFile"/>
				     <button type ="button" class="btn btn-primary chooseButton required" onclick="$('#uploadFile').click();" name="licensefile"><i class="fa-solid fa-file btn-icon"></i><liferay-ui:message key="CHOOSE_FILE" /></button>
                     <span class="file-name pt-1" id="fileName"><liferay-ui:message key="NO_FILE_CHOSEN" /></span>
					<button class="delete-button" type="submit" id="save-button" onclick="return checkExtension();" style="display:none"><i class="fa-solid fa-check btn-outline-icon"></i><liferay-ui:message key="APPLY_LICENSE"/>
					</button>
					<%	if(isShowable("delete")){%>	
					<%} %>
				</td>
			</tr>
			<tr>
				<td></td>
				<td>
					<div style="font-weight:bold;color:#ff7d00;">Allowed Extension <%=allowedExtensions %> </div>
				</td>
			</tr>
		</table>
		<hr/>
	</div>
	
</form>
</fieldset>
<br /><br />