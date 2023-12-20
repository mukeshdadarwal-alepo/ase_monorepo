<%@ include file="../init.jsp" %>


<%
	PortletURL createURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	createURL.setParameter("ENTITY", RateReferenceTables.class.getName());
	createURL.setParameter("CMD", "process");
	
	PortletURL renderURL2 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderURL2.setWindowState(LiferayWindowState.POP_UP);
	renderURL2.setParameter("CMD", "viewtemplate");
	renderURL2.setParameter("mvcPath", "/ratereferencetable/ratereferencetable_template.jsp");

%>
<script type="text/javascript">
	jQuery(document).ready(function() 
	{
		$('#alepo-ratereferenceimport-form').ajaxForm({
			dataType: 'json',
			beforeSubmit: function(){
				$('.response').remove();
				if($('#alepo-ratereferenceimport-form').valid()){
					return true;
				}
				return false;
			},
		    success:    function(data) {
		    	if(data.statusCode == 0)
		    	{
					$("#alepo-ratereferenceimport-form").before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
					oTableRateReferenceImport.draw(true);
				}
				else
				{
					$("#alepo-ratereferenceimport-form").before('<span class="response portlet-msg-error"> '+ data.statusText +' </span>');
				}
				$(".response").fadeOut(20000);
			}
		});
	});

	function showTemplate(){
	   	var templateId = "addContentRate";
	   	modalPopup('<liferay-ui:message key="BATCHIMPORT_TEMPLATE"/>','<%=renderURL2%>&templateName='+templateId, '600', '400');
	   	return false;
	   }
	
	function createTableName()
	{
		var newFile = $('.newFile').val();
		var existingFile = $('.existingFile').val();
		if(newFile == '' && existingFile == '')
		{
			alert("Select Data File to Import");
			return false;
		}
		else
		{
			if(newFile == '' && existingFile != '')
			{
			 	var oldCategory = $('.oldcategory').val();
			 	if(oldCategory == '')
				{
			 		alert("Select Existing Content Type");
			 		return false;
				}
			}
			if(newFile != '' && existingFile == '')
			{
			 	var newcategory = $('.newcategory').val();
			 	if(newcategory == '')
				{
			 		alert("Enter Value for New Content Type");
			 		return false;
				}
			}
			var category = $('.newcategory').val();
			if(category.indexOf(' ') >= 0)
			{
				alert("Space not allowed in Service Type");
				return false;
			}
			else
			{			
				$('.newreferenceTableName').val('Ref_' + category + 'Rates');
			}
		}		
	}
	
	function chkFile1()
	{
		$('#importExistingTable').removeAttr('disabled');
		$('#importNewTable').attr("disabled","disabled");
	}

	function chkFile2()
	{
		$('#importNewTable').removeAttr('disabled');
		$('#importExistingTable').attr("disabled","disabled");
	}	
</script>
<form id="alepo-ratereferenceimport-form" name="<portlet:namespace/>fm" action="<%= createURL %>" method="POST">
	<h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="CONTENTRATES"/></h4>
	<input type="hidden" name="uniqueCheckColumns" value="referenceTableName">
	<alepo-core:div class="alepo-card-body border-bottom card-border-color">
	<alepo-core:div id="importNewTable">
		<legend><h4><alepo-core:message key="IMPORT_NEW_CONTENT_TYPE"/></h4></legend>
		<br />
		<alepo-core:div class="taglib-search-iterator">
			<alepo-core:div class="row px-4 pb-2" dependson="category">
				<alepo-core:div class="col-md-3">
					<label for="newcategory"><alepo-core:message key="RATE_REFERENCE_TABLE_SERVICETYPE" /></label>		
				</alepo-core:div>
				<alepo-core:div class="col-md-3">
					<input type="text" name="<portlet:namespace/>category" class="newcategory"  size="30" maxlength="30" />
					<input type="hidden" name="<portlet:namespace/>referenceTableName" class="newreferenceTableName"/>					
				</alepo-core:div>
			</alepo-core:div>
			
			<alepo-core:div class="row px-4 pb-2"  dependson="description">
				<alepo-core:div class="col-md-3">
					<label><alepo-core:message key="RATE_REFERENCE_IMPORT_DESCRIPTION" /></label>		
				</alepo-core:div>
				<alepo-core:div class="col-md-3">
					<textarea name="<portlet:namespace/>description" class="" ></textarea>
				</alepo-core:div>
			</alepo-core:div>
			
			<alepo-core:div class="row px-4 pb-2"  dependson="existingDataFile">
				<alepo-core:div class="col-md-3">
					<label><alepo-core:message key="DATA_FILE" /> (Only *.txt file)</label>		
				</alepo-core:div>
				<alepo-core:div class="col-md-3">
					<input type="file" id="dataFile" name="<portlet:namespace/>existingDataFile" onclick="chkFile2()" size="50" class="newFile" />
					  <a href="#" onclick="return showTemplate();" class="importOperations" >View Template</a>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>	
	<br/>
	<alepo-core:div id="importExistingTable">	
		<legend><h4><alepo-core:message key="IMPORT_EXISTING_CONTENT_TYPE"/></h4></legend>
		<alepo-core:div class="taglib-search-iterator">
			<alepo-core:div class="row px-4 pb-2" dependson="existingReferenceTableName">
					<alepo-core:div class="col-md-3">
						<label for="oldcategory"><alepo-core:message key="RATE_REFERENCE_TABLE_SERVICETYPE" /></label>		
					</alepo-core:div>
					<alepo-core:div class="col-md-3"> 
						<select name="<portlet:namespace/>existingReferenceTableName" class="oldcategory">
							<option value="">None </option>
							<%List<RateReferenceTables> rateRefereencetableList =  RateReferenceTablesLocalServiceUtil.getRateReferenceTableses(0, RateReferenceTablesLocalServiceUtil.getRateReferenceTablesesCount()); 
								for(RateReferenceTables obj : rateRefereencetableList){
							%>		
							<option value="<%=obj.getReferenceTableName() %>"> <%=obj.getReferenceTableName() %></option>
							<%} %>
						</select>
					</alepo-core:div>
			</alepo-core:div>
			<alepo-core:div class="row px-4 pb-2" dependson="existingDataFile">
				<alepo-core:div class="col-md-3">
					<label><alepo-core:message key="DATA_FILE"/> (Only *.txt file)</label>
				</alepo-core:div>
				<alepo-core:div class="col-md-3">
					<input type="file" name="<portlet:namespace/>existingDataFile" onclick="chkFile1()" class="existingFile" />
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>
	</alepo-core:div>
	<alepo-core:div class="actions alepo-card-footer p-3 mx-2">
		<alepo-core:submit id="import-records" class="save-button" languageKey='IMPORT_RECORDS' onclick="return createTableName()" dependson="import-records"/>
		<input class="reset-button" type="reset" value="<liferay-ui:message key="RESET"/>" >
	</alepo-core:div>
</form>
