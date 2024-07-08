<jsp:directive.include file="../init.jsp" />

<%
	String ratePlanIndex = request.getParameter("recId");
	
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"rateplanperiod_WAR_ratingcharging");
	PortletURL formRPPURL = PortletURLFactoryUtil.create(request, "rateplanperiod_WAR_ratingcharging",plidVal, PortletRequest.RENDER_PHASE);
	formRPPURL.setParameter("mvcPath", "/rateplanperiod/rateplanperiod_form.jsp");
	formRPPURL.setParameter("CMD", "form");
	formRPPURL.setParameter("recId", ratePlanIndex);
	formRPPURL.setParameter("ENTITY",RatePlanPeriod.class.getName());
	formRPPURL.setWindowState(LiferayWindowState.POP_UP);

	PortletURL editRPPURL = PortletURLFactoryUtil.create(request, "rateplanperiod_WAR_ratingcharging",plidVal, PortletRequest.RENDER_PHASE);
	editRPPURL.setParameter("mvcPath", "/rateplanperiod/rateplanperiod_edit.jsp");
	editRPPURL.setParameter("CMD", "edit");
	editRPPURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL deleteRatePlanPeriod = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	deleteRatePlanPeriod.setParameter("CMD", "deleteRatePlanPeriod");
	deleteRatePlanPeriod.setParameter("ENTITY",RatePlanPeriod.class.getName());
%>
<script type="text/javascript">
	
	function getRatePlanPeriodUrl()
	{
		var url = "<%=formRPPURL%>";
		modalPopup('<liferay-ui:message key="RATEPLAN_PERIOD" />', url, '1000','1000');	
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
		var return_url = 'onclick="modalPopup(\'<liferay-ui:message key="RATE_PLAN_PERIOD"/>\',\'' + url + '\',\'1000\',\'1000\')"';
		return "<a href='javascript:;;' "+return_url +">"+ sb+ "</a>";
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

	function getRatePlanId(formId, data)
	{
		var val = $("#ratePlanIndex").val()=="" ? -1 : $("#ratePlanIndex").val();
		data['appFilter']="table.rateplanperiod.RATEPLANINDEX:"+ val;
	}
</script>
<alepo-datatable:datatable tableIdentifier="oTableRatePlanPeriod"	
	datatableColumns="
		checkbox,
		table.rateplanperiod.RATEPLANINDEX,
		table.rateplanperiod.DAYSINWEEK@DAYSINWEEK1,
		table.rateplanperiod.DAYSINWEEK@DAYS_IN_WEEK,
		table.rateplanperiod.STARTTIME@START_TIME,
		table.rateplanperiod.ENDTIME,
		table.rateplanperiod.USAGESECTIONCODE,
		table.rateplanperiod.HOLIDAYPOLICYINDEX"
	queryId="rateplanperiod.list" 	
	languageKeyPrefix="RATEPLANPERIOD"
	entityClass="<%=RatePlanPeriod.class.getName()%>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	beforecallbackfunction="getRatePlanId"
	hiddenColumnsIndex="1"
	deleteKeyColumnIndex="1"
	linkColumnIndex="2"
	addVisible="false" 	
	deleteVisible="false" showUpdateLink="false" addUpdateWithPopup="false">
	<fnrender columnIndex="3">	
		 return showDaysInWeek(row['DAYSINWEEK@DAYS_IN_WEEK'], row['RATEPLANINDEX'], row['STARTTIME@START_TIME'], row['HOLIDAYPOLICYINDEX']) ;
	</fnrender>
	<fnrender columnIndex="4">	
		return showTime(row['STARTTIME@START_TIME']) ;
    </fnrender>
    <fnrender columnIndex="5">	
    	return showTime(row['ENDTIME']) ;
    </fnrender>
 	<fnrender columnIndex="0"> 
		return "<input type='checkbox' name='deleteItem1'" + " value='ratePlanIndex="+row['RATEPLANINDEX']+"@@daysInWeek="+row['DAYSINWEEK@DAYSINWEEK1']+"@@startTime="+row['STARTTIME@START_TIME']+"@@holidayPolicyIndex="+row['HOLIDAYPOLICYINDEX']+"'"+" 
		onclick=\"checkAllRev('deleteItem1','check','oTableRatePlanPeriod_delete-button','oTableRatePlanPeriod-table');\" />";
	</fnrender>
 	
 	<actionHTML>
		<button type="button" id="add-button" class="addbutton float-right" onClick="javascript:getRatePlanPeriodUrl();">
            <i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key="RATEPLANPERIOD_ADD"/>
        </button>
        <button id="oTableRatePlanPeriod_delete-button" class="delete-button float-right" type="button"
        onClick="javascript:confirmDelRecords('delmultiple', '<%=deleteRatePlanPeriod.toString()%>', oTableRatePlanPeriod,'','','json','deleteItem1','');" style="display: none;">
            <i class="fa-regular fa-trash-can btn-icon"></i> <liferay-ui:message key="RATEPLANPERIOD_DELETE"/>
        </button>
    </actionHTML>
   
</alepo-datatable:datatable>
