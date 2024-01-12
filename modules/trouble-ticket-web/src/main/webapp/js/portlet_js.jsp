<script type="text/javascript">
	Date.prototype.addHours= function(h){
	    this.setHours(this.getHours()+h);
	    return this;
	}
	function getMembers(plid, JSONObject){
		var troubleTicketIndex = $('[name=<portlet:namespace/>troubleTicketIndex]').val();
		var url = Liferay.PortletURL.createActionURL();
	 	url.setWindowState('exclusive');
	 	url.setPlid(plid);
	 	url.setPortletId('troubleticket_WAR_troubleticket5231');
	 	url.setParameter("struts_action","/ase/troubleticket_action");
	 	url.setParameter("CMD","getGroupMembers");
	 	url.setParameter("recId", troubleTicketIndex);
	 	url.setParameter("assignedTo",$('input[name=<portlet:namespace/>assignedTo]:checked').val());
	 	if($('[name=<portlet:namespace/>userGroupIndex]').val()>0){
			url.setParameter("userGroupIndex",$('[name=<portlet:namespace/>userGroupIndex]').val());
		}
		if($('[name=<portlet:namespace/>assignedAffiliateIndex]').val()>0){
			$('[name=<portlet:namespace/>userGroupIndex]').empty();
			$('[name=<portlet:namespace/>userGroupIndex]').val(null);
			url.setParameter("assignedAffiliateIndex",$('[name=<portlet:namespace/>assignedAffiliateIndex]').val());
		}
	 	$.ajax({
			type: "POST",
			url: url,
			success: function(data)
			{
				var json = JSON.parse(data);
				if (json.statusCode == '0'){
					$("[name=<portlet:namespace/>ticketOwner]").empty();
					$("[name=<portlet:namespace/>ticketOwner]").append('<option value="0">Unassigned</option>');
					if (json.additional.member){
						var array=[];
						$.each(json.additional.member, function(key,value){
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
					if(json.entity){
						$('[name=<portlet:namespace/>ticketOwner]').val(json.entity.TicketOwner);
					}
					$('#selectInternal').empty();
					$('#selectExternal').empty();
					$('#selectInternal').append('<option value="">Select</option>');
					$('#selectExternal').append('<option value="">Select</option>');
					if(json.additional.reply){
						$.each(json.additional.reply, function(key,value){
							if(value.Status == 1){
								if (value.Visibility == 0 || value.Visibility == 1){
									$('#selectInternal').append('<option value="' + key + '">' + value.Title + '</option>');
								}
								if (value.Visibility == 0 || value.Visibility == 2){
									$('#selectExternal').append('<option value="' + key + '">' + value.Title + '</option>');
								}
							}
						});
						JSONObject['reply'] = json.additional.reply; 
					} 
				}
			}
		});
	}
	function subcategoryOnChange(plid, JSONObject,setFromObject, json,savedAdditionalFields,savedSubCategoryIndex){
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
				var newCreateDateObject = new Date(parseInt($('[name=<portlet:namespace/>ticketDueDateSecond]').val())).addHours(JSONObject[selectedSubcategory].sla);			
				$('#dueDateLabel').text(searchDateFormat.format(newCreateDateObject));
				$('[name=<portlet:namespace/>ticketDueDate]').val($('#dueDateLabel').text());
				$('[name=<portlet:namespace/>userGroupIndex]').val(json.UserGroupIndex);
			}else {
				$('#dueDateLabel').text(searchDateFormat.format(new Date().addHours(JSONObject[selectedSubcategory].sla))+'');
				$('[name=<portlet:namespace/>ticketDueDate]').val($('#dueDateLabel').text());
			}
		}
		loadSubCategoryFields(JSONObject,savedAdditionalFields,savedSubCategoryIndex);
		getMembers(plid, JSONObject);
	}
	function loadSubCategoryFields(JSONObject, additionalFields, savedSubCategoryIndex) 
	{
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
					var t2 = document.createElement("input");
					t2.id = additionalDetail.label + i;
					t2.name = additionalDetail.label
					t2.type = 'text'
					if (additionalFields && savedSubCategoryIndex && key === savedSubCategoryIndex) 
					{
						t2.value = getAdditionalFieldsValue(additionalDetail.label, additionalFields)
						t2.readOnly = true;
					}
					var classes = (additionalDetail.type === 'number') ? (additionalDetail.isMandatory ? 'number required' : 'number') : (additionalDetail.isMandatory ? 'required' : '');
					t2.className = classes;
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
	function setSubcategory(plid, setFromObject,categoryIndex,additionalFields,raisedFor){
		var JSONObject = new Object();
		var troubleTicketIndex = $('[name=<portlet:namespace/>troubleTicketIndex]').val();
		$('[name=<portlet:namespace/>ttSubCategoryIndex]').empty();
	 	var url = Liferay.PortletURL.createActionURL();
	 	url.setWindowState('exclusive');
	 	url.setPlid(plid);
	 	url.setPortletId('troubleticket_WAR_troubleticket5231');
	 	url.setParameter("recId", troubleTicketIndex);
	 	url.setParameter("struts_action","/ase/troubleticket_action");
	 	url.setParameter("CMD","getSubcategory");
	 	if(categoryIndex){
	 		url.setParameter("category",categoryIndex);
	 	}else{
	 		url.setParameter("category",$('[name=<portlet:namespace/>ttCategoryIndex]').val());
	 	}
		var raisedForParameter = raisedFor?raisedFor:$('[name=<portlet:namespace/>raisedFor]').val(); 
		url.setParameter("raisedFor",raisedForParameter);
		$.ajax({
			type: "POST",
			url: url,
			success: function(data)
			{
				var json = JSON.parse(data);
				var subCategoryAdditionalDetails;
				if (json.statusCode == '0'){
					$.each(json.additional, function(key,value){
					if((value.applicableFor).includes(raisedFor)){
						$('[name=<portlet:namespace/>ttSubCategoryIndex]').append('<option value="'+ key +'">' + value.name + '</option>');
						JSONObject[key] = value;
					}
					});
				}
				if (json.entity){
					$('[name=<portlet:namespace/>ttSubCategoryIndex]').val(json.entity.TtSubCategoryIndex);
					$('[name=<portlet:namespace/>userGroupIndex]').val(json.entity.UserGroupIndex);
					subcategoryOnChange(plid, JSONObject,setFromObject,json.entity);
					loadSubCategoryFields(JSONObject,json.entity.AdditionalDetails,json.entity.TtSubCategoryIndex);
					if (setFromObject){
						$('[name=<portlet:namespace/>severity]').val(json.entity.Severity);
						$('[name=<portlet:namespace/>priority]').val(json.entity.Priority);
					}
				}
				else{
					var subCategoryIndex = $('[name=<portlet:namespace/>ttSubCategoryIndex]').val();
					subcategoryOnChange(plid, JSONObject,setFromObject,json.entity);
					if (setFromObject){
						$('#dueDateLabel').text(searchDateFormat.format(new Date().addHours(JSONObject[subCategoryIndex].sla))+'');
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
	 	var url = Liferay.PortletURL.createActionURL();
	 	url.setWindowState('exclusive');
	 	url.setPlid(plid);
	 	url.setPortletId('troubleticket_WAR_troubleticket5231');
	 	url.setParameter("recId", troubleTicketIndex);
	 	url.setParameter("struts_action","/ase/troubleticket_action");
	 	url.setParameter("CMD","getSubcategory");
	 	if(categoryIndex){
	 		url.setParameter("category",categoryIndex);
	 	}else{
	 		url.setParameter("category",$('[name=<portlet:namespace/>ttCategoryIndex]').val());
	 	}
		$.ajax({
			type: "POST",
			url: url,
			success: function(data)
			{
				var json = JSON.parse(data);
				var subCategoryAdditionalDetails;
				if (json.statusCode == '0'){
					$.each(json.additional, function(key,value){
						$('[name=<portlet:namespace/>ttSubCategoryIndex]').append('<option value="'+ key +'">' + value.name + '</option>');
						JSONObject[key] = value;	
					});
				}
				if (json.entity){
					$('[name=<portlet:namespace/>ttSubCategoryIndex]').val(json.entity.TtSubCategoryIndex);
					$('[name=<portlet:namespace/>userGroupIndex]').val(json.entity.UserGroupIndex);
					subcategoryOnChange(plid, JSONObject,setFromObject,json.entity);
					loadSubCategoryFields(JSONObject,json.entity.AdditionalDetails,json.entity.TtSubCategoryIndex);
					if (setFromObject){
						$('[name=<portlet:namespace/>severity]').val(json.entity.Severity);
						$('[name=<portlet:namespace/>priority]').val(json.entity.Priority);
					}
				}
				else{
					var subCategoryIndex = $('[name=<portlet:namespace/>ttSubCategoryIndex]').val();
					subcategoryOnChange(plid, JSONObject,setFromObject,json.entity);
					if (setFromObject){
						$('#dueDateLabel').text(searchDateFormat.format(new Date().addHours(JSONObject[subCategoryIndex].sla))+'');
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
	 	var url = Liferay.PortletURL.createActionURL();
	 	url.setWindowState('exclusive');
	 	url.setPlid(plid);
	 	url.setPortletId('troubleticket_WAR_troubleticket5231');
	 	url.setParameter("recId", troubleTicketIndex);
	 	url.setParameter("struts_action","/ase/troubleticket_action");
	 	url.setParameter("CMD","getTTCategoryList");
	 	url.setParameter("TTType",ttType);
	 	$.ajax({
			type: "POST",
			url: url,
			success: function(data)
			{
				var json = JSON.parse(data);
				$.each(json.additional.rowMap, function(key,value){
					if((value.ttApplicableFor).includes(tRaisedFor)){
						$('[name=<portlet:namespace/>ttCategoryIndex]').append('<option value="'+ value.TTCATEGORYINDEX +'">' + value.TTCATEGORYNAME + '</option>');
						JSONObject[key] = value;
	        }
				});
				if(ttCategoryIndex){
					$('[name=<portlet:namespace/>ttCategoryIndex]').val(ttCategoryIndex);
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
	 	var url = Liferay.PortletURL.createActionURL();
	 	url.setWindowState('exclusive');
	 	url.setPlid(plid);
	 	url.setPortletId('troubleticket_WAR_troubleticket5231');
	 	url.setParameter("recId", troubleTicketIndex);
	 	url.setParameter("struts_action","/ase/troubleticket_action");
	 	url.setParameter("CMD","getTTCategoryListForBothCustomerAndAffiliate");
	 	url.setParameter("TTType",ttType);
	 	$.ajax({
			type: "POST",
			url: url,
			success: function(data)
			{
				var json = JSON.parse(data);
				$.each(json.additional.rowMap, function(key,value){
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
	 	var url = Liferay.PortletURL.createActionURL();
	 	url.setWindowState('exclusive');
	 	url.setPlid(plid);
	 	url.setPortletId('troubleticket_WAR_troubleticket5231');
	 	url.setParameter("recId", troubleTicketIndex);
	 	url.setParameter("struts_action","/ase/troubleticket_action");
	 	url.setParameter("CMD","getSubcategory");
	 	url.setParameter("category",$('[name=<portlet:namespace/>ttCategoryIndex]').val());
	    $.ajax({
			type: "POST",
			url: url,
			success: function(data)
            {	
				var json = JSON.parse(data);
				if (json.statusCode == '0'){
					$.each(json.additional, function(key,value){
						//$('[name=<portlet:namespace/>ttSubCategoryIndex]').append('<option value="'+ key +'">' + value.name + '</option>');
						JSONObject[key] = value;
					});
				}
	            var subCategoryIndex = selectedSubCategoryValue;
                $('#dueDateLabel').text(searchDateFormat.format(new Date().addHours(JSONObject[subCategoryIndex].sla))+'');
				$('[name=<portlet:namespace/>ticketDueDate]').val($('#dueDateLabel').text()); 
				subcategoryOnChange(troubleTicketPlid,JSONObject);
	        }
	        });
	}
	function getUserList(lable,URL){
		var url = URL;
		var localizedLang = lable=='customer'?'<liferay-ui:message key="USER_INFORMATION" />':'<liferay-ui:message key="AFFILIATE_INFORMATION" />';
		modalPopup(localizedLang, url.toString());
	}
	function setUserDetails(plid)
	{
		var userIndex = $('[name=<portlet:namespace/>subscriberIndex]').val();
	 	var userDetailsURL = Liferay.PortletURL.createActionURL();
	 	userDetailsURL.setWindowState('exclusive');
	 	userDetailsURL.setPlid(plid);
	 	userDetailsURL.setPortletId('troubleticket_WAR_troubleticket5231');
	 	userDetailsURL.setParameter("struts_action","/ase/troubleticket_action");
	 	userDetailsURL.setParameter("CMD","getUserTemplate");
	 	if (userIndex != '0'){
	 		userDetailsURL.setParameter("userIndex",userIndex);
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
				var json = JSON.parse(data)
				if (json.statusCode == '0'){
					$.each(json.additional, function(key,value){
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
					if (json.additional && Object.keys(json.additional).length > 0){
						$("#usersInfo").show();
					}
				}
			}
		});
	}
	function viewNotes(plid , type){
		var troubleTicketIndex = $('[name=<portlet:namespace/>troubleTicketIndex]').val();
		var notesURL = Liferay.PortletURL.createRenderURL();
		notesURL.setWindowState('exclusive');
		notesURL.setPlid(plid);
		notesURL.setPortletId('troubleticket_WAR_troubleticket5231');
		notesURL.setParameter("CMD","notes");
		notesURL.setPortletMode("view");
		notesURL.setParameter("recId",troubleTicketIndex);
		notesURL.setParameter("noteType","internalComments");
		var localizedLang = '<liferay-ui:message key="INTERNAL_NOTES" />';
		if(type == 'EXTERNAL_NOTES'){
			localizedLang = '<liferay-ui:message key="EXTERNAL_NOTES" />';
			notesURL.setParameter("noteType","externalComments");
		}
		modalPopup(localizedLang, notesURL.toString());
	}
	function addAttachments(plid){
		var troubleTicketIndex = $('[name=<portlet:namespace/>troubleTicketIndex]').val();
		var url = Liferay.PortletURL.createRenderURL();
		url.setWindowState('exclusive');
		url.setPlid(plid);
		url.setPortletId('troubleticket_WAR_troubleticket5231');
		url.setParameter("CMD","attachment");
		url.setPortletMode("view");
		url.setParameter("recId",troubleTicketIndex);
		var localizedLang = '<liferay-ui:message key="UPLOAD_ATTACHMENT" />';
		modalPopup(localizedLang, url.toString());
	}
	function reload(plid,from360){
		var troubleTicketIndex = $('[name=<portlet:namespace/>troubleTicketIndex]').val();
		var url = Liferay.PortletURL.createRenderURL();
		url.setWindowState('exclusive');
		url.setPlid(plid);
		url.setPortletId('troubleticket_WAR_troubleticket5231');
		url.setParameter("CMD","edit");
		url.setPortletMode("view");
		url.setParameter("recId",troubleTicketIndex);
		url.setParameter("from360",from360); 
		displayPage(url.toString(),'troubleTicketDiv','extendSuccessAction');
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
				var json = JSON.parse(data)
				if (json.additional.statusCode == '101'){
					$("#warning").remove();
					$(".lockAlert").append('<span id="warning" class="response portlet-msg-alert" ></span>');
					$(".lockAlert").show('slow',function(){
						  $(".lockAlert").hide(25000);
						});
					$('#warning').text(json.additional.statusText);
					//$('.lockButton').attr('disabled','disabled');
				}else if(json.additional.statusCode == '100'){
					$('#alepo-troubleticket-fm').find('input, textarea, button, select').removeAttr('disabled');
					$('.attachments').find('input, textarea, button, select').removeAttr('disabled');
					$('.lockButton').css('visibility','hidden');
					//$('[name=<portlet:namespace/>userGroupIndex]').attr('disabled','disabled');
				}
			}
		});
	}
</script>