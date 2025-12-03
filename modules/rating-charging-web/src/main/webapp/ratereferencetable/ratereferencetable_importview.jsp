<%@ include file="../init.jsp"%>
<alepo-core:div class="card">
    <alepo-core:div  id="alepo-liferay-tabs">
        <liferay-ui:tabs names="SEARCH,IMPORT" refresh="false" >
            <liferay-ui:section>
                <alepo-core:div class="card">
                    <alepo-core:div class="tab-body">
                            <jsp:include page="/ratereferencetable/ratereferencetable_importsearch.jsp"></jsp:include>
                    </alepo-core:div>
                </alepo-core:div>
            </liferay-ui:section>
            <liferay-ui:section>
                            <jsp:include page="/ratereferencetable/ratereferencetable_import.jsp"></jsp:include>
            </liferay-ui:section>
        </liferay-ui:tabs>
    </alepo-core:div>
</alepo-core:div>

	