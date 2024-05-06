<% 
	String tt_pName = "troubleticket_WAR_troubleticket"; 
    long tt_plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, tt_pName);
	PortletURL tt_actionURL = PortletURLFactoryUtil.create(request, tt_pName, tt_plidVal, PortletRequest.ACTION_PHASE);
	
	PortletURL notesURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	notesURL.setParameter("mvcPath", "/troubleticket/notes_history.jsp");
	notesURL.setParameter("CMD", "notes");
	notesURL.setParameter("recId", "recIdVal");
	notesURL.setParameter("noteType", "noteTypeVal");
	notesURL.setWindowState(LiferayWindowState.POP_UP);
	
	PortletURL attachmentURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	attachmentURL.setParameter("mvcPath", "/troubleticket/troubleticket_attachment.jsp");
	attachmentURL.setParameter("CMD", "attachment");
	attachmentURL.setParameter("recId", "recIdVal");
	attachmentURL.setWindowState(LiferayWindowState.POP_UP);
%>
<script type="text/javascript">
	//Map for setting parameters and values for actionUrls
	var paramMap = new Map();
	var baseActionUrl = "<%=tt_actionURL%>";
	
	//Function for appending parameters and values which returns actionUrl
	function getActionUrl(paramMap)
	{
		var url = baseActionUrl;
		paramMap.forEach((value, key) => {
            url += "&&"+key+"="+value;
		});
        return url;
	}
	
	Date.prototype.addHours= function(h){
	    this.setHours(this.getHours()+h);
	    return this;
	}
	function getMembers(plid, JSONObject){
		var troubleTicketIndex = $('[name=<portlet:namespace/>troubleTicketIndex]').val();
		paramMap.clear();
		paramMap.set('CMD', 'getGroupMembers');
		paramMap.set('recId', troubleTicketIndex);
		paramMap.set('assignedTo', $('input[name=<portlet:namespace/>assignedTo]:checked').val());
	 	if($('[name=<portlet:namespace/>userGroupIndex]').val()>0){
			paramMap.set('userGroupIndex', $('[name=<portlet:namespace/>userGroupIndex]').val());
		}
		if($('[name=<portlet:namespace/>assignedAffiliateIndex]').val()>0){
			$('[name=<portlet:namespace/>userGroupIndex]').empty();
			$('[name=<portlet:namespace/>userGroupIndex]').val(null);
			paramMap.set('assignedAffiliateIndex', $('[name=<portlet:namespace/>assignedAffiliateIndex]').val());
		}
		var url = getActionUrl(paramMap);
	 	$.ajax({
			type: "POST",
			url: url,
			success: function(data)
			{
				if (data.statusCode == '0'){
					$("[name=<portlet:namespace/>ticketOwner]").empty();
					$("[name=<portlet:namespace/>ticketOwner]").append('<option value="0">Unassigned</option>');
					if (data.additional.member){
						var array=[];
						$.each(data.additional.member, function(key,value){
							array.push({"key" : key,"value"  : value});
						});
						array.sort(function (a, b) {
						    return a.value.localeCompare( b.value );
						});
						for(var i in array){
							var item=array[i];
							$('[name=<portlet:namespace/>ticketOwner]').append('<option value="' + item.key + '">' + item.value + '</option>');
						}
					}
					if(data.entity){
						$('[name=<portlet:namespace/>ticketOwner]').val(data.entity.TicketOwner);
					}
					$('#selectInternal').empty();
					$('#selectExternal').empty();
					$('#selectInternal').append('<option value="">Select</option>');
					$('#selectExternal').append('<option value="">Select</option>');
					if(data.additional.reply){
						$.each(data.additional.reply, function(key,value){
							if(value.Status == 1){
								if (value.Visibility == 0 || value.Visibility == 1){
									$('#selectInternal').append('<option value="' + key + '">' + value.Title + '</option>');
								}
								if (value.Visibility == 0 || value.Visibility == 2){
									$('#selectExternal').append('<option value="' + key + '">' + value.Title + '</option>');
								}
							}
						});
						JSONObject['reply'] = data.additional.reply; 
					} 
				}
			}
		});
	}
	function subcategoryOnChange(plid, JSONObject, setFromObject, data, savedAdditionalFields, savedSubCategoryIndex){
		var selectedSubcategory = $('[name=<portlet:namespace/>ttSubCategoryIndex]').val();
		$('[name=<portlet:namespace/>userGroupIndex]').empty();
		if (JSONObject[selectedSubcategory]){
			$('[name=<portlet:namespace/>severity]').val(JSONObject[selectedSubcategory].severity);
			$('[name=<portlet:namespace/>priority]').val(JSONObject[selectedSubcategory].priority);
			//$('[name=<portlet:namespace/>userGroupIndex]').append("<option value=''>-- Suggested Departments --</option>");
			$.each(JSONObject[selectedSubcategory].suggestedDepartments, function(key,value){
				$('[name=<portlet:namespace/>userGroupIndex]').append('<option value="' + key + '">' + value + '</option>');
			});
			/* $('[name=<portlet:namespace/>userGroupIndex]').append("<option disabled='disabled' value=''>-- Available Departments --</option>");
			$.each(JSONObject[selectedSubcategory].availableDepartments, function(key,value){
	        	$('[name=<portlet:namespace/>userGroupIndex]').append('<option value="' + key + '">' + value + '</option>');
			}); */
			if (setFromObject){
				if ($('[name=<portlet:namespace/>ticketDueDateSecond]').val() != undefined)
				{
				var newCreateDateObject = new Date(parseInt($('[name=<portlet:namespace/>ticketDueDateSecond]').val())).addHours(JSONObject[selectedSubcategory].sla);
				$('#dueDateLabel').text(getSearchDateFormat().format(newCreateDateObject));
				$('[name=<portlet:namespace/>ticketDueDate]').val($('#dueDateLabel').text());
				}
				if (data){
					$('[name=<portlet:namespace/>userGroupIndex]').val(data.UserGroupIndex);
				}
			}else {
				$('#dueDateLabel').text(getSearchDateFormat().format(new Date().addHours(JSONObject[selectedSubcategory].sla))+'');
				$('[name=<portlet:namespace/>ticketDueDate]').val($('#dueDateLabel').text());
			}
		}
		loadSubCategoryFields(JSONObject,savedAdditionalFields,savedSubCategoryIndex);
		getMembers(plid, JSONObject);
	}
	
	function getConfiguration(configGroup){
		return new Promise((resolve,reject)=>{
			try{
				var url = "<%=tt_actionURL%>";
				url=url+"&&CMD=getConfiguration&&configGroup="+configGroup;
				$.ajax({
					type: "POST",
					url: url,
					contentType: "application/json",     // Set the content type to JSON
					success: function(data) {
						resolve(data);
					},
					error: function(e) {
						reject(e);
					}
				});
			}
			catch(e){
				reject(e);
			}	
		})
	}
	
	async function loadSubCategoryFields(JSONObject, additionalFields, savedSubCategoryIndex) 
	{
		let sysParams = await getConfiguration("TroubleTickets");
		var key = $('[name=<portlet:namespace/>ttSubCategoryIndex]').val();
		var subCategoryObj = JSONObject[key];
		if (subCategoryObj && subCategoryObj.additionalDetails) 
		{
			var subCategoryAdditionalDetails = subCategoryObj.additionalDetails;
			if (subCategoryAdditionalDetails != '') 
			{
				subCategoryAdditionalDetails = JSON.parse(subCategoryAdditionalDetails);
				$(".subcategoryaddtionals").show();
				$("#subcateoryfields_0 tr").remove();
				$("#subcateoryfields_1 tr").remove();
				for (var i = 0; i < subCategoryAdditionalDetails.length; i++) 
				{
					var additionalDetail = subCategoryAdditionalDetails[i]
					var j = (i % 2 == 0) ? 0 : 1
					var table = document.getElementById("subcateoryfields_" + j);
					var row = table.insertRow(table.rows.length);
					var cell1 = row.insertCell(0);
					cell1.width = '26%';
					var t1 = document.createElement("label");
					var t = document.createTextNode(additionalDetail.label);
					t1.setAttribute("for", additionalDetail.label);
					t1.appendChild(t);
					if (additionalDetail.isMandatory) 
					{
						var font = document.createElement("font");
						font.setAttribute("color", "red");
						var f = document.createTextNode("*");
						font.appendChild(f);
						t1.appendChild(font);
					}
					cell1.appendChild(t1);
					var cell2 = row.insertCell(1);
					if (additionalDetail.type === 'dropDown') {
						var t2 = document.createElement("select");
						t2.id = additionalDetail.label + i;
						t2.name = additionalDetail.label;
						if(sysParams.additional.hasOwnProperty(additionalDetail.label)){
							sysParams.additional[additionalDetail.label]=" -- Select -- ,"+sysParams.additional[additionalDetail.label];
							sysParams.additional[additionalDetail.label].split(",").forEach(function(item){
								var option = document.createElement("option");
								option.value = item;
								option.text = item;
								t2.appendChild(option);
							});
						}
						if(additionalFields && savedSubCategoryIndex && key === savedSubCategoryIndex){
							t2.value = getAdditionalFieldsValue(additionalDetail.label, additionalFields);
							t2.readOnly = true;
						}
						var classes = additionalDetail.isMandatory ? 'required' : '';
						t2.className = classes + ' form-control';
					} else {
						var t2 = document.createElement("input");
						t2.id = additionalDetail.label + i;
						t2.name = additionalDetail.label;
						t2.type = 'text';
						if (additionalFields && savedSubCategoryIndex && key === savedSubCategoryIndex) {
							t2.value = getAdditionalFieldsValue(additionalDetail.label, additionalFields);
							t2.readOnly = true;
						}
						var classes = (additionalDetail.type === 'number') ? (additionalDetail.isMandatory ? 'number required' : 'number') : (additionalDetail.isMandatory ? 'required' : '');
						t2.className = classes + ' form-control';
					}
					cell2.appendChild(t2);
				}
			}
			else
			{
				$(".subcategoryaddtionals").hide();
				$("#subcateoryfields_0 tr").remove();
				$("#subcateoryfields_1 tr").remove();
				$('[name=<portlet:namespace/>additionalDetails]').val("");
			}
		}
		else
		{
			$(".subcategoryaddtionals").hide();
			$("#subcateoryfields_0 tr").remove();
			$("#subcateoryfields_1 tr").remove();
			$('[name=<portlet:namespace/>additionalDetails]').val("");
		}
	}
	function setSubcategory(plid, setFromObject,categoryIndex,additionalFields,raisedFor,newTicket){
		var JSONObject = new Object();
		var troubleTicketIndex = $('[name=<portlet:namespace/>troubleTicketIndex]').val();
		$('[name=<portlet:namespace/>ttSubCategoryIndex]').empty();
		paramMap.clear();
		paramMap.set('CMD', 'getSubcategory');
		paramMap.set('recId', troubleTicketIndex);
	 	if(categoryIndex){
	 		paramMap.set('category', categoryIndex);
	 	}else{
	 		paramMap.set('category', $('[name=<portlet:namespace/>ttCategoryIndex]').val());
	 	}
		var raisedForParameter = raisedFor?raisedFor:$('[name=<portlet:namespace/>raisedFor]').val(); 
		paramMap.set('raisedFor', raisedForParameter);
		var url = getActionUrl(paramMap);
		$.ajax({
			type: "POST",
			url: url,
			success: function(data)
			{
				var subCategoryAdditionalDetails;
				if (data.statusCode == '0'){
					$.each(data.additional, function(key,value){
					if((value.applicableFor).includes(raisedFor)){
						$('[name=<portlet:namespace/>ttSubCategoryIndex]').append('<option value="'+ key +'">' + value.name + '</option>');
						JSONObject[key] = value;
					}
					});
				}
				if (data.entity){
					$('[name=<portlet:namespace/>ttSubCategoryIndex]').val(data.entity.TtSubCategoryIndex);
					$('[name=<portlet:namespace/>userGroupIndex]').val(data.entity.UserGroupIndex);
					subcategoryOnChange(plid, JSONObject,setFromObject,data.entity);
					loadSubCategoryFields(JSONObject,data.entity.AdditionalDetails,data.entity.TtSubCategoryIndex);
					if (setFromObject){
						$('[name=<portlet:namespace/>severity]').val(data.entity.Severity);
						$('[name=<portlet:namespace/>priority]').val(data.entity.Priority);
					}
				}
				else{
					var subCategoryIndex = $('[name=<portlet:namespace/>ttSubCategoryIndex]').val();
					subcategoryOnChange(plid, JSONObject,setFromObject,data.entity);
					if (setFromObject && JSONObject[subCategoryIndex] != undefined){
						$('#dueDateLabel').text(getSearchDateFormat().format(new Date().addHours(JSONObject[subCategoryIndex].sla))+'');
						$('[name=<portlet:namespace/>ticketDueDate]').val($('#dueDateLabel').text());
					}
				}
			}
		});
		return JSONObject;
	}
	function setSubcategoryForBothCustomerAndAffiliate(plid, setFromObject,categoryIndex,additionalFields){
		var JSONObject = new Object();
		var troubleTicketIndex = $('[name=<portlet:namespace/>troubleTicketIndex]').val();
		$('[name=<portlet:namespace/>ttSubCategoryIndex]').empty();
		paramMap.clear();
		paramMap.set('CMD', 'getSubcategory');
		paramMap.set('recId', troubleTicketIndex);
	 	if(categoryIndex){
	 		paramMap.set('category', categoryIndex);
	 	}else{
	 		paramMap.set('category', $('[name=<portlet:namespace/>ttCategoryIndex]').val());
	 	}
	 	var url = getActionUrl(paramMap); 
		$.ajax({
			type: "POST",
			url: url,
			success: function(data)
			{
				var subCategoryAdditionalDetails;
				if (data.statusCode == '0'){
					$.each(data.additional, function(key,value){
						$('[name=<portlet:namespace/>ttSubCategoryIndex]').append('<option value="'+ key +'">' + value.name + '</option>');
						JSONObject[key] = value;	
					});
				}
				if (data.entity){
					$('[name=<portlet:namespace/>ttSubCategoryIndex]').val(data.entity.TtSubCategoryIndex);
					$('[name=<portlet:namespace/>userGroupIndex]').val(data.entity.UserGroupIndex);
					subcategoryOnChange(plid, JSONObject,setFromObject,data.entity);
					loadSubCategoryFields(JSONObject,data.entity.AdditionalDetails,data.entity.TtSubCategoryIndex);
					if (setFromObject){
						$('[name=<portlet:namespace/>severity]').val(data.entity.Severity);
						$('[name=<portlet:namespace/>priority]').val(data.entity.Priority);
					}
				}
				else{
					var subCategoryIndex = $('[name=<portlet:namespace/>ttSubCategoryIndex]').val();
					subcategoryOnChange(plid, JSONObject,setFromObject,data.entity);
					if (setFromObject){
						$('#dueDateLabel').text(getSearchDateFormat().format(new Date().addHours(JSONObject[subCategoryIndex].sla))+'');
						$('[name=<portlet:namespace/>ticketDueDate]').val($('#dueDateLabel').text());
					}
				}
			}
		});
		return JSONObject;
	}
	function getAdditionalFieldsValue(keyLabel,additionalFields){
		var data = jQuery.parseJSON(additionalFields);
		var value;
		$.each(data, function(key, item){
			if(item[keyLabel]){
				value=item[keyLabel];	
			}  
		})
		return value;
	}
	function setCategory(plid,ttType,ttCategoryIndex,ttCategoryName,tRaisedFor){
		var JSONObject = new Object();
		var troubleTicketIndex = $('[name=<portlet:namespace/>troubleTicketIndex]').val();
		$('[name=<portlet:namespace/>ttCategoryIndex]').empty();
		$('[name=<portlet:namespace/>ttCategoryIndex]').append("<option value=''>-- Suggested Categories --</option>");
		$('[name=<portlet:namespace/>ttSubCategoryIndex]').empty();
		paramMap.clear();
		paramMap.set('CMD', 'getTTCategoryList');
		paramMap.set('recId', troubleTicketIndex);
		paramMap.set('TTType', ttType);
		var url = getActionUrl(paramMap);
	 	$.ajax({
			type: "POST",
			url: url,
			success: function(data)
			{
				if(data.statusCode == '0')
				{
					if(typeof data.additional !=='undefined')
					{
						$.each(data.additional.rowMap, function(key,value){
							if((value.ttApplicableFor).includes(tRaisedFor)){
								$('[name=<portlet:namespace/>ttCategoryIndex]').append('<option value="'+ value.TTCATEGORYINDEX +'">' + value.TTCATEGORYNAME + '</option>');
								JSONObject[key] = value;
			        	}
						});	
					}
					if(ttCategoryIndex){
						$('[name=<portlet:namespace/>ttCategoryIndex]').val(ttCategoryIndex);
					}
				}
			}
	 	});
		return JSONObject;	
	}
	function setCategoryForBothCustomerAndAffiliate(plid,ttType,ttCategoryIndex,ttCategoryName){
		var JSONObject = new Object();
		var troubleTicketIndex = $('[name=<portlet:namespace/>troubleTicketIndex]').val();
		$('[name=<portlet:namespace/>ttCategoryIndex]').empty();
		$('[name=<portlet:namespace/>ttCategoryIndex]').append("<option value=''>-- Suggested Categories --</option>");
		$('[name=<portlet:namespace/>ttSubCategoryIndex]').empty();
		paramMap.clear();
		paramMap.set('CMD', 'getTTCategoryListForBothCustomerAndAffiliate');
		paramMap.set('recId', troubleTicketIndex);
		paramMap.set('TTType', ttType);
		var url = getActionUrl(paramMap);
	 	$.ajax({
			type: "POST",
			url: url,
			success: function(data)
			{
				$.each(data.additional.rowMap, function(key,value){
						$('[name=<portlet:namespace/>ttCategoryIndex]').append('<option value="'+ value.TTCATEGORYINDEX +'">' + value.TTCATEGORYNAME + '</option>');
						JSONObject[key] = value;
				});
				if(ttCategoryIndex){
					$('[name=<portlet:namespace/>ttCategoryIndex]').val(ttCategoryIndex);
				}
			}
	 	});
		return JSONObject;
	}
	function changingSlaTimeOnSubcategory(plid,selectedSubCategoryValue){
		var JSONObject = new Object();
		var troubleTicketIndex = $('[name=<portlet:namespace/>troubleTicketIndex]').val();
		paramMap.clear();
		paramMap.set('CMD', 'getSubcategory');
		paramMap.set('recId', troubleTicketIndex);
		paramMap.set('category', $('[name=<portlet:namespace/>ttCategoryIndex]').val());
		var url = getActionUrl(paramMap);
	    $.ajax({
			type: "POST",
			url: url,
			success: function(data)
            {	
				if (data.statusCode == '0'){
					$.each(data.additional, function(key,value){
						//$('[name=<portlet:namespace/>ttSubCategoryIndex]').append('<option value="'+ key +'">' + value.name + '</option>');
						JSONObject[key] = value;
					});
				}
	            var subCategoryIndex = selectedSubCategoryValue;
                $('#dueDateLabel').text(getSearchDateFormat().format(new Date().addHours(JSONObject[subCategoryIndex].sla))+'');
				$('[name=<portlet:namespace/>ticketDueDate]').val($('#dueDateLabel').text()); 
				subcategoryOnChange(troubleTicketPlid,JSONObject);
	        }
	        });
	}
	function getUserList(label, url){
		var popupId = '';
		var localizedLang = '';
		if(label=='customer')
		{
			localizedLang = '<liferay-ui:message key="USER_INFORMATION" />';
			popupId = 'customerPopup';
		}
		else
		{
			localizedLang = '<liferay-ui:message key="AFFILIATE_INFORMATION" />';
			popupId = 'affiliatePopup';
		}
		modalPopup(localizedLang, url.toString(), '800', '800', popupId);
	}
	function setUserDetails(plid)
	{
		var userIndex = $('[name=<portlet:namespace/>subscriberIndex]').val();
		var userDetailsURL = '';
		paramMap.clear();
	 	if (userIndex != '0'){
	 		paramMap.set('CMD', 'getUserTemplate');
			paramMap.set('userIndex', userIndex);
			userDetailsURL = getActionUrl(paramMap);
	 	}
	 	else{
			return;
		 }
		$.ajax({
			type: "POST",
			url: userDetailsURL,
			beforeSend: function(){
			return true;
			}, 
			success: function(data)
			{
				if (data.statusCode == '0'){
					$.each(data.additional, function(key,value){
						$('#' + key.replace(".","_").toUpperCase()).text(value);
					});
					if (!Object.keys) {
						Object.keys = function(obj) {
							var keys = [];
							for (var i in obj) {
								if (obj.hasOwnProperty(i)) {
									keys.push(i);
								}
							}
							return keys;
						};
					}
					if (data.additional && Object.keys(data.additional).length > 0){
						$("#usersInfo").show();
					}
				}
			}
		});
	}
	function viewNotes(type){
		var troubleTicketIndex = $('[name=<portlet:namespace/>troubleTicketIndex]').val();
		var notesUrl = "<%=notesURL%>";
		notesUrl = notesUrl.replace("recIdVal", troubleTicketIndex);
		var localizedLang = '<liferay-ui:message key="INTERNAL_NOTES" />';
		if(type == 'EXTERNAL_NOTES'){
			localizedLang = '<liferay-ui:message key="EXTERNAL_NOTES" />';
			notesUrl = notesUrl.replace("noteTypeVal", "externalComments");
		}
		else
		{
			notesUrl = notesUrl.replace("noteTypeVal", "internalComments");
		}
		modalPopup(localizedLang, notesUrl.toString(),'1000','600');
	}
	function addAttachments(){
		var troubleTicketIndex = $('[name=<portlet:namespace/>troubleTicketIndex]').val();
		var attachmentUrl = "<%=attachmentURL%>";
		attachmentUrl = attachmentUrl.replace("recIdVal", troubleTicketIndex);
		var localizedLang = '<liferay-ui:message key="UPLOAD_ATTACHMENT" />';
		modalPopup(localizedLang, attachmentUrl.toString(), '430', '340');
	}
	function getLockStatus(lockDetailsURL){
		$.ajax({
			type: "POST",
			url: lockDetailsURL,
			beforeSend: function(){
			return true;
			}, 
			success: function(data)
			{
				//var ttType = $('[name=<portlet:namespace/>troubleTicketType]').val()
				//setCategory(troubleTicketPlid,ttType);
				if (data.additional.statusCode == '101'){
					$(".lockAlert").show('slow',function(){
						  $(".lockAlert").hide(25000);
					});
					showWarningAlert('',data.additional.statusText);
					//$('.lockButton').attr('disabled','disabled');
				}else if(data.additional.statusCode == '100'){
					$('#alepo-troubleticket-fm').find('input, textarea, button, select').removeAttr('disabled');
					$('.attachments').find('input, textarea, button, select').removeAttr('disabled');
					$('.lockButton').css('visibility','hidden');
					//$('[name=<portlet:namespace/>userGroupIndex]').attr('disabled','disabled');
				}
			}
		});
	}
</script>