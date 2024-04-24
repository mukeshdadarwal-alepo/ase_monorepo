<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.model.Layout"%>
<%@page import="com.alepo.se.taglib.util.RoleBasedAccessUtility"%>
<%@page import="java.util.Date"%>
<%@page import="java.time.*"%>


<%@page import="org.apache.commons.lang.StringUtils"%>
<% 	
	Layout layout2=LayoutLocalServiceUtil.getFriendlyURLLayout(themeDisplay.getScopeGroupId(), true, "/add-end-customer" );
	PortletURL subscriberDetailURL = PortletURLFactoryUtil.create(request, "subscriberdetails_WAR_subscribermanagement", layout2.getPlid(), PortletRequest.RENDER_PHASE);
	subscriberDetailURL.setParameter("mvcPath","/subscriberdetails/view.jsp");
	subscriberDetailURL.setParameter("CMD","view");
%>


<%

	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"affiliates_WAR_ase");	

%>

<script type="text/javascript">
	 jQuery(document).ready(function() {
		 getUsersCount();
		 getOnlineSessionCount();
		 getTotalActiveUsersCount();
		 getActiveUsersCount();
		 getNasConfigured();
	});

	function getUsersCount(){
		$('#totalUsers').html('<img src="/o/wintersky-theme/images/ajax/loader-small.gif">');
		$('#totalUsers-show').css('visibility', 'hidden');
		$('#totalUsers-refresh').css('visibility', 'hidden');
		$.ajax({
			url:  '<%=ctxPath%>/systeminformation/details.jsp',
			type: 'POST', 
			data: {'type':'totalUsers'},
			dataType: 'json',
			beforeSend: function(){
				return true;
			}, 
			success: function(data) {
				$('#totalUsers').html('<label class="font-size-label">' + 
										data.totalUsers + 
										'</label>');
				$('#totalUsers-show').css('visibility', '');
				$('#totalUsers-refresh').css('visibility', '');
			},
			error: function(error, data){
			}
		});
		return false;
	}
	
	function isJSONEmpty(obj){
	 if(JSON.stringify(obj) === JSON.stringify({}) && Object.keys(obj).length > 0)
	  return true;
	 return false;
	}
	
	function getOnlineSessionCount(){
		$('#activeUsers').html('<img src="/o/wintersky-theme/images/ajax/loader-small.gif">');
		$('#activeUsers-show').css('visibility', 'hidden');
		$('#activeUsers-refresh').css('visibility', 'hidden');
		$.ajax({
			url:  '<%=ctxPath%>/systeminformation/details.jsp',
			type: 'POST', 
			dataType: 'json',
			data: {'type':'activeUsers'},
			beforeSend: function(){
				return true;
			}, 
			success: function(data) {
				$('#activeUsers').html('<label class="font-size-label">' + 
										data.activeUsers + 
										'</label>');
				$('#activeUsers-show').css('visibility', '');
				$('#activeUsers-refresh').css('visibility', '');
			},
			error: function(error, data){
			}
		});
		return false;
	}

	function getActiveUsersCount(){
		$('#systemUsersOnline').html('<img src="/o/wintersky-theme/images/ajax/loader-small.gif">');
		$('#systemUsersOnline-show').css('visibility', 'hidden');
		$('#systemUsersOnline-refresh').css('visibility', 'hidden');
		
		$.ajax({
			url:  '<%=ctxPath%>/systeminformation/details.jsp',
			type: 'POST', 
			dataType: 'json',
			data: {'type':'systemUsersOnline'},
			beforeSend: function(){
				return true;
			}, 
			success: function(data) {
				$('#systemUsersOnline').html('<label class="font-size-label">' + 
												data.systemUsersOnline + 
												'</label>');
				$('#systemUsersOnline-show').css('visibility', '');
				$('#systemUsersOnline-refresh').css('visibility', '');
			},
			error: function(error, data){
			}
		});
		return false;
	}

	function getNasConfigured(){
		return false;
		$('#nasConfigured').html('<img src="/o/wintersky-theme/images/ajax/loader-small.gif">');
		$('#nasConfigured-show').css('visibility', 'hidden');
		$('#nasConfigured-refresh').css('visibility', 'hidden');
		$.ajax({
			url:  '<%=ctxPath%>/systeminformation/details.jsp',
			type: 'POST', 
			dataType: 'json',
			data: {'type':'nasConfigured'},
			beforeSend: function(){
				return true;
			}, 
			success: function(data) {
				$('#nasConfigured').html('<label class="font-size-label">' +
										 data.nasConfigured + 
										  '</label>');
				$('#nasConfigured-show').css('visibility', '');
				$('#nasConfigured-refresh').css('visibility', '');
			},
			error: function(error, data){
			}
		});
		return false;
	}
	function getTotalActiveUsersCount(){		
		$('#totalActiveUsers').html('<img src="/o/wintersky-theme/images/ajax/loader-small.gif">');
		$('#totalActiveUsers-show').css('visibility', 'hidden');
		$('#totalActiveUsers-refresh').css('visibility', 'hidden');
		$.ajax({
			url:  '<%=ctxPath%>/systeminformation/details.jsp',
			type: 'POST', 
			data: {'type':'totalActiveUsers'},
			dataType: 'json',
			beforeSend: function(){
				return true;
			}, 
			success: function(data) {
				$('#totalActiveUsers').html('<label class="font-size-label">' + 
										data.totalActiveUsers + 
										'</label>');
				$('#totalActiveUsers-show').css('visibility', '');
				$('#totalActiveUsers-refresh').css('visibility', '');
			},
			error: function(error, data){
			}
		});
		return false;
	}
</script>

<%if(RoleBasedAccessUtility.getInstance().hasRole("POS Admin",user.getUserId())){%>
	<div class="container card p-4 mb-3">
	<div class="row">
		<alepo-core:div dependson="nasConfigured" class="col">
			<div class="row min-height-row">
				<div class="col-md-10 col-sm-12">
					<label class="text-font-a2a2a2"><liferay-ui:message key="Configured_Location"/></label>
				</div>
				<div class="col-md-2 col-sm-12" id="nasConfigured-refresh">
					<a href="javascript:;;" onclick="getNasConfigured();">
          				<span class="glyphicon glyphicon-repeat alepo-theme-color"></span>
        			</a>
				</div>
			</div>
			<div class="row">
				<div class="col-md-12 col-sm-12">
					<div class="row">
						<div class="col-md-12 col-sm-12">
							<div id="nasConfigured"><img src="/o/wintersky-theme/images/ajax/loading.gif"> </div>
						</div>
					</div>
					
					<div class="row">
						<div class="col-md-12 col-sm-12">
							<div id="nasConfigured-show" class="view-show-text" style="visibility: hidden"></div>
						</div>
					</div>
				</div>	
			</div>
		</alepo-core:div>
	</div>
</div>

<%}else{%>
<div class="container card p-4 mb-3">
	<div class="row">
		<alepo-core:div dependson="systemUsersOnline" class="col">
			<div class="vertical-row"></div>
			<div class="row min-height-row">
				<div class="col-md-10 col-sm-12">
					<label class="text-font-a2a2a2"><liferay-ui:message
							key="SYSTEM_USERS_ONLINE" /></label>
				</div>
				<div class="col-md-2 col-sm-12" id="systemUsersOnline-refresh">
					<a href="javascript:;;" onclick="getActiveUsersCount();"> <span
						class="glyphicon glyphicon-repeat alepo-theme-color"></span>
					</a>
				</div>
			</div>
			<div class="row">
				<div class="col-md-12 col-sm-12">
					<div class="row">
						<div class="col-md-12 col-sm-12">
							<div id="systemUsersOnline">
								<img src="/o/wintersky-theme/images/ajax/loading.gif">
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-md-12 col-sm-12">
							<div id="systemUsersOnline-show" class="view-show-text"
								style="visibility: hidden"></div>
						</div>
					</div>
				</div>
			</div>
		</alepo-core:div>

		<alepo-core:div dependson="totalActiveUsers" class="col">
			<div class="vertical-row"></div>
			<div class="row min-height-row">
				<div class="col-md-10 col-sm-12">
					<label class="text-font-a2a2a2"><liferay-ui:message
							key="TOTAL_ACTIVE_USERS" /></label>
				</div>
				<div class="col-md-2 col-sm-12" id="totalActiveUsers-refresh">
					<a href="javascript:;;" onclick="getTotalActiveUsersCount();">
						<span class="glyphicon glyphicon-repeat alepo-theme-color"></span>
					</a>
				</div>
			</div>
			<div class="row">
				<div class="col-md-12 col-sm-12">
					<div class="row">
						<div class="col-md-12 col-sm-12">
							<div id="totalActiveUsers">
								<img src="/o/wintersky-theme/images/ajax/loading.gif">
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-md-12 col-sm-12">
							<div id="totalActiveUsers-show" class="view-show-text"
								style="visibility: hidden">
								<a href="<%=subscriberDetailURL.toString()%>&userActive=1"
									class="alepo-theme-color url-font">View</a>
							</div>
						</div>
					</div>
				</div>
			</div>
		</alepo-core:div>
		<alepo-core:div dependson="totalUsers" class="col">
			<div class="row min-height-row">
				<div class="col-md-10 col-sm-12">
					<label class="text-font-a2a2a2"><liferay-ui:message
							key="USERS_IN_DATABASE" /></label>
				</div>
				<div class="col-md-2 col-sm-12" id="totalUsers-refresh">
					<a href="javascript:;;" onclick="getUsersCount();"> <span
						class="glyphicon glyphicon-repeat alepo-theme-color"></span>
					</a>
				</div>
			</div>
			<div class="row">
				<div class="col-md-12 col-sm-12">
					<div class="row">
						<div class="col-md-12 col-sm-12">
							<div id="totalUsers">
								<img src="/o/wintersky-theme/images/ajax/loading.gif">
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-md-12 col-sm-12">
							<div id="totalUsers-show" class="view-show-text"
								style="visibility: hidden">
								<a href="<%=subscriberDetailURL.toString()%>"
									class="alepo-theme-color url-font">View</a>
							</div>
						</div>
					</div>
				</div>
			</div>
		</alepo-core:div>
	</div>
</div>
<%}%>

<style>
#activeUsers,#nasConfigured,#systemUsersOnline,#totalActiveUsers,#totalUsers {
	display: inline-block;
	padding: 0.1vw 0.1vw;
}
.font-size-label {
	display: table;
	font-size: 3.2vw;
}
.view-show-text{
	position: absolute;
    right: 15pt;
    top: -15pt;
}
</style>
