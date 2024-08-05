<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.batchjob.importutil.vo.*"%>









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
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
	Log logger=LogFactoryUtil.getLog("airTime_bulkTransfer.jsp");
	String pName = "importutility_WAR_importexport";
	long plidServiceVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"importutility_WAR_importexport");
	PortletURL templateURL = PortletURLFactoryUtil.create(httpRequest ,pName, plidServiceVal ,PortletRequest.RENDER_PHASE);	
	templateURL.setWindowState(LiferayWindowState.POP_UP);
	templateURL.setParameter("mvcPath","/importutility/importutility_template.jsp");
	templateURL.setParameter("CMD","viewtemplate");
	actionURL = PortletURLFactoryUtil.create(request, pName, plidServiceVal, PortletRequest.ACTION_PHASE);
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
	actionURL.setParameter("ENTITY",BatchImportData.class.getName());
	PortletURL renderURL3 = PortletURLFactoryUtil.create(request, pName, plidServiceVal , PortletRequest.RENDER_PHASE);
   renderURL3.setWindowState(LiferayWindowState.POP_UP);
   renderURL3.setParameter("mvcPath","/importutility/importutility_status.jsp");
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
					modalPopup('<liferay-ui:message key="BATCHIMPORT_TEMPLATE"/>', '<%=templateURL%>&templateName=AirTimeTransfer',850,360);
					return false;
}
function viewStatusInfo(entityData){	
	   $("#importStatusDiv").show();
	    $("#importStatusDiv").html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
		displayPage('<%=renderURL3%>&fromimport=true&recId='+entityData.BatchImportLogIndex, 'importStatusDiv', 'viewStatusDummy','uploadContentsDiv');
   }
		
</script>


<div class="uploadContentsDiv">
<div class="container-fluid">
    <form id="affiliate-wallet-transferimport-form" name="_<%=pName%>_fm" action="<%=actionURL%>" method="POST" enctype="multipart/form-data">
                <alepo-core:div class="row px-4 taglib-search-iterator">
                    <alepo-core:div class="col-md-6 pb-2 pt-4">
                        <alepo-core:div class="row pb-2">
                            <label class="pt-1"><alepo-core:message key="INVENTORY_BULK_TRANSFER_FILE"/><font color="red">*</font></label>
                            <input type="file" style="display:none;"  accept="text/plain" id="myFile"  name="_<%=pName%>_dataFile" class="documentFile  dataInputFile required"/>
                            <button type="button" class="btn btn-primary chooseButton" onclick="$('#myFile').click();" name="_<%=pName%>_dataFile">
                            <i class="fa-solid fa-file btn-icon"></i><liferay-ui:message key="CHOOSE_FILE" />
                            </button>
                            <span class="file-name pt-1" id="fileName"><liferay-ui:message key="NO_FILE_CHOSEN" /></span>
                            <div class=" col-md-3 ml-10">
                             <a href="#" id="viewTemplate" onclick="return showTemplate();" ><liferay-ui:message key="VIEW_TEMPLATE" /></a>
                            </div>
                        </alepo-core:div>
                    </alepo-core:div>

                    <alepo-core:div class="col-md-6 pb-2" style="display:none;">
                        <alepo-core:div class="row">
                            <label><alepo-core:message key="ISSUED_BY"/></label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <input id="issuedBy" type="text" name="_<%=pName%>_issuedBy" value='${issuedBy}'/>
                        </alepo-core:div>
                    </alepo-core:div>		
                    <alepo-core:div class="col-md-6 pb-2">
                        <alepo-core:div class="row">
                            <label><alepo-core:message key="COMMENT" /></label><font color="red">*</font>
                        </alepo-core:div>
                        <alepo-core:div class="row">	
                            <textarea id="TransferComment" name="_<%=pName%>_comment" class="required" maxchars="1024" size="300"/></textarea>
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2">
                        <alepo-core:div class="row">
                            <label><liferay-ui:message key="NUMBER_OF_THREADS"/></label>
                        </alepo-core:div>
                        <alepo-core:div class="row">
                            <select name="_<%=pName%>_numberOfThreads"  class="required">
                                <option value="1">1</option>
                                <option value="10">10</option>
                                <option value="20">20</option>
                                <option value="30">30</option>
                            </select>
                        </alepo-core:div>
                    </alepo-core:div>
                    <alepo-core:div class="col-md-6 pb-2 uploadProgressDiv" style="display:none">
                        <alepo-core:div class="row">  			      
                            <label> <liferay-ui:message key="FILE_UPLOAD_STATUS"/></label>
                        </alepo-core:div>
                        <alepo-core:div >
                            <alepo-core:div class="progress">
                                <div class="bar"></div >
                                <div class="percent">0%</div >
                            </alepo-core:div>
                            <alepo-core:div id="status"></alepo-core:div>
                            <alepo-core:div style="clear:both"></alepo-core:div>				                
                        </alepo-core:div>
                    </alepo-core:div>
                </alepo-core:div>
                <br/>
                <div class="actions alepo-card-footer p-3 mx-2">
                    <button id="bulk-transfer-submit" type="submit" class="submitbutton btn btn-primary"><i class="fa-solid fa-exchange-alt btn-icon"></i><liferay-ui:message key="INVENTORY_REPOSITORY_BUTTON_TRANSFER" />
                    </button>
                    <button id="cancel-button" type="button" class="cancel"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
                    </button>
                </div>
    </form>
</div>
</div>
<div id="importStatusDiv"></div>