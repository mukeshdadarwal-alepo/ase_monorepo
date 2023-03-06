<jsp:directive.page isELIgnored="false"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.GetterUtil" />
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.HttpUtil"/>
<jsp:directive.page import="com.alepo.se.administrator.processor.list.SQLTableAjaxProcessor"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page import="com.liferay.portlet.PortletURLFactoryUtil"/>
<%
	String strutsAction = "/ase/rateplanperiod_action";
	String ratePlanIndex = request.getParameter("recId");
	String RatePlanPeriodPortlet = "rateplanperiod_WAR_ratingcharging5231";
	HttpServletRequest httpRequest = PortalUtil.getHttpServletRequest(renderRequest);
	long RatePlanPeriodPLID = PortalUtil.getPlidFromPortletId(themeDisplay.getScopeGroupId(), RatePlanPeriodPortlet);
	
	renderURL.setParameter("struts_action", strutsAction);
	renderURL.setParameter("CMD", "form");
	renderURL.setParameter("recId", "value");
	renderURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL formRPPURL = PortletURLFactoryUtil.create(httpRequest, RatePlanPeriodPortlet, RatePlanPeriodPLID, PortletRequest.RENDER_PHASE);
	formRPPURL.setParameter("struts_action", strutsAction);
	formRPPURL.setParameter("CMD", "form");
	formRPPURL.setParameter("recId", ratePlanIndex);
	formRPPURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL editRPPURL = PortletURLFactoryUtil.create(httpRequest, RatePlanPeriodPortlet, RatePlanPeriodPLID, PortletRequest.RENDER_PHASE);
	editRPPURL.setParameter("struts_action", strutsAction);
	editRPPURL.setParameter("CMD", "edit");
	editRPPURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL cloneUrl = PortletURLFactoryUtil.create(httpRequest, RatePlanPeriodPortlet, RatePlanPeriodPLID, PortletRequest.RENDER_PHASE);
	cloneUrl.setParameter("struts_action", strutsAction);
	cloneUrl.setParameter("CMD", "cloneRatePlanPeriod");
	cloneUrl.setParameter("recId", ratePlanIndex);
	cloneUrl.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL deleteRatePlanPeriod = actionURL;
	deleteRatePlanPeriod.setParameter("struts_action", strutsAction);
	deleteRatePlanPeriod.setParameter("CMD", "deleteRatePlanPeriod");
	deleteRatePlanPeriod.setParameter("ENTITY",RatePlanPeriod.class.getName());
	
	String unRatedTime = "0";
%>
<script type="text/javascript">
	function getRatePlanPeriodUrl()
	{
		var url = "<%=formRPPURL%>";
		popup('Rate Plan Period', url);	
	}

	function showDaysInWeek(daysinweek, rateplanindex, starttime, holidayindex)
	{
		var sb = "";
        var dayOfWeek = daysinweek;
        var saturday = parseInt(dayOfWeek / 64);
        dayOfWeek %= 64;
        var friday = parseInt(dayOfWeek / 32);
        dayOfWeek %= 32;
        var thursday = parseInt(dayOfWeek / 16);
        dayOfWeek %= 16;
        var wednesday = parseInt(dayOfWeek / 8);
        dayOfWeek %= 8;
        var tuesday = parseInt(dayOfWeek / 4);
        dayOfWeek %= 4;
        var monday = parseInt(dayOfWeek / 2);
        dayOfWeek %= 2;
        var sunday = parseInt(dayOfWeek);
        if (sunday == 1 && monday == 1 && tuesday == 1 && wednesday == 1 && thursday == 1 && friday == 1
                && saturday == 1)
        {
            sb = sb + "Sun - Sat";
        }
        else
        {
            if (sunday == 1)
            {
                sb = sb + "Sun ";
            }
            if (monday == 1)
            {
                sb = sb + "Mon ";
            }
            if (tuesday == 1)
            {
                sb= sb +  "Tue ";
            }
            if (wednesday == 1)
            {
                sb = sb + "Wed ";
            }
            if (thursday == 1)
            {
                sb = sb + "Thu ";
            }
            if (friday == 1)
            {
                sb = sb + "Fri ";
            }
            if (saturday == 1)
            {
                sb = sb + "Sat";
            }
        }
        var url = '<%=editRPPURL%>' + 
					'&' + 'rateplanindex=' + rateplanindex  + 
					'&' + 'starttime=' + starttime + 	
					'&' + 'daysinweek=' + daysinweek + 	
					'&' + 'holidayindex=' + holidayindex;
		<%	if(GetterUtil.getString(request.getParameter("View_mode")).equals("readonly")){ %>
				url = url+ '&' + 'View_mode=' + 'readonly';
		<%	} %>
		return "<a href=\"javascript:;;\" onClick=\"modalPopup('Rate Plan Period','" + url + "');\">" + sb + "</a>";	  
	}

	function showTime(time)
	{
		var sb = time;
		var strLength = time.length;
		var timeFormatted = '';
		if(strLength == 1)
		{
			timeFormatted = "00:0" + time;
		}
		else if(strLength == 2)
		{
			timeFormatted = "00:" + time;
		}
		else if(strLength == 3)
		{
			var min = sb.substring(strLength - 2);
			var hrs = sb.substring(0,strLength - 2);
			timeFormatted = "0" + hrs + ":" + min;
		}
		else 
		{
			var min = sb.substring(strLength - 2);
			var hrs = sb.substring(0,strLength - 2);
			timeFormatted = hrs + ":" + min;
		}
		return timeFormatted;
	}

	function cloneUrl(daysinweek, rateplanindex, starttime, holidayindex)
	{
		var sb = "";
        var dayOfWeek = daysinweek;
        var saturday = parseInt(dayOfWeek / 64);
        dayOfWeek %= 64;
        var friday = parseInt(dayOfWeek / 32);
        dayOfWeek %= 32;
        var thursday = parseInt(dayOfWeek / 16);
        dayOfWeek %= 16;
        var wednesday = parseInt(dayOfWeek / 8);
        dayOfWeek %= 8;
        var tuesday = parseInt(dayOfWeek / 4);
        dayOfWeek %= 4;
        var monday = parseInt(dayOfWeek / 2);
        dayOfWeek %= 2;
        var sunday = parseInt(dayOfWeek);
        if (sunday == 1 && monday == 1 && tuesday == 1 && wednesday == 1 && thursday == 1 && friday == 1
                && saturday == 1)
        {
            sb = sb + "Sun - Sat";
        }
        else
        {
            if (sunday == 1)
            {
                sb = sb + "Sun ";
            }
            if (monday == 1)
            {
                sb = sb + "Mon ";
            }
            if (tuesday == 1)
            {
                sb= sb +  "Tue ";
            }
            if (wednesday == 1)
            {
                sb = sb + "Wed ";
            }
            if (thursday == 1)
            {
                sb = sb + "Thu ";
            }
            if (friday == 1)
            {
                sb = sb + "Fri ";
            }
            if (saturday == 1)
            {
                sb = sb + "Sat";
            }
        }
        sb = "Clone";
		var url = '<%=cloneUrl%>' +
					'&' + 'ratePlanIndex=' + rateplanindex + 
					'&' + 'startTime=' + starttime + 	
					'&' + 'daysinweek=' + daysinweek + 	
					'&' + 'holidayPolicyIndex=' + holidayindex;
		<%	if(GetterUtil.getString(request.getParameter("View_mode")).equals("readonly")) { %>
				url = url+ '&' + 'View_mode=' + 'readonly';
		<%	} %>
		return "<a href=\"javascript:;;\" onClick=\"modalPopup('RatePlanPeriod','" + url + "');\">" + sb + "</a>";								
       
	}

	function showUnratedTime()
	{		
		$.ajax({
			url:  '<%=ctxPath%>/html/calculateUnratedTime.jsp?recId=<%=ratePlanIndex%>',
			type: 'POST', 
			dataType: 'json',
			beforeSend: function(){
				$('.response').remove();
			}, 
			success: function(data) {
				$.unblockUI();
				$('#RateGroupUnRatedTime').html('Unrated Time: <font color=RED>'+ data.result+'</font>');
			}
		});
	}
	
	function getRatePlanId()
	{
		var val = $("#ratePlanIndex").val()=="" ? -1 : $("#ratePlanIndex").val();
		return val;
	}
</script>
<alepo-datatable:datatable tableIdentifier="oTableRatePlanPeriod"	
	datatableColumns="
		table.rateplanperiod.RATEPLANINDEX,
		table.rateplanperiod.DAYSINWEEK@DAYSINWEEK1,
		table.rateplanperiod.DAYSINWEEK@DAYS_IN_WEEK,
		table.rateplanperiod.STARTTIME@START_TIME,
		table.rateplanperiod.ENDTIME,
		table.rateplanperiod.USAGESECTIONCODE,
		table.rateplanperiod.HOLIDAYPOLICYINDEX,
		deleteParam,
		checkbox"
	searchColumns=""	
	queryId="rateplanperiod.list" 	
	deleteCMD="deleteRatePlanPeriod"	
	languageKeyPrefix="RATEPLANPERIOD"
	entityClass="<%=RatePlanPeriod.class.getName()%>" 		
	hidddenColumnsIndex="0,7" 
	addVisible="false" 	
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false">
	<fnrender columnIndex="2">	
		 return showDaysInWeek(oObj.aData[2], oObj.aData[0], oObj.aData[3], oObj.aData[6]) ;
	</fnrender>
	<fnrender columnIndex="3">	
		return showTime(oObj.aData[3]) ;
    </fnrender>
    <fnrender columnIndex="4">	
    	return showTime(oObj.aData[4]) ;
    </fnrender>
	<fnrender columnIndex="7">	
		return "ratePlanIndex="+oObj.aData[0]+",daysInWeek="+oObj.aData[1]+",startTime="+oObj.aData[3]+",holidayPolicyIndex="+oObj.aData[6]; 
 	</fnrender>
    <fnrender columnIndex="8"> 
		return "<input type='checkbox' name='deleteItem1'" +  " value='"+ oObj.aData[7] + "'" + " onClick=\"checkAllRev('deleteItem1');\" />"
	</fnrender>
   
	<actionHTML>
		<input type="button" id="add-button" class="addbutton" value='<liferay-ui:message key="RATEPLANPERIOD_ADD"/>' onClick="javascript:getRatePlanPeriodUrl();"/>
		<input class="delete-button" type="Button" value="<liferay-ui:message key="RATEPLANPERIOD_DELETE"/>"
		onClick="javascript:confirmDelRecords('delmultiple', '<%=deleteRatePlanPeriod.toString()%>', oTableRatePlanPeriod,'','','json','deleteItem1','');"
		style="display: none;" />
    </actionHTML>
	<searchColumnValues columnName="table.rateplan.RATEPLANINDEX">
		<%=ratePlanIndex+"="+ratePlanIndex%>
	</searchColumnValues>
	<fnServerDataAdditionalJS>
		{ 'name': 'appFilter',      'value': 'table.rateplanperiod.RATEPLANINDEX:' + getRatePlanId()},	
	</fnServerDataAdditionalJS>
</alepo-datatable:datatable>
<form id="alepo-rateplanperiod-list" name="fm">
	<!--<div id ="RateGroupUnRatedTime" style="text-align: left"><liferay-ui:message key="UNRATED_TIME"/>:: <font color=RED>0 <font color=RED></font></div>-->
</form>