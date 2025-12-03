<%@ include file="../init.jsp"%>
<%
    actionURL.setParameter("generatePrimaryKey", "true");
    actionURL.setParameter("ENTITY", TTStandardReply.class.getName());
    actionURL.setParameter("subEntity", TTReplyDept.class.getName());
    actionURL.setParameter("CMD", "createReply");
    actionURL.setParameter("uniqueCheckColumns", "");
    actionURL.setParameter("primaryCheckColumns", "");
    
    com.liferay.portal.kernel.dao.orm.Order defaultOrder = OrderFactoryUtil.asc("userGroupId");
    DynamicQuery query = UserGroupLocalServiceUtil.dynamicQuery().addOrder(defaultOrder);
    List<Object> groupList = UserGroupLocalServiceUtil.dynamicQuery(query);
%>

<script type="text/javascript" >
	jQuery(document).ready(function() {
		makeAjaxSubmit('alepo-standardreply-fm', true, true);
		$("select[multiple]").multiSelect({ oneOrMoreSelected: '*',showTooltip:true });
	});
	
	function setDefaultValues()
	{
		document.getElementById('active').setAttribute('checked', 'checked');
		$("#status").val("1");
		$("input[name='forAffiliates']").val('false');
	}
	
	function checkActive()
	{
		$("#status").val("1");
	}
	
	function checkInActive()
	{
		$("#status").val("0");
	}
</script>

<div class="container-fluid">
   <form id="alepo-standardreply-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
      <input type="hidden" name="<portlet:namespace/>status" value="1" id="status"/>
      <input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="title" />
      <input type="hidden" id="replyListIndex" name="<portlet:namespace/>ttStandardReplyIndex" />
      <div class="row px-4">
         <div <%=getDisplay("title")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="TITLE"/><%=getRequiredFont("title")%></label>
            </div>
            <div class="row">
               <input type="text" name="<portlet:namespace/>title" size="30" maxchars="56" class="<%=getRequiredClass("title")%>">
            </div>
         </div>
         <div <%=getDisplay("status")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="STATUS"/></label>&nbsp;&nbsp;
               <liferay-ui:message key="ACTIVE"/>&nbsp;
			   <input type="radio" id="active" checked="checked" name="statusRadioButton" onClick="checkActive();"/>&nbsp;&nbsp;&nbsp;
			   <liferay-ui:message key="INACTIVE"/>&nbsp;
			   <input type="radio"  id="offline" name="statusRadioButton" onClick="checkInActive();"/>
            </div>
         </div>
         <div <%=getDisplay("visibility")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="VISIBILITY"/><%=getRequiredFont("visibility")%></label>
            </div>
            <div class="row">
               <select name="<portlet:namespace/>visibility" id="visibility">
			   		<option value="1"  ><liferay-ui:message key="INTERNAL_NOTES" /></option>
				    <option value="2" ><liferay-ui:message key="EXTERNAL_NOTES"/></option>
				    <option value="0" ><liferay-ui:message key="Both"/></option>
				</select>
            </div>
         </div>
         <div <%=getDisplay("userGroupIndex")%> class="col-md-6 pb-2" >
            <div class="row">
               <label><liferay-ui:message key="DEPARTMENT"/><%=getRequiredFont("userGroupIndex")%></label>
            </div>
            <div class="row">
               <select name="<portlet:namespace/>userGroupIndex" id="department" multiple="multiple" class="<%=getRequiredClass("userGroupIndex")%>" <%=getDisabled("userGroupIndex")%>>
				<% if(!groupList.isEmpty()){
					for(int i=0;i<groupList.size();i++){
						UserGroup group = (UserGroup)groupList.get(i);
				%>
					<option value="<%=group.getUserGroupId()%>" ><%=group.getName()%></option>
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
               <input type="checkbox" name="forAffiliates_checkBox" id="forAffiliates_checkBox" onchange="setHiddenFiledValue('forAffiliates')" class="<%=getRequiredClass("forAffiliates")%>" <%=getDisabled("forAffiliates")%>>
			   <input type="hidden" value="false" name="forAffiliates">
            </div>
         </div>
         <div <%=getDisplay("replyText")%> class="col-md-6 pb-2" >
            <div class="row">
            	<label><liferay-ui:message key="REPLY_TEXT"/><%=getRequiredFont("replyText")%></label>
            </div>
            <div class="row">
               	<textarea class="<%=getRequiredClass("replyText")%>" <%=getDisabled("replyText")%>  name="<portlet:namespace/>replyText" id="replyText" maxchars="6500"></textarea>
            </div>
         </div>
      </div>
      <div class="actions alepo-card-footer p-3 mx-2"> 
       <button class="save-button"  type="submit"><i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="SAVE" />
		 </button>
		 <button class="reset-button" type="reset" onClick="resetForm('alepo-standardreply-fm');setDefaultValues();"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key='RESET'/>
		 </button>
		 <button class="cancel-button" type="button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key='CANCEL'/>
		 </button>
      </div>
   </form>
</div>