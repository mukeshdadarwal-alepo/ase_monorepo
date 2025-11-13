<jsp:directive.include file="../init.jsp"/>

<%@ page import="com.alepo.se.crm.pc.model.BusinessRule" %>
<%@ page import="com.alepo.se.crm.pc.service.BusinessRuleLocalServiceUtil" %>
<%@ page import="java.util.List" %>

<%
    long companyId = themeDisplay.getCompanyId();
    List<BusinessRule> businessRules = BusinessRuleLocalServiceUtil.getAllBusinessRules(companyId);

    PortletURL createRuleURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
        themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    createRuleURL.setParameter("mvcPath", "/businessrules/business_rule_form.jsp");
    createRuleURL.setParameter("CMD", "form");
%>

<div class="container-fluid">
    <h2>Business Rules Management</h2>

    <div class="row mb-3">
        <div class="col-md-12">
            <button type="button" class="btn btn-primary" onclick="location.href='<%= createRuleURL.toString() %>'">
                Create New Rule
            </button>
        </div>
    </div>

    <div class="row">
        <div class="col-md-12">
            <table class="table table-bordered table-striped">
                <thead>
                    <tr>
                        <th>Rule ID</th>
                        <th>Rule Name</th>
                        <th>Category</th>
                        <th>Condition</th>
                        <th>Status</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                    if (businessRules != null && !businessRules.isEmpty()) {
                        for (BusinessRule rule : businessRules) {
                            PortletURL editURL = PortletURLFactoryUtil.create(request,
                                themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(),
                                PortletRequest.RENDER_PHASE);
                            editURL.setParameter("mvcPath", "/businessrules/business_rule_form.jsp");
                            editURL.setParameter("CMD", "edit");
                            editURL.setParameter("businessRuleIndex", String.valueOf(rule.getBusinessRuleIndex()));
                    %>
                    <tr>
                        <td><%= rule.getRuleId() %></td>
                        <td><%= rule.getRuleName() %></td>
                        <td><%= rule.getRuleCategory() %></td>
                        <td>
                            <%= rule.getAttributeName() %>
                            <%= rule.getOperator() %>
                            <%= rule.getValue() %>
                        </td>
                        <td>
                            <span class="badge <%= "ACTIVE".equals(rule.getRuleStatus()) ? "badge-success" : "badge-secondary" %>">
                                <%= rule.getRuleStatus() %>
                            </span>
                        </td>
                        <td>
                            <a href="<%= editURL.toString() %>" class="btn btn-sm btn-info">Edit</a>
                        </td>
                    </tr>
                    <%
                        }
                    } else {
                    %>
                    <tr>
                        <td colspan="6" class="text-center">No business rules found. Create your first rule!</td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>
</div>
