<%@page import="com.alepo.se.administrator.model.OperationsEvent"%>
<%@page import="com.alepo.se.administrator.service.OperationsEventLocalServiceUtil"%>
<%@ page language="java" contentType="text/html; charset=US-ASCII"
    pageEncoding="US-ASCII" import="java.util.*"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "https://www.w3.org/TR/html4/loose.dtd">
<jsp:directive.include file="../init.jsp" />
<jsp:directive.page isELIgnored="false"/>
<%
	actionURL.setParameter("ENTITY", PortletFieldsPermission.class.getName());
	List<OperationsEvent> operationsEventList=OperationsEventLocalServiceUtil.getOperationsEvents(0, OperationsEventLocalServiceUtil.getOperationsEventsCount());
	request.setAttribute("operationsEventList",operationsEventList);
	
	PortletURL renderURL1 = renderResponse.createRenderURL();
	renderURL1.setWindowState(LiferayWindowState.POP_UP);
	renderURL1.setParameter("mvcPath", "/managerba/view.jsp");
	
%>
<div id="managepermission">		
	<form id="managepermission-fm" name="fm" action="${actionURL}" method="POST">
		<fieldset>
			<legend><alepo-core:message key="managepermission"/></legend>
			<table class="taglib-search-iterator">
				<alepo-core:tr>
					<alepo-core:td valign="top" style="width: 25%;">
						<label><alepo-core:message key="operation"/></label>
					</alepo-core:td>
					<alepo-core:td valign="top" style="width: 25%;">
						<alepo-core:select name="operationName"  >
							<option value="">--None--</option>
							<c:forEach items="${operationsEventList}" var="operationEvent">
								<c:choose>
									<c:when test="${operationEvent.fieldPermissionKey==''}">
										<option value="${operationEvent.commandName}">${operationEvent.displayEventName}</option>
									</c:when>    
									<c:otherwise>
										<option value="${operationEvent.fieldPermissionKey}">${operationEvent.displayEventName}</option>
									</c:otherwise>
								</c:choose>
							</c:forEach>
						</alepo-core:select>
					</alepo-core:td>
					<alepo-core:td colspan="2" style="width: 50%;">&nbsp;</alepo-core:td>
				</alepo-core:tr>
				<alepo-core:tr>
					<alepo-core:td colspan="4">
						<div class="managePermission container-fluid-max-xl"></div>
					</alepo-core:td>
				</alepo-core:tr>
			</table>
		</fieldset>
	</form>
</div>

<script type="text/javascript">
	jQuery(document).ready(function() {
		console.log('Document Ready');
		$('#operationName').change(function(){
			console.log('Selected value',$(this).val());
			loadPermissionJsp($(this).val(),$('.managePermission'));
		});
	});
	function loadPermissionJsp(portletName,ele){
		var downlading;
		
		if(portletName){
			console.log('portletName:_'+portletName+'_');
			$.ajax({
				type: "POST",
				url: '<%=renderURL1.toString()%>',
			//	async:   false,
				dataType: 'html',
				data: {'portletResource':"_"+portletName+"_", "sourcePage":"op-permission" , "renderType": "ajax","returnURL":"<%=renderURL%>"},
				beforeSend: function(){
					downloading = $(ele).html();
					$(ele).html('<span class="processing"><i class="fa fa-spinner fa-spin"></i></span>');
				},
				success: function(data)
				{
					$(".managePermission").html(data);
				},
				error: function(data)
				{
					$(ele).html(downloading);
				}
			});	
		}else{
			$(".managePermission").html('');
		}
	}
	
</script>
