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
			    var formattedUsersCount = formatNumberWithCommas(data.totalUsers);
				$('#totalUsers').html('<label class="font-size-label">' + 
										formattedUsersCount +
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
			    var formattedActiveUsersCount = formatNumberWithCommas(data.activeUsers);
				$('#activeUsers').html('<label class="font-size-label">' + 
										formattedActiveUsersCount +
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
			    var formattedSystemUsersOnlineCount = formatNumberWithCommas(data.systemUsersOnline);
				$('#systemUsersOnline').html('<label class="font-size-label">' + 
												formattedSystemUsersOnlineCount +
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
    			    var formattedTotalAffiliatesCount = formatNumberWithCommas(data.totalAffiliates);
    				$('#totalAffiliates').html('<label class="font-size-label">' +
    												formattedTotalAffiliatesCount +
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

    function formatNumberWithCommas(number) {
        if (isNaN(number) || number === undefined || number === null) {
            return ''; 
        }
        if (number === 0) {
            return '0'; 
        }
        return number.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ",");
    }
</script>

<%if(RoleBasedAccessUtility.getInstance().hasRole("POS Admin",user.getUserId())){%>
	<div class="container card p-4 mb-3">
	<div class="row">
		<alepo-core:div dependson="nasConfigured" class="col pr-1 pl-0">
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
<div class="container-fluid mb-2">
    <div class="row">

        <!-- Card for Customers Currently Active -->
        <alepo-core:div dependson="totalActiveUsers" class="col pr-1 pl-0">
            <div class="data-card row">
                <div class="col-auto pl-0 d-flex align-items-center">
                    <svg xmlns="http://www.w3.org/2000/svg" width="60" height="60" viewBox="0 0 60 60">
                      <g id="active_users_icon" transform="translate(-88 -237)">
                        <rect id="Rectangle_2494" data-name="Rectangle 2494" width="60" height="60" rx="30" transform="translate(88 237)" fill="#fff1f2"/>
                        <g id="Group_5100" data-name="Group 5100" transform="translate(104.706 250.998)">
                          <g id="Ellipse_545" data-name="Ellipse 545" transform="translate(3.917 0.002)" fill="none" stroke="#fda4af" stroke-linecap="round" stroke-width="2">
                            <circle cx="9.237" cy="9.237" r="9.237" stroke="none"/>
                            <circle cx="9.237" cy="9.237" r="8.237" fill="none"/>
                          </g>
                          <path id="Path_4386" data-name="Path 4386" d="M579.213-23737.24s1.286-12.322,12.794-12.051c12.049-.471,12.794,12.051,12.794,12.051" transform="translate(-579.213 23767.768)" fill="none" stroke="#fda4af" stroke-linecap="round" stroke-width="2"/>
                          <path id="Path_4387" data-name="Path 4387" d="M2950.873-23642.342l2.268,2.586,4.49-4.129" transform="translate(-2940.706 23651.387)" fill="none" stroke="#fda4af" stroke-linecap="round" stroke-width="2"/>
                        </g>
                      </g>
                    </svg>

                </div>
                <div class="col">
                    <div class="card-title"><liferay-ui:message key="TOTAL_ACTIVE_USERS" /></div>
                    <div class="card-info">
                        <div class="card-value" id="totalActiveUsers"><img src="/o/wintersky-theme/images/ajax/loading.gif"></div>
                    </div>
                </div>
                 <div class="col-2 px-0">
                    <div class="card-view row">
                        <div class="col-12">
                            <a href="javascript:;" class="refresh-link" onclick="getTotalActiveUsersCount();">
                                <span class="glyphicon glyphicon-repeat alepo-card-icon-color"></span>
                            </a>
                        </div>
                        <div class="col-12">
                            <a href="<%=subscriberDetailURL.toString()%>&userActive=1" class="view-link"><span class="fa-solid fa-chevron-right alepo-card-icon-color"></span></a>
                        </div>
                    </div>
                 </div>
            </div>
        </alepo-core:div>

        <!-- Card for Total Customers in Database -->
        <alepo-core:div dependson="totalUsers" class="col px-1">
            <div class="data-card row">
                <div class="col-auto pl-0 d-flex align-items-center">
                   <svg xmlns="http://www.w3.org/2000/svg" width="60" height="60" viewBox="0 0 60 60">
                     <g id="total_customers_icon" data-name="total customers icon" transform="translate(-836 -225)">
                       <rect id="Rectangle_2494" data-name="Rectangle 2494" width="60" height="60" rx="30" transform="translate(836 225)" fill="#fff1f2" opacity="0.2"/>
                       <g id="Group_5116" data-name="Group 5116" transform="translate(-6.877 -1.564)">
                         <circle id="Ellipse_554" data-name="Ellipse 554" cx="6.39" cy="6.39" r="6.39" transform="translate(860.848 246.95)" fill="none" stroke="#fda4af" stroke-linecap="round" stroke-width="2"/>
                         <path id="Path_4391" data-name="Path 4391" d="M11.384,24.111s1.057-10.14,10.532-9.915c9.916-.389,10.533,9.915,10.533,9.915" transform="translate(845.494 245.097)" fill="none" stroke="#fda4af" stroke-linecap="round" stroke-width="2"/>
                         <path id="Path_4392" data-name="Path 4392" d="M41.829,23.65s-.344-5.39-3.245-8.122-7.776-2.022-7.776-2.022" transform="translate(847.445 244.002)" fill="none" stroke="#fda4af" stroke-linecap="round" stroke-width="2"/>
                         <path id="Path_4393" data-name="Path 4393" d="M27.588,1.752s7-2.626,9.1,4.46c1.137,8.046-5.588,8.911-5.588,8.911" transform="translate(846.991 242.287)" fill="none" stroke="#fda4af" stroke-linecap="round" stroke-width="2"/>
                       </g>
                     </g>
                   </svg>
                </div>
                <div class="col">
                    <div class="card-title"><liferay-ui:message key="USERS_IN_DATABASE" /></div>
                    <div class="card-info">
                        <div class="card-value" id="totalUsers"><img src="/o/wintersky-theme/images/ajax/loading.gif"></div>
                    </div>
                </div>
                <div class="col-2 px-0">
                    <div class="card-view row">
                        <div class="col-12">
                            <a href="javascript:;" class="refresh-link" onclick="getUsersCount();" >
                                <span class="glyphicon glyphicon-repeat alepo-card-icon-color"></span>
                            </a>
                        </div>
                        <div class="col-12">
                            <a href="<%=subscriberDetailURL.toString()%>" class="view-link"><span class="fa-solid fa-chevron-right alepo-card-icon-color"></span></a>
                        </div>
                    </div>
                 </div>
            </div>
        </alepo-core:div>

        <!-- Card for Number of Affiliates -->
        <alepo-core:div dependson="totalAffiliates" class="col pr-0 pl-1">
            <div class="data-card row">
                <div class="col-auto pl-0 d-flex align-items-center">
                    <svg xmlns="http://www.w3.org/2000/svg" width="60" height="60" viewBox="0 0 60 60">
                      <g id="total_affiliates_icon" transform="translate(-88 -237)">
                        <rect id="Rectangle_2494" data-name="Rectangle 2494" width="60" height="60" rx="30" transform="translate(88 237)" fill="#fff1f2"/>
                        <g id="Group_5100" data-name="Group 5100" transform="translate(110 258)">
                          <g id="Ellipse_545" data-name="Ellipse 545" transform="translate(2.461)" fill="none" stroke="#fda4af" stroke-linecap="round" stroke-width="2">
                            <circle cx="5.803" cy="5.803" r="5.803" stroke="none"/>
                            <circle cx="5.803" cy="5.803" r="4.803" fill="none"/>
                          </g>
                          <path id="Path_4386" data-name="Path 4386" d="M579.213-23741.725s.808-7.742,8.038-7.572c7.57-.295,8.038,7.572,8.038,7.572" transform="translate(-579.213 23760.904)" fill="none" stroke="#fda4af" stroke-linecap="round" stroke-width="2"/>
                        </g>
                        <g id="Ellipse_548" data-name="Ellipse 548" transform="translate(99 248)" fill="none" stroke="#fda4af" stroke-width="2">
                          <circle cx="19.5" cy="19.5" r="19.5" stroke="none"/>
                          <circle cx="19.5" cy="19.5" r="18.5" fill="none"/>
                        </g>
                        <g id="Ellipse_549" data-name="Ellipse 549" transform="translate(115 246)" fill="#fff1f2" stroke="#fda4af" stroke-width="2">
                          <circle cx="3.5" cy="3.5" r="3.5" stroke="none"/>
                          <circle cx="3.5" cy="3.5" r="2.5" fill="none"/>
                        </g>
                        <g id="Ellipse_550" data-name="Ellipse 550" transform="translate(115 282)" fill="#fff1f2" stroke="#fda4af" stroke-width="2">
                          <circle cx="3.5" cy="3.5" r="3.5" stroke="none"/>
                          <circle cx="3.5" cy="3.5" r="2.5" fill="none"/>
                        </g>
                        <g id="Ellipse_551" data-name="Ellipse 551" transform="translate(134 264)" fill="#fff1f2" stroke="#fda4af" stroke-width="2">
                          <circle cx="3.5" cy="3.5" r="3.5" stroke="none"/>
                          <circle cx="3.5" cy="3.5" r="2.5" fill="none"/>
                        </g>
                        <g id="Ellipse_552" data-name="Ellipse 552" transform="translate(96 264)" fill="#fff1f2" stroke="#fda4af" stroke-width="2">
                          <circle cx="3.5" cy="3.5" r="3.5" stroke="none"/>
                          <circle cx="3.5" cy="3.5" r="2.5" fill="none"/>
                        </g>
                      </g>
                    </svg>

                </div>
                <div class="col">
                    <div class="card-title"><liferay-ui:message key="TOTAL_AFFILIATES" /></div>
                    <div class="card-info">
                        <div class="card-value" id="totalAffiliates"><img src="/o/wintersky-theme/images/ajax/loading.gif"></div>
                    </div>
                </div>
                <div class="col-auto">
                    <div class="card-view d-flex flex-row-reverse">
                       <a href="javascript:;" class="refresh-link" onclick="getAffiliatesCount();">
                           <span class="glyphicon glyphicon-repeat alepo-card-icon-color"></span>
                       </a>
                    </div>
                </div>
            </div>
        </alepo-core:div>

    </div>
</div>

<%}%>

