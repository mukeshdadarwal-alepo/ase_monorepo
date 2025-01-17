<%@ include file="../init.jsp" %>

<%

	String pNameUser360 = "customerview_WAR_subscribermanagement"; 
	long plidValUser360 = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pNameUser360);
	PortletURL users360URL = PortletURLFactoryUtil.create(request, pNameUser360, plidValUser360, PortletRequest.RENDER_PHASE);
	users360URL.setWindowState(WindowState.NORMAL);
	users360URL.setParameter("mvcPath", "/360customerview/customer_view.jsp");
	users360URL.setParameter("CMD", "view");
	users360URL.setParameter("refreshTime", String.valueOf(System.currentTimeMillis()));
	
	long plidValADD = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"addcustomerwizard_WAR_subscribermanagement");
	String pNameADD = "addcustomerwizard_WAR_subscribermanagement";
	PortletURL addURLwizard = PortletURLFactoryUtil.create(request, pNameADD, plidValADD, PortletRequest.RENDER_PHASE);
	addURLwizard.setWindowState(WindowState.NORMAL);
	
	String pNameUserList = "subscriberdetails_WAR_subscribermanagement"; 
	long plidValUserList = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, pNameUserList);
	PortletURL usersListURL = PortletURLFactoryUtil.create(request, pNameUserList, plidValUserList, PortletRequest.RENDER_PHASE);
	usersListURL.setWindowState(WindowState.NORMAL);
	usersListURL.setParameter("mvcPath", "/subscriberdetails/view.jsp");
	usersListURL.setParameter("CMD", "view");
	
	String currentTime = String.valueOf(System.currentTimeMillis());
%>
<script>
function createUserSearchURL(formId) {
    var directURL = '<%=users360URL%>';
    var newFormId = '#' + formId;
    var form_url = $(newFormId).attr('action');
    var filterCriteria = '';
    if ($(newFormId).valid()) {
        $('.search', newFormId).each(function() {
            if ($.trim($(this).val()).length > 0) {
                form_url = form_url + '&' + $(this).attr('searchCondition') + '=' + $(this).val();
                if ($(this).attr('name') == 'userId') {
                    filterCriteria = ' AND ' + $(this).attr('searchCondition') + ' like \'' + $(this).val() + '%\'';
                } else {
                    filterCriteria = ' AND ' + $(this).attr('searchCondition') + ' = \'' + $(this).val() + '\'';
                }
            }
        });

        var search = getSearchCriteria(formId);
        var contextPath = "<%=request.getContextPath()%>";
        $.ajax({
            url: contextPath + '/customersearch/checkUsers.jsp',
            type: 'GET',
            data: {
                'filter-clause': filterCriteria
            },
            dataType: 'json',
            async: false,
            success: function(data) {
                if (data.directRedirect == true) {
                	var encodedUserIndex = base64EncodeUTF8(data.userIndex);
                    directURL = directURL + '&_customerview_WAR_subscribermanagement_recId=' + encodedUserIndex;
                    form_url = directURL;
                }
            },
            error: function(error, data) {
            	console.error('Error while searching : ', error);
            }
        });
        $(newFormId).attr('action', form_url);
        return true;
    }
    return false;
}
</script>

<div class="card">
    <form id="alepo-searchUserAccounts-fm" name="<portlet:namespace/>fm" action="<%=usersListURL%>" method="POST">
      	<div class="alepo-list-header card-header list-header-padding border-bottom card-border-color">
	    	<div class="row">
	                  <div class="col-4 generic-text-color list-header-align">
	                        <liferay-ui:message key="SEARCH_CUSTOMER" />
	                  </div>
	                  <div class="col actions list-button-padding">
	                        	<div class="btn-group float-right">
	                           		<div class="btn-group-item">
	                        			<button type="button" id="add-button" class="add-button oTableBillingPolicy-list_addbutton btn btn-primary" onclick="location.href='<%=addURLwizard.toString()%>'"><i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key="Add"/></button>
	                        		</div>
	                        	</div>
	                  </div>
	        </div>
		</div>
        <div class="card-body">
            <div class="row px-4">
                <div class="col-md-6 pb-2" >
                    <div class="row">
                        <label><liferay-ui:message key="USER_ID" /></label>
                    </div>
                    <div class="row pr-4">
                        <input class="search" type="text" size="16" name="userId" searchCondition="userId">
                    </div>
                </div>
                <div class="col-md-6 pb-2" >
                    <div class="row">
                        <label><liferay-ui:message key="MOBILE" /></label>
                    </div>
                    <div class="row">
                        <input class="search" type="text" size="16" name="mobile" searchCondition="mobile">
                    </div>
                </div>
                <div class="col-md-6 pb-2" >
                    <div class="row">
                        <label><liferay-ui:message key="FIRST_NAME" /></label>
                    </div>
                    <div class="row pr-4">
                        <input class="search" type="text" size="16" name="firstName" searchCondition="firstName">
                    </div>
                </div>
                <div class="col-md-6 pb-2" >
                    <div class="row">
                        <label><liferay-ui:message key="LAST_NAME" /></label>
                    </div>
                    <div class="row">
                        <input class="search" type="text" size="16" name="lastName" searchCondition="lastName">
                    </div>
                </div>
            </div>
        </div>
        <div class="actions alepo-card-footer mx-2">
            <button type="submit" id="search-button" class="search-button" onclick="createUserSearchURL('alepo-searchUserAccounts-fm');"><i class="fa-solid fa-magnifying-glass btn-icon"></i> <liferay-ui:message key="SEARCH_BUTTON"/></button>
			<button type="button" class="reset-button btn btn-outline-secondary" onclick="resetForm('alepo-searchUserAccounts-fm');"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET"/></button>
        </div>
    </form>
</div>