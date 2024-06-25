<%@include file="../init.jsp"%>

<%
    String mode = GetterUtil.getString(request.getParameter("mode"));
    long recId = GetterUtil.getLong(request.getParameter("recId"));
    ZoneRateNames zoneRateNames = null;
    PortletURL createURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    createURL.setParameter("ENTITY", ZoneRateNames.class.getName());
    if (recId == 0L)
    {
    	zoneRateNames = ZoneRateNamesLocalServiceUtil.createZoneRateNames(recId);
        createURL.setParameter("CMD", "addVoiceRateName");
    }
    if (recId != 0L)
    {
        zoneRateNames = ZoneRateNamesLocalServiceUtil.getZoneRateNames(recId);
        createURL.setParameter("CMD", "updateVoiceRateName");
    }
    request.setAttribute("zoneRateNames", zoneRateNames);
    request.setAttribute("recId", recId);
%>

<% if("fromRatePlan".equals(mode)) { %>
	<div style="height:550px;width:1000px;">
<% } %>
<div class="card">	
       <form id="alepo-zoneratenames-fm" name="<portlet:namespace/>fm" action="<%=createURL%>" method="POST">
        <h4 class="alepo-card-header generic-text-color"><alepo-core:message key="ZONERATENAMES_ZONE_RATE_NAME" /></h4>
        <input type="hidden" name="<portlet:namespace/>zoneRateID" value="${zoneRateNames.zoneRateID}"/>
            <div class="alepo-card-body border-bottom card-border-color">
                <div class="row px-4 taglib-search-iterator">
                   <alepo-core:div  class="col-md-6 pb-2" dependson="zoneRateName">
                        <div class="row">
                            <label><alepo-core:message key="ZONERATENAMES_ZONE_RATE_NAME" dependson="zoneRateName"/></label>
                        </div>
                        <div class="row">
                            <alepo-core:input size="39" id="zoneRateName" name="zoneRateName" value="${zoneRateNames.zoneRateName }" maxlength="20" class=""/>
                        </div>
                    </alepo-core:div>
                    <alepo-core:div  class="col-md-6 pb-2" dependson="zoneRateDescription">
                        <div class="row">
                            <label><alepo-core:message key="ZONERATENAMES_ZONE_RATE_DESCRIPTION" /></label>
                        </div>
                        <div class="row">
                            <alepo-core:textarea name="zoneRateDescription" style="height: 48px;" maxchars="255" class="">${zoneRateNames.zoneRateDescription}</alepo-core:textarea>
                        </div>
                    </alepo-core:div>
                </div>
            </div>
            <alepo-core:div class="actions alepo-card-footer p-3 mx-2">
                <c:if test="${recId == 0}">
                    <button type="submit" id="save-button" dependson="save-voiceratenames-button"><i class="fa-solid fa-plus btn-icon"></i> <alepo-core:message key="SAVE"/></button>
                    <button type="reset" id="reset-button" class="reset-button" onclick="resetForm('alepo-zoneratenames-fm')"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <alepo-core:message key="RESET"/>
                    </button>
                </c:if>
                <c:if test="${recId != 0}">
                    <button type="submit" id="update-button" class="voiceRateUpdate" dependson="update-voiceratenames-button"><i class="fa-solid fa-pencil btn-icon"></i> <alepo-core:message key="UPDATE"/>
                    </button>
                    <button type="button" id="close" class="cancel-button" onclick="Liferay.Popup.close(this);" style="display:none;"><i class="fa-solid fa-xmark btn-outline-icon"></i> <alepo-core:message key="CANCEL" />
                    </button>
                </c:if>
                <button type="button" id="cancel-button" class="cancel-button voiceRateback" onclick="goToAddVoiceRatesPage()"><i class="fa-solid fa-xmark btn-outline-icon"></i> <alepo-core:message key="CANCEL"/>
                </button>
            </alepo-core:div>
        </form>
</div>
<h4 class="generic-text-color"><alepo-core:message key="ZONERATE_ZONE_RATELIST"/></h4>
<alepo-core:div>
	<input type="hidden" id="zoneRateIdAdded" value="${zoneRateNames.zoneRateName}" />
	<jsp:include page="/voicerates/voiceratenames_voicerates_list.jsp"></jsp:include>
</alepo-core:div>

<script type="text/javascript">
	jQuery(document).ready(function() {
		var recId = "${recId}";
		var mode='<%=mode%>';
		
		if(recId != 0 && (mode == "fromRatePlan")){
			$('.voiceRateUpdate').hide();
			$('#close').hide();
			$("#add-voicerate").hide();
			$(".voiceRateback").hide();
		}
		if (recId != 0 ) {
			$("#zoneRateName").attr('readonly','readonly');
			makeAjaxSubmit('alepo-zoneratenames-fm', false, true);
		} else {
			makeAjaxSubmit('alepo-zoneratenames-fm', false, true);
			$("#add-voicerate").attr('disabled','disabled');	
		}		
	});
	
	function onSuccessExecute(data){
		$("#add-voicerate").removeAttr('disabled');
		$("#zoneRateName").attr('readonly','readonly');
		oTableZoneRates.draw(true);
	}
	
	function goToAddVoiceRatesPage(){
		location.href='<%=renderURL.toString()%>';
	}
</script>
<% if("fromRatePlan".equals(mode)) { %>
	</div>
<% } %>