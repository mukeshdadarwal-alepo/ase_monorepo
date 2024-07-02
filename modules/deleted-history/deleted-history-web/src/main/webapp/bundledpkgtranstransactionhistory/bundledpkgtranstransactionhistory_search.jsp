
<%@ include file="../init.jsp" %>



<script type="text/javascript" language="javascript" src="<%=ctxPath%>/js/advanced_search.js?t=16899"></script>
<div class="card">
    <form id="searchBundledPkgTransHistory">
        <div class="alepo-card-body">
            <div class="row px-4">
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <label><liferay-ui:message key="USER_ID" /></label><br/>
                        <select id="userIdCheck" >
                            <option value="eq">Is</option>
                            <option value="sw">StartsWith</option>
                            <option value="ew">EndsWith</option>
                            <option value="like">Contains</option>								
                        </select>
                        <input class="search" type="text" size="20" name="table.b.userid" searchCondition="userIdCheck">
                    </div>						
                </div>
                <div class="col-md-6 pb-2">
                    <div class="row">
                        <label><liferay-ui:message key="TRANSACTION_STATUS" /></label><br/>
                        <select id="typeCheck" style="display:none" >
                            <option value="like">Contains</option>
                        </select>
                        <select class="search"   name="table.a.provScriptResult" searchCondition="typeCheck">
                            <option value="">All</option>
                            <option value="0">Success</option>
                            <option value="1">Failed</option>															
                        </select>								
                    </div>
                    <div class="row">
                        <label><liferay-ui:message key="BUNDLE_PACKAGE_NAME" /></label><br/>
                        <select id="bundledName" >
                            <option value="eq">Is</option>
                            <option value="ne">Is Not</option>								
                        </select>
                        <select class="search" name="table.c.bundledName" searchCondition="bundledName">
                            <option value="">All</option>
                                <% int count = BundledPackagesLocalServiceUtil.getBundledPackagesesCount();
                                    List<BundledPackages> list= BundledPackagesLocalServiceUtil.getBundledPackageses(0,count);
                                    for(BundledPackages obj : list) {
                                    %>
                                <option value="<%=obj.getBundledName() %>"><%=obj.getBundledName() %></option>
                                    <%} %>
                        </select>						
                    </div>
                </div>
                <div class="col-md-6 pb-2">
                    <div class="row">
                            <label><liferay-ui:message key="FROM_DATE" /></label><br/>
                            <select id="fromDateCheck" style="display: none;">
                                <option value="ge" selected="selected">Greater Than Equals</option>
                            </select>
                            <input type="text" class="fromDate search sqlDate" readonly="readonly" name="table.a.purchaseDate" searchCondition="fromDateCheck" size="30">
                    </div>
                </div>
                <div class="col-md-6 pb-2">
                    <div class="row">
                            <label><liferay-ui:message key="TO_DATE" /></label><br/>
                            <select id="toDateCheck" style="display: none;">
                                <option value="le" selected="selected">Less Than Equals</option>									
                            </select>
                            <input type="text" class="toDate search sqlDate" readonly="readonly" name="table.a.purchaseDate" searchCondition="toDateCheck" size="30">
                    </div>
                </div>
            </div>
            <br/>
            <hr>
            <br/>
            <div class="actions alepo-card-footer p-3 mx-2">
                <button id="search-button" type="button" onclick="doSearch(oTableBundledPkgTransHistory, 'searchBundledPkgTransHistory');"><i class="fa-solid fa-magnifying-glass btn-icon"></i> <liferay-ui:message key="SEARCH"/>
                </button>
                <button id="reset-button" type="button" onclick="doReset(oTableBundledPkgTransHistory, 'searchBundledPkgTransHistory');"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i> <liferay-ui:message key="RESET"/>
                </button>
            </div>
        </div>
    </form>
</div>