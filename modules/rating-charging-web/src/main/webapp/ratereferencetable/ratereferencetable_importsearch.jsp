<%@ include file="../init.jsp"%>
<%
	List<RateReferenceTables> rateRefereencetableList =  
	    RateReferenceTablesLocalServiceUtil.getRateReferenceTableses(0, RateReferenceTablesLocalServiceUtil.getRateReferenceTablesesCount());
	request.setAttribute("rateRefereencetableList", rateRefereencetableList);
%>
<script type="text/javascript">
	jQuery(document).ready(function()
	{
		jQuery('#reset-button').click(function()
		{
			$(':text, :password, :file', '#searchRateReferenceImport').val('');
			$("select", '#searchRateReferenceImport').each(function() {
					$(this).val($("#" + $(this).attr("id")+" option:first").val());
				});
			jQuery('#search-button').click();
		});
		jQuery('#search-button').click(function() 
		{
			call_ajax_search(oTableRateReferenceImport);
		});
	});
			
	function appendTableName()
	{
		var value=$("#rateReferenceTableName").val();
		if(value !="" || value.length != 0)
		{
			doSearch(oTableRateReferenceImport, 'searchRateReferenceImport');
		}
		else
		{
			alert("Select Table Name");
			return false;
		}
	}			
</script>

<form id="oTableRateReferenceImport-search" class="searchForm">
<div class="accordion" id="alepo-RateReference-accordion">
		<div class="card">
			<div class="alepo-card-header card-header card-header-padding bg-white border-bottom card-border-color collapsed" data-toggle="collapse" data-target="#collapse-RateReference" aria-expanded="false">
				<a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" href="#collapse-RateReference" aria-expanded="false">
					<liferay-ui:message key="RATE_REFERENCE_SEARCH"/>
				</a>
			</div>
			<div id="collapse-RateReference" class="collapse" data-parent="#alepo-RateReference-accordion" style="">
				<div class="card-body">
					<alepo-core:div class="taglib-search-iterator">
						<alepo-core:div class="row px-4">
							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="RATE_REFERENCE_TABLE_NAME" />
								</label>
								<br/>
								<alepo-core:select  id="rateReferenceTableName" name="rateReferenceTableName">
										<c:forEach items="${rateRefereencetableList}" var="rateRefereencetableObj">
											<option value="${rateRefereencetableObj.referenceTableName}">${rateRefereencetableObj.referenceTableName}</option>
										</c:forEach>
								</alepo-core:select>
							</alepo-core:div>
							
							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="RATE_REFERENCE_IMPORT_CATEGORY" />
								</label>
								<br/>
								<div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
									<div class="input-group-prepend">
										<alepo-core:select id="category" name="category" style="margin-right:5px;">
											<option value="eq">Is</option>
											<option value="sw">StartsWith</option>
											<option value="ew">EndsWith</option>
											<option value="like">Contains</option>
										</alepo-core:select>
									</div>
									<input class="search" type="text" size="25" name="table.category" searchCondition="category">
								</div>
							</alepo-core:div>
						
							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="RATE_REFERENCE_IMPORT_CONTENT_LABEL" />
								</label>
								<br/>
								<div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
									<div class="input-group-prepend">
										<alepo-core:select id="contentlabel" name="contentlabel" style="margin-right:5px;">
											<option value="eq">Is</option>
											<option value="sw">StartsWith</option>
											<option value="ew">EndsWith</option>
											<option value="like">Contains</option>
								 		</alepo-core:select>
									</div>
									<input class="search" type="text" size="25" name="table.contentlabel" searchCondition="contentlabel">
								</div>
							</alepo-core:div>
						</alepo-core:div>
						<alepo-core:div class="row px-4">
							<alepo-core:div class="col-md-4 pb-2">
								<label>
									<liferay-ui:message key="RATE_REFERENCE_IMPORT_RATE" />
								</label>
								<br/>
								<div class="form-group search-field-group input-group " style="padding-bottom: 0.5em;">
									<div class="input-group-prepend">
										<alepo-core:select id="rate1" name="rate1" style="margin-right:5px;">
											<option value="eq">Is</option>
											<option value="sw">StartsWith</option>
											<option value="ew">EndsWith</option>
											<option value="like">Contains</option>
										</alepo-core:select>
									</div>
									<input class="search" type="text" size="12" name="table.rate1" searchCondition="rate1">
								</div>
							</alepo-core:div>
						</alepo-core:div>		
					</alepo-core:div>
					<br/>
					<br/>
					<alepo-core:div class="alepo-card-footer">
						<button type="button" id="search-button" onclick="appendTableName();">
                          <i class="fa-solid fa-magnifying-glass btn-icon"></i> <liferay-ui:message key="SEARCH_BUTTON"/>
                        </button>
						<button type="button" id="reset-button" onclick="resetForm('oTableRateReferenceImport-search')">
                          <i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET"/>
                        </button>
					</alepo-core:div>
				</div>
			</div>	
		</div>
	</div>
	<alepo-core:div>
		<jsp:include page="ratereferencetable_importlist.jsp"></jsp:include>					
	</alepo-core:div>
	
</form>