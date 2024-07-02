<%@ include file="../init.jsp" %>
<%@ include file="../js/portlet_js.jsp" %>
<%
	actionURL.setParameter("CMD", "bulkModifyTickets");
    actionURL.setParameter("ENTITY", TroubleTickets.class.getName());
	
	String mbrTickets = ParamUtil.getString(request, "mbrTickets", StringPool.BLANK);
	String updateChild = ParamUtil.getString(request, "updateChild", StringPool.BLANK);
%>

<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('confirm-fm', false, true);
	});
	
	function callUpdate() {
		var check = $("#updatechilds").is(":checked");
		parent.$('<%=updateChild%>').val(check);
	}
	
	function callCancel() {
		parent.$('<%=updateChild%>').val("0");
	}
</script>

<div class="container-fluid">
   	<form id="confirm-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
      <div class="row px-4">
      	<div class="col-md-6 pb-2" >
            <div class="row">
               <br>
               <b>Master Ticket <%=mbrTickets%> has child tickets under it. Do you want to change the status of child tickets as well?</b>
            </div>
         </div>
         <div class="col-md-6 pb-2" >
            <div class="row">
               <input id="updatechilds" name="updatechilds" type="checkbox">
               <label>Change child ticket status</label>
            </div>
         </div>
      </div>
      <div class="actions alepo-card-footer p-3 mx-2"> 
      <button class="save-button"  type="submit"onclick="callUpdate();Liferay.Popup.close(this);"><i class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="UPDATE" />
      </button>
      <button class="cancel-button" type="button" onclick="callCancel();Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key='CANCEL'/>
      </button>
      </div>
   </form>
</div>