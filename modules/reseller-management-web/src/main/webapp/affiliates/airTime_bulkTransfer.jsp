<jsp:directive.include file="../init.jsp" />










<script>

var oldJQuery = jQuery.noConflict();
</script>
<script src="<%=ctxPath %>/js/jquery.js"></script>
<script src="<%=ctxPath %>/js/ajaxFormUpload.js"></script>
<script src="<%=ctxPath %>/js/script.js"></script>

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
	templateURL.setParameter("mvcPath","/importutility/importutility_action");//TODO :Check and add for mvcPath
	templateURL.setParameter("CMD","viewtemplate");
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
	PortletURL renderURL3 = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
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
					modalPopup('<liferay-ui:message key="BATCHIMPORT_TEMPLATE"/>','<%=templateURL%>&templateName=AirTimeTransfer');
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
<div class="card">
    <form id="affiliate-wallet-transferimport-form" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" enctype="multipart/form-data">
        <liferay-ui:error exception="<%= AlepoRollBackException.class %>" message="policynotdefined" />
        <h4 class="alepo-card-header generic-text-color">
            <div class="alepo-card-body">
                <div class="row px-4 taglib-search-iterator" width="100%">
                    <alepo-core:div class="col-md-6 pb-2">
                        <alepo-core:div class="row shift-right" colspan="2">
                            <label><alepo-core:message key="INVENTORY_BULK_TRANSFER_FILE"/><font color="red">*</font></label>
                        </alepo-core:div>
                        <alepo-core:div colspan="2">
                            <input type="file"   accept="txt" id="myFile" style="width: 200px;" name="<portlet:namespace/>dataFile" class="documentFile required"/>
                            <a href="#" id="viewTemplate" onclick="return showTemplate();" >View Template</a>
                        </alepo-core:div>
                        <alepo-core:div colspan="2">						
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div>
                        <div colspan="6"><hr/></div>
                    </alepo-core:div>
                    <alepo-core:div style="display:none;">
                        <alepo-core:div class="row">
                            <label><alepo-core:message key="ISSUED_BY"/></label>
                        </alepo-core:div>
                        <alepo-core:div>
                            <input id="issuedBy" type="text" name="<portlet:namespace/>issuedBy" value='${issuedBy}'/>
                        </alepo-core:div>
                    </alepo-core:div>		
                    <alepo-core:div>
                        <alepo-core:div class="row shift-right">
                            <label><alepo-core:message key="COMMENT" /></label><font color="red">*</font>
                        </alepo-core:div>
                        <alepo-core:div colspan="3">	
                            <textarea id="TransferComment" name="<portlet:namespace/>comment" class="required" maxchars="1024" size="300"/></textarea>
                        </alepo-core:div>
                    </alepo-core:div>
                    <div class="col-md-6 pb-2">
                        <div class="row">
                            <label><liferay-ui:message key="NUMBER_OF_THREADS"/></label>
                        </div>
                        <div align="LEFT">
                            <select name="<portlet:namespace/>numberOfThreads" style="width: 50px;" class="required">
                                <option value="1">1</option>
                                <option value="10">10</option>
                                <option value="20">20</option>
                                <option value="30">30</option>
                            </select>
                        </div>
                    </div>
                    <div class="col-md-6 pb-2 uploadProgressDiv" style="display:none">
                        <div class="row">  			      
                            <label> <liferay-ui:message key="FILE_UPLOAD_STATUS"/></label>
                        </div>
                        <div >
                            <div class="progress">
                                <div class="bar"></div >
                                <div class="percent">0%</div >
                            </div>
                            <div id="status"></div>
                            <div style="clear:both"></div>				                
                        </div>
                    </div>
                </div>
                <br/>
                <span id="processing">&nbsp;</span>
                <hr/>
                <br/>
                <div class="actions alepo-card-footer p-3 mx-2">
                    <input id="bulk-transfer-submit" type="submit"
                        value="&#8644 <liferay-ui:message key="INVENTORY_REPOSITORY_BUTTON_TRANSFER" />">
                        <input id="cancel-button" type="button" class="cancel"
                        value="<liferay-ui:message key="CANCEL"/>" />
                </div>
            </div>
        </h4>
    </form>
</div>
</div>
<div id="importStatusDiv"></div>