<%@ include file="../init.jsp"%>



<%
    actionURL.setParameter("mvcPath", "/ase/billtesttarget_view");
    actionURL.setParameter("CMD", "importUserList");
    actionURL.setParameter("input", request.getParameter("input"));
    boolean isNewList = request.getParameter("command").equals("add") ? true : false;
    request.setAttribute("isNewList", isNewList);
    actionURL.setParameter("isNewList", String.valueOf(isNewList));
%>