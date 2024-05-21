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
		 getAffiliatesCount();
		 //getNewCustomersCount();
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

	function getNewCustomersCount(){
    		$('#totalNewCustomers').html('<img src="/o/wintersky-theme/images/ajax/loader-small.gif">');
    		$.ajax({
    			url:  '<%=ctxPath%>/systeminformation/details.jsp',
    			type: 'POST',
    			data: {'type':'newCustomers'},
    			dataType: 'json',
    			beforeSend: function(){
    				return true;
    			},
    			success: function(data) {
    				$('#totalNewCustomers').html('<label class="font-size-label">' +
    										data.newCustomers +
    										'</label>');
    			},
    			error: function(error, data){
    			}
    		});
    		return false;
    	}


	function getAffiliatesCount(){
    		$('#totalAffiliates').html('<img src="/o/wintersky-theme/images/ajax/loader-small.gif">');

    		$.ajax({
    			url:  '<%=ctxPath%>/systeminformation/details.jsp',
    			type: 'POST',
    			dataType: 'json',
    			data: {'type':'totalAffiliates'},
    			beforeSend: function(){
    				return true;
    			},
    			success: function(data) {
    				$('#totalAffiliates').html('<label class="font-size-label">' +
    												data.totalAffiliates +
    												'</label>');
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
		<alepo-core:div dependson="nasConfigured" class="col px-1">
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
<div class="container-fluid mb-3">
    <div class="row">
        <!-- Card for Online System Users -->
        <alepo-core:div dependson="systemUsersOnline" class="col px-1">
            <div class="data-card">
                <div class="card-title"><liferay-ui:message key="SYSTEM_USERS_ONLINE" /></div>
                <div class="card-info">
                    <div class="card-value" id="systemUsersOnline"><img src="/o/wintersky-theme/images/ajax/loading.gif"></div>
                </div>
                <div class="card-view d-flex flex-row-reverse">
                    <a href="javascript:;" class="refresh-link" onclick="getActiveUsersCount();">
                       <span class="glyphicon glyphicon-repeat alepo-card-icon-color"></span>
                   </a>
                </div>
            </div>
        </alepo-core:div>

        <!-- Card for Customers Currently Active -->
        <alepo-core:div dependson="totalActiveUsers" class="col px-1">
            <div class="data-card">
                <div class="card-title"><liferay-ui:message key="TOTAL_ACTIVE_USERS" /></div>
                <div class="card-info">
                    <div class="card-value" id="totalActiveUsers"><img src="/o/wintersky-theme/images/ajax/loading.gif"></div>
                </div>
                <div class="card-view d-flex flex-row-reverse">
                    <a href="<%=subscriberDetailURL.toString()%>&userActive=1" class="view-link"><span class="fa-solid fa-arrow-up-right-from-square alepo-card-icon-color"></span></a>
                    <a href="javascript:;" class="refresh-link" onclick="getTotalActiveUsersCount();">
                        <span class="glyphicon glyphicon-repeat alepo-card-icon-color"></span>
                    </a>
                </div>
            </div>
        </alepo-core:div>

        <!-- Card for Total Customers in Database -->
        <alepo-core:div dependson="totalUsers" class="col px-1">
            <div class="data-card">
                <div class="card-title"><liferay-ui:message key="USERS_IN_DATABASE" /></div>
                <div class="card-info">
                    <div class="card-value" id="totalUsers"><img src="/o/wintersky-theme/images/ajax/loading.gif"></div>
                </div>
                <div class="card-view d-flex flex-row-reverse">
                    <a href="<%=subscriberDetailURL.toString()%>" class="view-link"><span class="fa-solid fa-arrow-up-right-from-square alepo-card-icon-color"></span></a>
                    <a href="javascript:;" class="refresh-link" onclick="getUsersCount();" >
                        <span class="glyphicon glyphicon-repeat alepo-card-icon-color"></span>
                    </a>
                </div>
            </div>
        </alepo-core:div>

        <!-- Card for Number of Affiliates -->
        <alepo-core:div dependson="totalAffiliates" class="col px-1">
            <div class="data-card">
                <div class="card-title"><liferay-ui:message key="TOTAL_AFFILIATES" /></div>
                <div class="card-info">
                    <div class="card-value" id="totalAffiliates"><img src="/o/wintersky-theme/images/ajax/loading.gif"></div>
                </div>
                <div class="card-view d-flex flex-row-reverse">
                   <a href="javascript:;" class="refresh-link" onclick="getAffiliatesCount();">
                       <span class="glyphicon glyphicon-repeat alepo-card-icon-color"></span>
                   </a>
                </div>
            </div>
        </alepo-core:div>

        <!-- <alepo-core:div dependson="totalNewCustomers" class="col px-1">
            <div class="data-card">
                <div class="card-title"><liferay-ui:message key="NEW_CUSTOMERS" /></div>
                <div class="card-info">
                    <div class="card-value" id="totalNewCustomers"><img src="/o/wintersky-theme/images/ajax/loading.gif"></div>
                </div>
                <div class="card-view d-flex flex-row-reverse">
                    <a href="javascript:;" class="refresh-link" onclick="getNewCustomersCount();">
                       <span class="glyphicon glyphicon-repeat alepo-card-icon-color"></span>
                   </a>
                </div>
            </div>
        </alepo-core:div> -->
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
    font-size: 3.2vw !important;
    font-weight: 500 !important;
    color: var(--alepo-color900);
}
.view-show-text{
	position: absolute;
    right: 15pt;
    top: -15pt;
}
</style>
