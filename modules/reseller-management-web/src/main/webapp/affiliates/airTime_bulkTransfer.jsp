<jsp:directive.include file="../init.jsp" />
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="java.util.Map.Entry"/>
<jsp:directive.page import="com.alepo.utils.AjaxHelper"/>
<jsp:directive.page import="com.alepo.product.ase.constant.RoleBasedAccessConstants"/>
<jsp:directive.page import="java.text.DateFormat"/>
<jsp:directive.page import="java.util.Date"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.AlepoRollBackException"/>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.kernel.servlet.SessionErrors"%>
<script>

var oldJQuery = jQuery.noConflict();
</script>
<script src="<%=ctxPath %>/html/js/jquery.js"></script>
<script src="<%=ctxPath %>/html/js/ajaxFormUpload.js"></script>
<script src="<%=ctxPath %>/html/js/script.js"></script>

<script>
var jqnew = jQuery.noConflict();
$ = jQuery = oldJQuery;
</script>

<%
	Log logger=LogFactoryUtil.getLog("airTime_bulkTransfer.jsp");
	String pName = "importutility_WAR_importexport5231";
	long plidServiceVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"importutility_WAR_importexport5231");
	PortletURL templateURL = new PortletURLImpl(request, pName, plidServiceVal, PortletRequest.RENDER_PHASE);
	templateURL.setWindowState(LiferayWindowState.POP_UP);
	templateURL.setParameter("struts_action","/importutility/importutility_action");
	templateURL.setParameter("CMD","viewtemplate");
	actionURL.setParameter("struts_action", "/ase/affiliates_view");
	actionURL.setParameter("CMD","import");
	long affiliateIndex = GetterUtil.getLong(request.getParameter("affiliateIndex"),0);
	Affiliates affiliate  = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
	String overrideValue =  "transferFrom:"+affiliate.getAffiliateName();
	
	String associateAffiliateWithPlan = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "Misc", "associateAffiliateWithPlan");
	boolean isAssociateAffiliateWithPlan = GetterUtil.getBoolean(associateAffiliateWithPlan);
	if (isAssociateAffiliateWithPlan)
	{
		actionURL.setParameter("commandName","TransferAirtime");
	}
	else
	{
		actionURL.setParameter("commandName","TransferAffiliateAllowances");
	}
	
	actionURL.setParameter("overrideValue",overrideValue);
	actionURL.setParameter("ENTITY",Affiliates.class.getName());
	PortletURL renderURL3 = renderResponse.createRenderURL();
   renderURL3.setWindowState(LiferayWindowState.EXCLUSIVE);
   renderURL3.setParameter("CMD", "status"); 	  	
			
%>

<script type="text/javascript">
jQuery(document).ready(function() {
		makeAjaxSubmitUpload('affiliate-wallet-transferimport-form', true,false);
		$('.cancel').click(function(){
		  Liferay.Popup.close(this);
});
});

	
function showTemplate(){
					popup('<liferay-ui:message key="BATCHIMPORT_TEMPLATE"/>','<%=templateURL%>&templateName=AirTimeTransfer');
					return false;
}
function viewStatusInfo(entityData){	
	   $("#importStatusDiv").show();
	    $("#importStatusDiv").html('<span class="processing">&nbsp;</span>');
		displayPage('<%=renderURL3%>&fromimport=true&recId='+entityData.BatchImportLogIndex, 'importStatusDiv', 'viewStatusDummy','uploadContentsDiv');
   }
		
</script>

<style>
.shift-right{
	text-align:right;
}
.floatRight{
	float:right;
}
.align-top{
	vertical-align:top;
}
</style>
 <div class="uploadContentsDiv">
<form id="affiliate-wallet-transferimport-form" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" enctype="multipart/form-data">
	<liferay-ui:error exception="<%= AlepoRollBackException.class %>" message="policynotdefined" />
	<fieldset>
		<table class="taglib-search-iterator" width="100%">
			
				<alepo-core:tr >
					<alepo-core:td  class="shift-right" colspan="2">
						<label><alepo-core:message key="INVENTORY_BULK_TRANSFER_FILE"/><font color="red">*</font></label>
					</alepo-core:td>
					<alepo-core:td colspan="2">
					 <input type="file"   accept="txt" id="myFile" style="width: 200px;" name="<portlet:namespace/>dataFile" class="documentFile required"/>
						<a href="#" id="viewTemplate" onclick="return showTemplate();" >View Template</a>
					</alepo-core:td>
				<alepo-core:td colspan="2">						
				</alepo-core:td>
			</alepo-core:tr>
			
				<alepo-core:tr>
					<td colspan="6"><hr/></td>
				</alepo-core:tr>
				
				<alepo-core:tr style="display:none;">
					<alepo-core:td >
						<label><alepo-core:message key="ISSUED_BY"/></label>
					</alepo-core:td>
					<alepo-core:td>
						<input id="issuedBy" type="text" name="<portlet:namespace/>issuedBy" value='${issuedBy}'/>
					</alepo-core:td>
				</alepo-core:tr>		
				<alepo-core:tr>
					<alepo-core:td	class="shift-right" >
						<label><alepo-core:message key="COMMENT" /></label><font color="red">*</font>
					</alepo-core:td>
					<alepo-core:td colspan="3">	
						<textarea id="TransferComment" name="<portlet:namespace/>comment" class="required" maxchars="1024" size="300"/></textarea>
					</alepo-core:td>
				</alepo-core:tr>
				  <tr>
                     <td >
                        <label><liferay-ui:message key="NUMBER_OF_THREADS"/></label>
                     </td>
                     <td align="LEFT">
                        <select name="<portlet:namespace/>numberOfThreads" style="width: 50px;" class="required">
                           <option value="1">1</option>
                           <option value="10">10</option>
                           <option value="20">20</option>
                           <option value="30">30</option>
                        </select>
                     </td>
                  </tr>
				  <tr class="uploadProgressDiv" style="display:none">
                  	<td>  			      
	                    <label> <liferay-ui:message key="FILE_UPLOAD_STATUS"/></label>
	                  </td>
	                  <td >
	                     <div class="progress">
	                        <div class="bar"></div >
	                        <div class="percent">0%</div >
	                     </div>
	                     <div id="status"></div>
	                     <div style="clear:both"></div>				                
                  	</td>
                  </tr>
		</table>
		<br/>
		 
			<span id="processing">&nbsp;</span>
			<hr/>
			<br/>
				<input id="bulk-transfer-submit" type="submit"
					value="&#8644 <liferay-ui:message key="INVENTORY_REPOSITORY_BUTTON_TRANSFER" />">
					<input id="cancel-button" type="button" class="cancel"
					value="<liferay-ui:message key="CANCEL"/>" />
	</fieldset>
	
</form>
</div>
<div id="importStatusDiv"></div>