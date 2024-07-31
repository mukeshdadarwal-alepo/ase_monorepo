<%@ include file="../init.jsp"%>
<%@page import="java.io.File"%>

<%
    Log logger = LogFactoryUtil.getLog("importtargetlist_form_jsp");
    String viewdbs = request.getParameter("fileName");
    String filepath = "";
    String ASE_HOME = System.getProperty("catalina.base");
    TreeMap<String, String> luaFileMap = (TreeMap<String, String>) ConfUtil.getConfiguration("admin", "", "PCRF");
    filepath = ASE_HOME + File.separator + luaFileMap.get("LUACONFIGS_FILE_PATH") + System.getProperty("file.separator") + luaFileMap.get("CHARGINGLUAFILENAME");
    File f = new File(filepath);
    FileInputStream fis = null;
    BufferedInputStream bis = null;
    DataInputStream dis = null;
    StringBuilder builder = new StringBuilder();
    try
    {
        fis = new FileInputStream(f);
        bis = new BufferedInputStream(fis);
        dis = new DataInputStream(bis);
        while (dis.available() != 0)
        {
            builder.append(dis.readLine());
            builder.append("\n");
        }
        fis.close();
        bis.close();
        dis.close();
    }
    catch (FileNotFoundException e)
    {
        logger.error("Error occurred: "+e.getMessage());
    }
    catch (IOException e)
    {
        logger.error("Error occurred: "+e.getMessage());
    }
%>

<style type="text/css">
.fileName {
	
}
</style>
<pre>
<%=builder.toString()%>
</pre>
<hr/>
<br/>
<button type="button" id="cancel-button" class="float-right" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key='CANCEL'/>
</button>