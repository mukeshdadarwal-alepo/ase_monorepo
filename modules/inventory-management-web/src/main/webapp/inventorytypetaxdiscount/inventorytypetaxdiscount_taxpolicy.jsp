<%@ include file="../init.jsp"%>

<div class="container">
    <div class="row">
        <alepo-core:tr>
            <alepo-core:td class="col-md-6" style="background:#EFEFEF; padding: 10px;">
                <fieldset class="ui-accordion-header" style="padding-bottom: 5px">
                    <div class="container-fluid">
                        <div class="row">
                            <alepo-core:td class="col-md-12">
                                <table class="table">
                                    <thead>
                                        <tr>
                                            <th style="width: 200px;">
                                                <liferay-ui:message key="LOCATION"/>
                                            </th>
                                            <th style="width: 200px;">
                                                <liferay-ui:message key="TAX_POLICY"/>
                                            </th>
                                            <th style="width: 100px;">
                                                <liferay-ui:message key="TAX1"/>
                                            </th>
                                            <th style="width: 100px;">
                                                <liferay-ui:message key="TAX2"/>
                                            </th>
                                            <th style="width: 100px;">
                                                <liferay-ui:message key="TAX3"/>
                                            </th>
                                            <th style="width: 25px">&nbsp;</th>
                                            <th style="width: 25px">&nbsp;</th>
                                        </tr>
                                    </thead>
                                </table>
                            </alepo-core:td>
                        </div>
                        <div class="row">
                            <alepo-core:td class="col-md-12">
                                <table class="table">
                                    <tbody id="taxPolicyConfiguration">
                                    </tbody>
                                </table>
                            </alepo-core:td>
                        </div>
                    </div>
                    <br/>
                </fieldset>
            </alepo-core:td>
        </alepo-core:tr>
    </div>
</div>
