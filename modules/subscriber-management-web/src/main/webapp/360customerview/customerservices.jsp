<%@ include file="../init.jsp"%>
<%@page import="java.util.Map.Entry"%>
<% long timeStamp=new Date().getTime();%>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/360customerview/js/jquery.treeview.js?<%=timeStamp %>"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/360customerview/js/jquery.cookie.js?<%=timeStamp %>"></script>
<script type="text/javascript" language="javascript" src="<%=ctxPath%>/360customerview/js/tree_custom.js?<%=timeStamp %>"></script>
<style type="text/css">
@import "<%=ctxPath%>/360customerview/css/jquery.treeview.css?<%=timeStamp %>";
@import "<%=ctxPath%>/css/css_wizard/togglebutton.css?<%=timeStamp%>";
</style>
<%
	Log logger=LogFactoryUtil.getLog("customerservices.jsp");
	long subscriberIndex = ParamUtil.getLong(request, "recId", 0);

	logger.info("subscriberIndex"+ subscriberIndex);
	String subscriberId="";
	Subscriber subscriber = null;
	if(subscriberIndex>0)
	{
	    	subscriber =SubscriberLocalServiceUtil.getSubscriber(new Long(subscriberIndex));
	    	subscriberId = subscriber.getSubscriberId();
			logger.info("subscriberId : "+ subscriberId);
			session.setAttribute("subscriberIndex", subscriberIndex);
	}

	String strutsPath = "/ase/managedaddonservices_action";
	PortletURL treepaneURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	treepaneURL.setWindowState(LiferayWindowState.POP_UP);
	treepaneURL.setParameter("mvcPath", "/managedaddonservices/subscriptiontreepane.jsp");
	treepaneURL.setParameter("subscriberIndex",String.valueOf(subscriberIndex));
	treepaneURL.setParameter("CMD", "subscriptiontreepane");

	PortletURL serviceListURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	serviceListURL.setWindowState(LiferayWindowState.POP_UP);
	serviceListURL.setParameter("mvcPath", "/managedaddonservices/managedaddonservices_list.jsp");
	serviceListURL.setParameter("subscriberIndex",String.valueOf(subscriberIndex));
	serviceListURL.setParameter("CMD", "list");

	PortletURL allowanceURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	allowanceURL.setWindowState(LiferayWindowState.POP_UP);
	allowanceURL.setParameter("mvcPath", "/360customerview/subscriptions/subscriberallowances.jsp");
	allowanceURL.setParameter("subscriberIndex",String.valueOf(subscriberIndex));
	allowanceURL.setParameter("subscriberId",subscriberId);
	allowanceURL.setParameter("CMD", "subscriberallowances");

	PortletURL allowanceChartURL=PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	allowanceChartURL.setWindowState(LiferayWindowState.POP_UP);
	allowanceChartURL.setParameter("mvcPath", "/360customerview/subscriptions/subscriberallowanceschart.jsp");
	allowanceChartURL.setParameter("subscriberIndex",String.valueOf(subscriberIndex));
	allowanceChartURL.setParameter("subscriberId",subscriberId);
	allowanceChartURL.setParameter("CMD", "subscriberallowanceschart");

	Map<String, List<SubscriptionIdentifier>> identifierMap = SubscriptionIdentifierLocalServiceUtil.getOrderedSubscriptionTypeIdentifierMap(subscriberIndex);
    String IsServiceOrderShowableworkflow = SystemConfigurationsLocalServiceUtil.getSystemConfigurationValue("admin", "ExternalSystems","IsServiceOrderShowable");
    Boolean IsServiceOrderShowable = GetterUtil.getBoolean(IsServiceOrderShowableworkflow, true);
%>
<div class="container-fluid">
	<div id="customerservices" class="row px-0">
		<%if(identifierMap.size()>0){ %>
		<div class="col-md-2 px-0">
			<div id="scroll-pane">
			<div id="sidetreecontrol"></div>
				<ul class="filetree" id="tree">
					<li><span class="fa-solid fa-house white-icon"></span><a href="javascript:;;" class="px-1" onclick="return loadAllServices();return loadLeftTreePane();">Subscriptions</a>
					<ul>
					<%
						for(Entry<String, List<SubscriptionIdentifier>> entry:identifierMap.entrySet()){%>
				               <li>
				               <%if(StringUtils.isNotEmpty(entry.getKey())){ %>
				               	<span class="fa-solid fa-sitemap white-icon"></span><a href="javascript:;;" onclick="return loadContentsBySubscriptionType('<%=entry.getKey()%>')"><%=entry.getKey() %></a>
				               	<%}%>
				               	<ul>
				               		<%
				              			List<SubscriptionIdentifier> subscriptionList =(List<SubscriptionIdentifier>)entry.getValue();
				              			for(SubscriptionIdentifier subscriptionIdentifier:subscriptionList){
				              			if(StringUtils.isNotEmpty(subscriptionIdentifier.getIdentifierValue())){
					              			%>
					               			<li><span class="fa-solid fa-computer white-icon"></span><a href="javascript:;;" class="px-1" onclick="return loadContentsByIndex('<%=subscriptionIdentifier.getSubscriptionIdentifierIndex() %>','<%=entry.getKey() %>')"><%=subscriptionIdentifier.getIdentifierKey()+"-"+subscriptionIdentifier.getIdentifierValue() %></a>
					               			<%}
				              			}
				               		%>
				               	</ul>
				               </li>
				          	<%}
				          %>
						</ul>
					</li>
				</ul>
				</div>
		</div>
		<%} %>
        <%if(identifierMap.size()>0){ %>
		<div class="col-md-10" >
		<%} else {%>
		<div class="col-md-12" >
		<%} %>
			<alepo-core:div class="container-fluid">
				<alepo-core:div class="accordion" id="alepo-users-accordion">
					<alepo-core:div id="collapseOne" class="collapse show" data-parent="#alepo-users-accordion">
							<alepo-core:div class="card-body">
								<alepo-core:div class="row">
									<alepo-core:div class="col-md-12 pb-2" id="subscriberdservice">
										<jsp:include page="/managedaddonservices/managedaddonservices_list.jsp"></jsp:include>
									</alepo-core:div>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
					<alepo-core:div class="card" >
						<alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseOne" aria-expanded="true" id="AVAILABLE_SERVICES">
								<a class="accordion-toggle generic-text-color" data-toggle="collapse" data-parent="#accordion" href="#collapseOne">
									<liferay-ui:message key="AVAILABLE_SERVICES"/>
								</a>
						</alepo-core:div>
						<alepo-core:div id="collapseOne" class="collapse show" data-parent="#alepo-users-accordion">
							<alepo-core:div class="card-body">
								<alepo-core:div class="row">
									<alepo-core:div class="col-md-12 pb-2" >
										<jsp:include page="/addonservices/addonservices_list.jsp"></jsp:include>
									</alepo-core:div>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
                    <%if(IsServiceOrderShowable){%>
					<alepo-core:div class="card" >
                        <alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseTwo" aria-expanded="true" id="SERVICE_ORDER">
                                <a class="accordion-toggle collapsed generic-text-color" data-toggle="collapse" data-parent="#accordion" href="#collapseTwo">
                                    <liferay-ui:message key="SERVICE_ORDER"/>
                                </a>
                        </alepo-core:div>
                        <alepo-core:div id="collapseTwo" class="collapse" data-parent="#alepo-users-accordion">
                            <alepo-core:div class="card-body">
                                <alepo-core:div class="row">
                                    <alepo-core:div class="col-md-12 pb-2" >
                                        <jsp:include page="/360customerview/serviceorders.jsp"></jsp:include>
                                    </alepo-core:div>
                                </alepo-core:div>
                            </alepo-core:div>
                        </alepo-core:div>
                    </alepo-core:div>
                      <%}%>
					<alepo-core:div class="card" >
						<alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseThree" aria-expanded="true" id="EXPIRED_SERVICES">
								<a class="accordion-toggle collapsed generic-text-color" data-toggle="collapse" data-parent="#accordion" href="#collapseThree">
									<liferay-ui:message key="EXPIRED_SERVICES"/>
								</a>
						</alepo-core:div>
						<alepo-core:div id="collapseThree" class="collapse" data-parent="#alepo-users-accordion">
							<alepo-core:div class="card-body">
								<alepo-core:div class="row">
									<alepo-core:div class="col-md-12 pb-2">
										<jsp:include page="/360customerview/accountsummary/accountsummary_includes/expiredServicesList.jsp"></jsp:include>
									</alepo-core:div>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
					<alepo-core:div class="card" >
						<alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseFour" aria-expanded="true" id="SUBSCRIBER_CANCELED_SERVICES">
								<a class="accordion-toggle  collapsed generic-text-color" data-toggle="collapse" data-parent="#accordion" href="#collapseFour">
									<liferay-ui:message key="SUBSCRIBER_CANCELED_SERVICES" />
								</a>
						</alepo-core:div>
						<alepo-core:div id="collapseFour" class="collapse" data-parent="#alepo-users-accordion">
							<alepo-core:div class="card-body">
								<alepo-core:div class="row">
									<alepo-core:div class="col-md-12 pb-2">
										<jsp:include page="/360customerview/accountsummary/accountsummary_includes/cancelServiceListPopup.jsp"></jsp:include>
									</alepo-core:div>
								</alepo-core:div>
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
                    <alepo-core:div class="px-2 mx-1">
					<alepo-core:div class="card" >
                        <alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseFive" aria-expanded="true" id="EOP_CANCELLED_SERVICES">
                                <a class="accordion-toggle collapsed generic-text-color" data-toggle="collapse" data-parent="#accordion" href="#collapseFive">
                                    <liferay-ui:message key="EOP_CANCELLED_SERVICES"/>
                                </a>
                        </alepo-core:div>
                        <alepo-core:div id="collapseFive" class="collapse" data-parent="#alepo-users-accordion">
                            <alepo-core:div class="card-body">
                                <alepo-core:div class="row">
                                    <alepo-core:div class="col-md-12 pb-2" >
                                        <jsp:include page="/360customerview/accountsummary/accountsummary_includes/EOPcancelServiceListPopup.jsp"></jsp:include>
                                    </alepo-core:div>
                                </alepo-core:div>
                            </alepo-core:div>
                        </alepo-core:div>
                    </alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
			</alepo-core:div>
		</div>
	</div>
</div>
<div style="display:none" id="loadingDiv">
	<div style="padding-top:150px;text-align:center;color:#666"><img src="<%=ctxPath %>/images/loading.gif" /> <br /><br /><br />Loading Contents, Please Wait....</div>
</div>
<script type="text/javascript">
	function loadContentsBySubscriptionType(subscriptionType){
		$('.response').remove();
		jQuery("#subscriberdservice").html(jQuery("#loadingDiv").html());
		$.ajax({
		   url: '<%=serviceListURL%>&subscriptionType='+encodeURIComponent(subscriptionType),
		   success: function(data){
			   $('#subscriberdservice').html(data);
		   },
		   error: function(data){
			   $('#subscriberdservice').html('<span class="response portlet-msg-error"> Something went wrong please contact Administrator ! </span>');
		   },
		   timeout: 3000
		});
		return false;
	}

	function loadContentsByIndex(identifierIndex,subscriptionType){
		$('.response').remove();
		jQuery("#subscriberdservice").html(jQuery("#loadingDiv").html());
		$.ajax({
		   url: '<%=serviceListURL%>&identifierIndex='+encodeURIComponent(identifierIndex)+'&subscriptionType='+encodeURIComponent(subscriptionType),
		   success: function(data){
			   $('#subscriberdservice').html(data);
		   },
		   error: function(data){
			   $('#subscriberdservice').html('<span class="response portlet-msg-error"> Something went wrong please contact Administrator ! </span>');
		   },
		   timeout: 3000
		});
		return false;
	}

	function loadLeftTreePane(){
		//$('.response').remove();
		jQuery("#scroll-pane").html(jQuery("#loadingDiv").html());
		$.ajax({
			   url: '<%=treepaneURL%>',
			   success: function(data){
				   $('#scroll-pane').html(data);
			   },
			   error: function(data){
				   $('#scroll-pane').html('<span class="response portlet-msg-error"> Something went wrong please contact Administrator ! </span>');
			   },
			   timeout: 3000
			});
		return false;
	}

	function renderAllowances(){
		var allowanceURL='';
		if ($('.cb-value').is(':checked')){
			console.log('showing table');
			allowanceURL='<%=allowanceURL%>';
		}else{
			console.log('showing chart');
			allowanceURL='<%=allowanceChartURL%>'
		}
		console.log('Loading charts :',allowanceURL)
		//
		$('.response').remove();
		jQuery("#subscriberallowances").html(jQuery("#loadingDiv").html());
		$.ajax({
			   url: allowanceURL,
			   success: function(data){
				   $('#subscriberallowances').html(data);
			   },
			   error: function(data){
				   $('#subscriberallowances').html('<span class="response portlet-msg-error"> Something went wrong please contact Administrator ! </span>');
			   },
			   timeout: 3000
			});
		return false;
	}

	$(function() {

		$("#tree").treeview({
			animated: "fast",
			control:"#sidetreecontrol",
			prerendered: true,
			collapsed: false,
			//unique: true,
			persist: "cookie"
		});
		jQuery("#tree a").click(function(){
			jQuery("#tree a").removeClass("treeselected");
			jQuery(this).addClass("treeselected");
		});

		renderAllowances();

		$('.cb-value').click(function() {
			if ($('.cb-value').is(':checked')) {
				$('.toggle-btn').addClass('active');
				$('.toggle-text').html('Show Chart View');
				renderAllowances();
			} else {
				$('.toggle-btn').removeClass('active');
				$('.toggle-text').html('Show Tabular View');
				renderAllowances();
			}
		});
		$('.toggle-text').html('Show Tabular View');
	});

	jQuery(document).ready(function() {
		jQuery("#accordion").accordion( {
		header : 'h5',
		autoHeight : false
		});
		$(".selector").accordion( {
		icons : {
			'header' : 'ui-icon-plus',
			'headerSelected' : 'ui-icon-minus'
		}
		});
		$('.portlet-msg-accordian .head').click(function() {
		$(this).next().toggle('slow');
		return false;
		}).next().hide();
		$('.cancel-button').hide();
        $('#alepo-users-accordion').on('show.bs.collapse', function(e) {
           var $target = $(e.target);
           var targetId = $target.attr('id');
           if (targetId === 'collapseOne' || targetId === 'collapseTwo' || targetId === 'collapseThree')
           {

              $('#collapseFour, #collapseFive').collapse('hide');
              $('#SUBSCRIBER_CANCELED_SERVICES, #EOP_CANCELLED_SERVICES').removeClass('active').attr('aria-expanded', 'false');
           }

           if (targetId === 'collapseFour')
           {
              $('#collapseOne, #collapseTwo, #collapseThree, #collapseFive').collapse('hide');
              $('#AVAILABLE_SERVICES, #SERVICE_ORDER, #EXPIRED_SERVICES, #EOP_CANCELLED_SERVICES').removeClass('active').attr('aria-expanded', 'false');

           }
           if (targetId === 'collapseFive')
           {
              $('#collapseOne, #collapseTwo, #collapseThree, #collapseFour').collapse('hide');
              $('#AVAILABLE_SERVICES, #SERVICE_ORDER, #EXPIRED_SERVICES, #SUBSCRIBER_CANCELED_SERVICES').removeClass('active').attr('aria-expanded', 'false');
           }
           $target.prev('.alepo-accordion-header').addClass('active').attr('aria-expanded', 'true');
            });
            $('.alepo-accordion-header').click(function() {

                $('.alepo-accordion-header').removeClass('active');
                $(this).addClass('active');
                var targetId = $(this).attr('data-target').replace('#', '');
                if (targetId === 'collapseFour') {
                    $('#collapseFive').collapse('hide');
                    $('#EOP_CANCELLED_SERVICES').removeClass('active');
                } else if (targetId === 'collapseFive') {
                    $('#collapseFour').collapse('hide');
                    $('#SUBSCRIBER_CANCELED_SERVICES').removeClass('active');
                }
            });
        });
</script>
<style>
    .alepo-accordion-header.active {
        background-color: #f8f9fa;
    }
    .alepo-accordion-header {
        cursor: pointer;
        transition: background-color 0.3s ease;
    }
    .collapse {
        transition: all 0.3s ease-out;
    }
    div#SUBSCRIBER_CANCELED_SERVICES {
        border-radius: 15px 15px 15px 15px !important;
    }
    div#EOP_CANCELLED_SERVICES {
      border-radius: 15px 15px 15px 15px !important;
    }
</style>