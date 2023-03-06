<%@ include file="../init.jsp"%>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor" />
<jsp:directive.page import="com.liferay.portal.util.PortalUtil" />

<%
	actionURL.setParameter("struts_action", "/ase/ratereferencetable_view");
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
				$(".tableName").val(value);
				doSearch(oTableRateReferenceImport, 'searchRateReferenceImport');
		}
		else
		{
			alert("Select Table Name");
			return false;
		}
	}			
</script>
<form id="searchRateReferenceImport" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<fieldset>
		<legend><alepo-core:message key="SEARCH" /></legend>
		<div>
			<table class="taglib-search-iterator" width="90%">
				<alepo-core:tr valign="top">
					<alepo-core:td>
						<table class="taglib-search-iterator">
							<alepo-core:tr align="left">
								<alepo-core:td>
									<label><alepo-core:message key="RATE_REFERENCE_TABLE_NAME" /></label>
									<br/>						
									<alepo-core:select  id="rateReferenceTableName" name="rateReferenceTableName" style="width: 179px;">
										<c:forEach items="${rateRefereencetableList}" var="rateRefereencetableObj">
											<option value="${rateRefereencetableObj.referenceTableName}">${rateRefereencetableObj.referenceTableName}</option>
										</c:forEach>
									</alepo-core:select>
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td>
									<label><alepo-core:message key="RATE_REFERENCE_IMPORT_CATEGORY" /></label>
									<br />
									<alepo-core:select id="category" name="category">
										<option value="eq">Is</option>
										<option value="sw">StartsWith</option>
										<option value="ew">EndsWith</option>
										<option value="like">Contains</option>
									</alepo-core:select>
									
									<input class="search" type="text" size="12" name="table.category" searchCondition="category">
								</alepo-core:td>
							</alepo-core:tr>
						</table>
					</alepo-core:td>
					<alepo-core:td>
						<table class="taglib-search-iterator">
							<alepo-core:tr align="left">
								<alepo-core:td>
									<label><alepo-core:message key="RATE_REFERENCE_IMPORT_CONTENT_LABEL" /></label>
									<br />
									<alepo-core:select id="contentlabel" name="contentlabel">
										<option value="eq">Is</option>
										<option value="sw">StartsWith</option>
										<option value="ew">EndsWith</option>
										<option value="like">Contains</option>
									</alepo-core:select>
								
									<input class="search" type="text" size="12" name="table.contentlabel" searchCondition="contentlabel">
								</alepo-core:td>
							</alepo-core:tr>
							<alepo-core:tr>
								<alepo-core:td>
									<label><alepo-core:message key="RATE_REFERENCE_IMPORT_RATE" /></label>
									<br />
									<alepo-core:select id="rate" name="rate">
										<option value="eq">Is</option>
										<option value="sw">StartsWith</option>
										<option value="ew">EndsWith</option>
										<option value="like">Contains</option>
									</alepo-core:select>
									
									<input class="search" type="text" size="12" name="table.rate" searchCondition="rate">
								</alepo-core:td>
							</alepo-core:tr>
						</table>
					</alepo-core:td>
				</alepo-core:tr>
			</table>
			<br />
			<input align="top" id="search-button" TYPE="button" value="<liferay-ui:message key="SEARCH_BUTTON"/>" onclick="appendTableName();" />
			<input id="reset-button" TYPE="button" value="<liferay-ui:message key="RESET"/>" onclick="doReset(oTableRateReferenceImport, 'searchRateReferenceImport');" />
		</div>
	</fieldset>
	<table class="taglib-search-iterator">
		<alepo-core:tr valign="top">
			<alepo-core:td>
				<table class="taglib-search-iterator">
					<alepo-core:tr>
						<alepo-core:td>
							<jsp:include page="ratereferencetable_importlist.jsp"></jsp:include>
						</alepo-core:td>
					</alepo-core:tr>
				</table>
			</alepo-core:td>
		</alepo-core:tr>
	</table>	
</form>