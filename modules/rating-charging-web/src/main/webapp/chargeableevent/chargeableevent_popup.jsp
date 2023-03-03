<%@ include file="../init.jsp"%>

<%@page import="java.io.FileNotFoundException"%>
<%@page import="java.io.BufferedInputStream"%>
<%@page import="java.io.FileInputStream"%>
<%@page import="java.io.DataInputStream"%>
<%@page import="java.io.IOException"%>
<%@page import="java.io.File"%>

<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>

<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>

<%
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
        e.printStackTrace();
    }
    catch (IOException e)
    {
        e.printStackTrace();
    }
%>


<style type="text/css">
.fileName {
	
}
</style>
<pre style="width: 600px; height: 500px;">
<%=builder.toString()%>
</pre>
<br/>
<hr/>
<input id="cancel-button" type="button" value="Cancel" onclick="Liferay.Popup.close(this);">