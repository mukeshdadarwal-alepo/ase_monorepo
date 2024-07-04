<%@ include file="../init.jsp"%>
<%! 
	Map<String,String> replyDeptMap = new HashMap<String,String>();
%> 

<%
	actionURL.setParameter("ENTITY", TTStandardReply.class.getName());	
	long recId = GetterUtil.getLong(request.getParameter("recId"));
	actionURL.setParameter("CMD", "updateReply");
	TTStandardReply replyObj = TTStandardReplyLocalServiceUtil.getTTStandardReply(recId);
	DynamicQuery updateDependent = TTReplyDeptLocalServiceUtil.dynamicQuery().add(
            PropertyFactoryUtil.forName("ttStandardReplyIndex").eq(replyObj.getTtStandardReplyIndex()));
    List<Object> ttReplyDeptList = TTReplyDeptLocalServiceUtil.dynamicQuery(updateDependent);
    replyDeptMap.clear();
    if (!ttReplyDeptList.isEmpty())
    {
        for (Object object : ttReplyDeptList)
        {
            TTReplyDept replyDeptObj = (TTReplyDept) object;
            replyDeptMap.put(GetterUtil.getString(replyDeptObj.getUserGroupIndex()+"",""),"selectedIndex");
        }
    }
	com.liferay.portal.kernel.dao.orm.Order defaultOrder = OrderFactoryUtil.asc("name");
	DynamicQuery query = UserGroupLocalServiceUtil.dynamicQuery().addOrder(defaultOrder);
	List<Object> groupList = UserGroupLocalServiceUtil.dynamicQuery(query);
%>
<script>
	jQuery(document).ready(function() 
{
	makeAjaxSubmit('alepo-troubleticketkb-fm', false, true);
	$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
});

function setResetValues()
{
    <%if(replyObj.getStatus()==1)
    {%>
        document.getElementById('active').setAttribute('checked', 'checked');
    <%}
    else
    {%>
        document.getElementById('offline').setAttribute('checked', 'checked');
    <%}
    if(replyObj.getForAffiliates())
    {%>
        document.getElementById('forAffiliates_checkBox').setAttribute('checked', 'checked');
    <%}%>
 
    $("input[name='forAffiliates']").val('<%=replyObj.getForAffiliates()%>');
     	     
    resetDepartmentData();	     
}
	
function resetDepartmentData()
{
   	const userIndexList = [];
   	<%for (Map.Entry<String, String> entry : replyDeptMap.entrySet()) 
   	{
   	    if (!"0".equals(entry.getKey()))
   	    {%>
   	    	userIndexList.push('<%=entry.getKey()%>');
   	    <%}
   	}%>
    
   	if(userIndexList.length>0)
   	{
		var portletNamespace = '<portlet:namespace/>';
		var userIndexes = '';
 		var departmentNames = '';
		var noOfDepartments = 0;
   
		let labelsCheckbox = document.getElementsByName(portletNamespace+'userGroupIndex_Check');
	
		for(var i=0; i<labelsCheckbox.length; i++)
		{
   			if(userIndexList.includes(labelsCheckbox[i].value))
			{
   				labelsCheckbox[i].setAttribute('checked', 'checked');
   				labelsCheckbox[i].parentElement.setAttribute('class', 'checked');
     				
   				userIndexes = userIndexes.concat(labelsCheckbox[i].value+",");
   				departmentNames = departmentNames.concat(labelsCheckbox[i].getAttribute("optionval")+", ");
     
   				noOfDepartments++;
			}              
		}
   
	   	document.getElementsByName(portletNamespace+'userGroupIndex')[0].setAttribute('value', userIndexes.slice(0,-1));
		document.getElementById(portletNamespace+'userGroupIndex').setAttribute('value', userIndexes.slice(0,-1));
   
		document.getElementById(portletNamespace+'userGroupIndex_display').setAttribute('value', departmentNames.slice(0,-2));
	} 
}
</script>

<div class="container-fluid">
   <form id="alepo-troubleticketkb-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST" onsuccess="onSuccessReplyList">
   	<input type="hidden" id="replyListIndex" name="<portlet:namespace/>ttStandardReplyIndex" value="<%=replyObj.getTtStandardReplyIndex() %>" />
      <div class="row px-4">
         <div <%=getDisplay("title")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="TITLE"/><%=getRequiredFont("title")%></label>
            </div>
            <div class="row">
               <input type="text"  id= "titleKey" name="<portlet:namespace/>title" size="30" maxchars="56" class="<%=getRequiredClass("title")%>"  value="<%=replyObj.getTitle()%>" >
            </div>
         </div>
         <div <%=getDisplay("status")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="STATUS"/></label>&nbsp;&nbsp;
               <liferay-ui:message key="ACTIVE"/>&nbsp;
			   <input type="radio" id="active" name="status" value="1" <%if(replyObj.getStatus()==1){%>checked="checked" <%} %>/>&nbsp;&nbsp;&nbsp;
			   <liferay-ui:message key="INACTIVE"/>&nbsp;
			   <input type="radio" id="offline" name="status" value="0" <%if(replyObj.getStatus()==0){%>checked="checked" <%} %>/>
            </div>
         </div>
         <div <%=getDisplay("visibility")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="VISIBILITY"/><%=getRequiredFont("visibility")%></label>
            </div>
            <div class="row">
               <select name="<portlet:namespace/>visibility" id="visibility">
			   		<option value="1"  <%if(replyObj.getVisibility()==1){%> selected="selected" <%} %>><liferay-ui:message key="INTERNAL_NOTES" /></option>
				    <option value="2" <%if(replyObj.getVisibility()==2){%> selected="selected" <%} %>><liferay-ui:message key="EXTERNAL_NOTES"/></option>
				    <option value="0" <%if(replyObj.getVisibility()==0){%> selected="selected" <%} %>><liferay-ui:message key="Both"/></option>
				</select>
            </div>
         </div>
         <div <%=getDisplay("userGroupIndex")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="DEPARTMENT"/><%=getRequiredFont("userGroupIndex")%></label>
            </div>
            <div class="row">
               <select name="<portlet:namespace/>userGroupIndex" id="department" class="<%=getRequiredClass("userGroupIndex")%>" <%=getDisabled("userGroupIndex")%> multiple="multiple">
				<% if(!groupList.isEmpty()){
					for(int i=0;i<groupList.size();i++){
						UserGroup group = (UserGroup)groupList.get(i);
					%>
						<option value="<%=group.getUserGroupId()%>" <%if(replyDeptMap.get(group.getUserGroupId()+"")!=null){%> selected="selected" <%} %> ><%=group.getName()%></option>
					<%
						}
					}
				%>
				</select>
            </div>
         </div>
         <div <%=getDisplay("forAffiliates")%> class="col-md-6 pb-2" >
            <div class="row">
               <label class="mr-2"><liferay-ui:message key="STANDARDREPLY_FORAFFILIATES"/><%=getRequiredFont("forAffiliates")%></label>
               <input type="checkbox" name="forAffiliates_checkBox" id="forAffiliates_checkBox" onchange="setHiddenFiledValue('forAffiliates')" class="<%=getRequiredClass("forAffiliates")%>" <%if(replyObj.getForAffiliates()){%>checked="checked" <%} %>>
      		   <input type="hidden" value="<%=replyObj.getForAffiliates()%>" name="forAffiliates">
            </div>
         </div>
         <div <%=getDisplay("replyText")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="REPLY_TEXT"/><%=getRequiredFont("replyText")%></label>
            </div>
            <div class="row">
               <textarea class="<%=getRequiredClass("replyText")%>" <%=getDisabled("replyText")%> name="<portlet:namespace/>replyText" maxchars="6500"><%=replyObj.getReplyText()%></textarea>
            </div>
         </div>
      </div>
      <div class="actions alepo-card-footer p-3 mx-2"> 
       <button class="save-button"  type="submit"><i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="UPDATE" />
		 </button>
		 <button class="reset-button" type="reset" onClick="resetForm('alepo-troubleticketkb-fm'); setResetValues();"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key='RESET'/>
		 </button>
		 <button class="cancel-button" type="button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key='CANCEL'/>
		 </button>
      </div>
   </form>
</div>