<%@ include file="../init.jsp"%>
<%! 
	String strutsActionPath = "/ase/troubleticketsubcategory_action";
%>

<%
	actionURL.setParameter("ENTITY", TroubleTicketSubcategory.class.getName());	
	actionURL.setParameter("generatePrimaryKey", "true");
	actionURL.setParameter("CMD", "createSubcategory");
PortletURL getAffiliateList = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    Map<Integer,String> applicableForRoleMap = new HashMap<Integer,String>();
    Set<String> userRoleSet = new HashSet<String>();
    List<String> allowedRoles = Arrays.asList(SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "misc", "TroubleTicketCategoryApplicableFor").split(","));
    for(int i =0;i<allowedRoles.size();i++){
    	applicableForRoleMap.put(i,allowedRoles.get(i));
     userRoleSet.add(allowedRoles.get(i));
    }
	List<TroubleTicketCategory> queryCategoryList= TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategories(0,TroubleTicketCategoryLocalServiceUtil.getTroubleTicketCategoriesCount());
	com.liferay.portal.kernel.dao.orm.Order defaultOrder = OrderFactoryUtil.asc("userGroupId");
	DynamicQuery query = UserGroupLocalServiceUtil.dynamicQuery().addOrder(defaultOrder);
	List<Object> groupList = UserGroupLocalServiceUtil.dynamicQuery(query);
%>
<script type="text/javascript">
	jQuery(document).ready(function() {
	   makeAjaxSubmit('alepo-troubletickettype-fm', true, true);
	   $.validator.messages.noRepeatValue="<br />Label has to be unique";			
	   $('#ttUserGroupIndex').multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	   $('#availableFor').multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
       fetchApplicableFor(document.getElementById("categoryName").value);
		$('#ttApplicableFor1').multiSelect({ oneOrMoreSelected: '*',showTooltip:true });	  
	});
       function showContent() {
     		var additionalDetailTable = document.getElementById('additionalDetails');  
     		var rCount = additionalDetailTable.rows.length;
           var additionalDetails = [] 
	       for(var i=1;i<rCount;i++){
                var jsonObj = {};
                var label = additionalDetailTable.rows[i].cells[0].getElementsByTagName('input')[0].value
                if(label && label!=''){
                	jsonObj.label= label.trim();
                	jsonObj.type= additionalDetailTable.rows[i].cells[1].getElementsByTagName('select')[0].value;
                	jsonObj.isMandatory= additionalDetailTable.rows[i].cells[2].getElementsByTagName('input')[0].checked;
	            	additionalDetails.push(jsonObj);
	            }
              }
              if(additionalDetails.length>0){  
            	$('[name="<portlet:namespace/>additionalDetails"]').val(JSON.stringify(additionalDetails));
              }
      }
       function deleteRow(row) {
  	 	var i = row.parentNode.parentNode.rowIndex;
  	 	document.getElementById('additionalDetails').deleteRow(i);
      }
	function insRow() {
  	 var tables = document.getElementById('additionalDetails');
  	 var new_row = tables.rows[1].cloneNode(true);
  	 var len = tables.rows.length;
  	 len=len-1;
     var inp1 = new_row.cells[0].getElementsByTagName('input')[0];
  	 inp1.id += len;
  	 inp1.value = '';
  	 var inp2 = new_row.cells[1].getElementsByTagName('select')[0];
  	 inp2.id += len;
  	 inp2.value = 'text';
     var inp3 = new_row.cells[2].getElementsByTagName('input')[0];
  	 inp3.id += len;
  	 inp3.checked =false;  
  	 tables.appendChild(new_row);
	}
			function fetchApplicableFor(categoryIndex){
        var url = window.location.href;
        url = url.split('/')[0] + "//" + url.split('/')[1] + url.split('/')[2] +"/rest-services/generic/getApplicableForInTicketCategory";
				$.ajax({
				type: "POST",
				url: url,
				dataType: 'json',
				data: {'CATEGORYINDEX':categoryIndex},
				beforeSend: function (xhr) {
				xhr.setRequestHeader ("Authorization", "Basic " + btoa("external:password"));
				},
				success: function(data)
				{
			var value = data.response[0].APPLICABLEFOR;
			console.log("value:",value.toLowerCase());
				if(value.toLowerCase() == 'affiliate,customer' || value.toLowerCase() == 'customer,affiliate' ){
          $('#ttApplicableFor').show();
          $(".ApplicableForClass").attr('required',true);
				}else if(value.toLowerCase() == 'affiliate' || value.toLowerCase() == 'customer'){
         console.log(value);
         $('#ttApplicableFor').hide();
         $(".ApplicableForClass").val(value);
				}
				},
				error: function(data)
				{
					console.log('error:',data);
				}
			});	
		}
</script>
<fieldset>
	<div class="card">
    <form id="alepo-troubletickettype-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
        <input type="hidden" id="ttSubcategoryIndex" name="<portlet:namespace/>ttSubcategoryIndex"/>
        <div class="alepo-card-body">
            <div class="row px-4">
                <div class="col-md-6 pb-2" <%=getDisplay("ttSubcategoryName")%>>
                    <div class="row"><span class="title"><label><liferay-ui:message key="TROUBLETICKETSUBCATEGORY_NAME"/><%=getRequiredFont("ttSubcategoryName")%></label></span></div>
                    <div class="row"><input type="text" name="<portlet:namespace/>ttSubcategoryName" size="30" maxchars="56" class="<%=getRequiredClass("ttSubcategoryName")%>"></div>
                </div>
                <div class="col-md-6 pb-2" <%=getDisplay("ttSubcategoryDescription")%>>
                    <div class="row"><span class="title"><label><liferay-ui:message key="TROUBLETICKETSUBCATEGORY_DESCRIPTION"/><%=getRequiredFont("ttSubcategoryDescription")%></label></span></div>
                    <div class="row"><textarea name="<portlet:namespace/>ttSubcategoryDescription" maxchars="256" class="<%=getRequiredClass("ttSubcategoryDescription")%>" style="height:30px"></textarea></div>
                </div>
                <div class="col-md-6 pb-2" <%=getDisplay("ttCategoryIndex")%>>
                    <div class="row"><span class="title"><label><liferay-ui:message key="CATEGORY"/><%=getRequiredFont("ttCategoryIndex")%></label></span></div>
                    <div class="row">
                        <select id="categoryName" name="<portlet:namespace/>ttCategoryIndex" class="<%=getRequiredClass("ttCategoryIndex")%>" onchange="fetchApplicableFor(this.value)">
                            <% for(TroubleTicketCategory queryCategory : queryCategoryList){ %>
                            <option value="<%=queryCategory.getTtCategoryIndex()%>"><%=queryCategory.getTtCategoryName() %></option>
                            <% } %>
                        </select>
                    </div>
                </div>
                <div class="col-md-6 pb-2" <%=getDisplay("ttSubcategoryPriority")%>>
                    <div class="row"><span class="title"><label><liferay-ui:message key="TROUBLETICKETSUBCATEGORY_PRIORITY"/><%=getRequiredFont("ttSubcategoryPriority")%></label></span></div>
                    <div class="row">
                        <select id="subcategoryPriority" name="<portlet:namespace/>ttSubcategoryPriority" class="<%=getRequiredClass("ttSubcategoryPriority")%>" <%=getDisabled("ttSubcategoryPriority")%>>
                            <% Map<String, String> priorityMap = ConfUtil.getInstance().getKeyValues("[TTpriority]", "Message.properties"); Set<Map.Entry<String, String>> priorityValues = priorityMap.entrySet(); Iterator<Map.Entry<String, String>> priorityIterator = priorityValues.iterator(); while (priorityIterator.hasNext()) { Map.Entry<String, String> priorityEntry = priorityIterator.next(); %>
                            <option value="<%=priorityEntry.getKey()%>"><%=priorityEntry.getValue()%></option>
                            <% } %>
                        </select>
                    </div>
                </div>
                <div class="col-md-6 pb-2" <%=getDisplay("ttSubcategorySeverity")%>>
                    <div class="row"><span class="title"><label><liferay-ui:message key="TROUBLETICKETSUBCATEGORY_SEVERITY"/><%=getRequiredFont("subcategorySeverity")%></label></span></div>
                    <div class="row">
                        <select id="ttSubcategorySeverity" name="<portlet:namespace/>ttSubcategorySeverity" class="<%=getRequiredClass("ttSubcategorySeverity")%>" <%=getDisabled("ttSubcategorySeverity")%>>
                            <% Map<String, String> severityMap = ConfUtil.getInstance().getKeyValues("[TTSeverity]", "Message.properties"); Set<Map.Entry<String, String>> severityValues = severityMap.entrySet(); Iterator<Map.Entry<String, String>> severityIterator = severityValues.iterator(); while (severityIterator.hasNext()) { Map.Entry<String, String> severityEntry = severityIterator.next(); %>
                            <option value="<%=severityEntry.getKey()%>"><%=severityEntry.getValue()%></option>
                            <% } %>
                        </select>
                    </div>
                </div>
                <div class="col-md-6 pb-2" <%=getDisplay("ttUserGroupIndex")%>>
                    <div class="row"><span class="ttUserGroupIndex"><label><liferay-ui:message key="DEPARTMENT"/><%=getRequiredFont("ttUserGroupIndex")%></label></span></div>
                    <div class="row">
                        <select name="<portlet:namespace/>ttUserGroupIndex" id="ttUserGroupIndex" multiple="multiple" size="5" class="<%=getRequiredClass("ttUserGroupIndex")%>" <%=getDisabled("ttUserGroupIndex")%> style="text-align: left;">
                            <% if(!groupList.isEmpty()) { String selectedValue = ""; for(int i = 0; i < groupList.size(); i++) { UserGroup group = (UserGroup)groupList.get(i); %>
                            <option style="text-align: left;" value="<%=group.getUserGroupId()%>"><%=group.getName()%></option>
                            <% } } %>
                        </select>
                    </div>
                </div>
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <span class="title"></span>
                    </div>
                    <div class="row">
                        <input type="checkbox" name="<portlet:namespace/>assignToAffiliate">
                        <span style="vertical-align: top;">&nbsp;<liferay-ui:message key="ASSIGN_TO_AFFILIATE"/></span>
                    </div>
                </div>
                <div class="col-md-6 pb-2" <%=getDisplay("ttApplicableFor")%>>
                    <div class="row"><label><liferay-ui:message key="ApplicableFor"/><%=getRequiredFont("TTAPPLICABLEFOR")%><font color="red">*</font></label></div>
                    <div class="row">
                        <select name="<portlet:namespace/>ttApplicableFor" id="ttApplicableFor1" multiple="multiple" class="ApplicableForClass">
                            <% for(Integer role : applicableForRoleMap.keySet()){ String selected = ""; %>
                            <option style="text-align: left;" value="<%=applicableForRoleMap.get(role)%>" <%=selected %>><%=applicableForRoleMap.get(role)%></option>
                            <% } %>
                        </select>
                    </div>
                </div>
                <div class="col-md-6 pb-2" <%=getDisplay("estimatedHoursToClose")%>>
                    <div class="row">
                        <span class="title">
                            <label><liferay-ui:message key="ESTIMATE_HOURS_TOCLOSE"/><%=getRequiredFont("estimatedHoursToClose")%>&nbsp;(Hours)</label>
                        </span>
                    </div>
                    <div class="row">
                        <input type="text" name="<portlet:namespace/>estimatedHoursToClose" size="20" maxchars="6" class="<%=getRequiredClass("estimatedHoursToClose")%> digits">
                    </div>
                </div>
                <div class="col-md-6 pb-2" <%=getDisplay("availableFor")%> style="display:none">
                    <div class="row"><span class="availableFor"><label><liferay-ui:message key="AVAILABLE_FOR"/><font color="red">*</font></label></span></div>
                    <div class="row">
                        <select name="<portlet:namespace/>availableFor" id="availableFor" size="5" multiple="multiple" class="requried" <%=getDisabled("availableFor")%> style="text-align: left;">
                            <% Map<String, String> availableForMap = ConfUtil.getInstance().getKeyValues("[TTCategoryAvailableFor]", "Message.properties"); Set<Map.Entry<String, String>> availableForValues = availableForMap.entrySet(); Iterator<Map.Entry<String, String>> availableForIterator = availableForValues.iterator(); while (availableForIterator.hasNext()) { Map.Entry<String, String> availableForEntry = availableForIterator.next(); %>
                            <option value="<%=availableForEntry.getKey()%>" selected='selected'><%=availableForEntry.getValue()%></option>
                            <% } %>
                        </select>
                    </div>
                </div>
            </div>
            <span class="additionalDetails"><label style="text-align: inherit !important;"><liferay-ui:message key="ADDITIONAL_DETAILS"/><%=getRequiredFont("additionalDetails")%></label></span></td>
            <input type="hidden" name="<portlet:namespace/>additionalDetails">
            <hr>
            <div class="row px-4" id="additionalDetails">
                <div class="col-md-6 pb-2">
                    <div class="row"><liferay-ui:message key="Label"/></div>
                    <div class="row"><liferay-ui:message key="Type"/></div>
                    <div class="row"><liferay-ui:message key="Is Mandatory"/></div>
                    <div class="row"></div>
                    <div class="row"></div>
                </div>
                <div class="col-md-6 pb-2">
                    <div class="row"><input type="text" id="label" name="label" class="noRepeatValue" value=""></div>
                    <div class="row"><select id="Type" name="type"><option value="text">Text</option><option value="number">Numeric</option></select></div>
                    <div class="row"><input type="checkbox" name="isMandaory" id="isMandaory" /></div>
                    <div class="row"><img src="/wintersky-theme/images/ase/plus.png" id="addmorePOIbutton" onclick="insRow()" style="cursor: pointer;"></div>
                    <div class="row"><img src="/wintersky-theme/images/ase/minus.png" id="delPOIbutton" name="removeFeesOptionRow" onclick="deleteRow(this)" style="cursor: pointer;"></div>
                </div>
            </div>
            <br>
            <hr>
            <br>
            <br>
            <div class="actions alepo-card-footer p-3 mx-2">
                <input class="save-button" id="submitButton" onclick="showContent()" type="submit" value="<liferay-ui:message key='SAVE'/>"/>
                <input class="reset-button" type="reset" value="<liferay-ui:message key='RESET'/>">
                <input class="cancel-button" type="button" value="<liferay-ui:message key='CANCEL'/>" onclick="Liferay.Popup.close(this);">
            </div>
        </div>
    </form>
</div>
</fieldset>