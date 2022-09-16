/*
 * Alepo Copyright
 */
package com.alepo.se.utils.io;

import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.upload.UploadPortletRequest;
import com.liferay.portal.kernel.util.PortalUtil;
import com.liferay.portal.util.FileImpl;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.portlet.ActionRequest;


/**
 * The class FileUtils provides methods to perform general file manipulations.
 */
public final class FileUtils
{

    /** The logger. */
    private static Log logger = LogFactoryUtil.getLog(FileUtils.class);


    /**
     * Instantiates a new file utils.
     */
    private FileUtils()
    {
    }


    /**
     * Read contents and returns the contents of file.
     *
     * @param file the file
     * @return the list
     * @throws IOException Signals that an I/O exception has occurred.
     */
    public static List<String> readContents(File file) throws IOException
    {
        List<String> returnList = new ArrayList<String>();
        if (file.exists())
        {
            FileInputStream fileInputStream = new FileInputStream(file);
            DataInputStream dataInputStream = new DataInputStream(fileInputStream);
            returnList = FileImpl.getInstance().toList(new InputStreamReader(dataInputStream, Charset.defaultCharset()));
            logger.warn("File successfully read!!!");
        }
        return returnList;
    }


    /**
     * Writes the content in the file.
     *
     * @param file the file
     * @param writeContent the write content
     * @param append the append
     * @return true, if successful
     * @throws IOException Signals that an I/O exception has occurred.
     */
    public static boolean writeContents(File file, List<String> writeContent, boolean append) throws IOException
    {
        try
        {
            for (Iterator iterator = writeContent.iterator(); iterator.hasNext();)
            {
                String content = (String) iterator.next();
                FileImpl.getInstance().write(file, content, false, append);
            }
            logger.warn("File successfully written!!!");
        }
        catch (Exception e)
        {
            logger.debug(e);
            logger.error(e);
            logger.warn(e.getMessage());
            return false;
        }
        return true;
    }


    /**
     * Performs the remote file upload.
     *
     * @param req the req
     * @param destination the destination
     * @param fileControlName the file control name
     * @throws IOException
     */
    public static void remoteFileUpload(ActionRequest req, File destination, String fileControlName) throws IOException
    {
        UploadPortletRequest uploadRequest = PortalUtil.getUploadPortletRequest(req);
        File source = uploadRequest.getFile(fileControlName);
        if (FileImpl.getInstance().exists(destination))
        {
            FileImpl.getInstance().delete(destination);
        }
        FileImpl.getInstance().copyDirectory(source, destination);
    }
    /**
     * Returns the secure pdf writer.
     *
     * @param document the document
     * @param file the file
     * @param filePassword the file password
     * @return the secure pdf writer
     */
    // TODO:
    /*
     * public static PdfWriter getSecurePDFWriter(Document document, File file, String
     * filePassword) { User loggedUser = UserObjectThreadLocal.getObject().getUser();
     * PdfWriter writer = null; try { writer = PdfWriter.getInstance(document, new
     * FileOutputStream(file));
     * writer.setEncryption(filePassword.getBytes(Charset.defaultCharset()),
     * loggedUser.getScreenName().getBytes(Charset.defaultCharset()),
     * PdfWriter.AllowPrinting, PdfWriter.STRENGTH128BITS); } catch (FileNotFoundException
     * e) { logger.debug("Expoert file not found : " + e.getMessage());
     * logger.error(e.getMessage()); } catch (DocumentException e) {
     * logger.debug("Document object is null or not created : " + e.getMessage());
     * logger.error(e.getMessage()); } return writer; }
     */
    /**
     * Writes header into the pdf file.
     *
     * @param document the document
     * @param columnsNames the columns names
     * @return the document
     */
    // TODO: resolve compilation error
    /*
     * public static Document writeHeaderIntoPDFFile(Document document, String
     * columnsNames) { logger.debug("Column header : " + columnsNames); try {
     * document.open(); Paragraph headerParagraph = new Paragraph(columnsNames);
     * document.add(headerParagraph); } catch (DocumentException e) {
     * logger.debug("Error while writing header in Expoert file : " + e.getMessage());
     * logger.error(e.getMessage()); } return document; }
     */


    /**
     * Writes data into the pdf file.
     *
     * @param entityDataObject the entity data object
     * @param document the document
     * @param getterMethodsMap the getter methods map
     * @param columnsNames the columns names
     * @param newPage the new page
     */
    // TODO: resolve compilation error
    /*
     * public static void writeDataIntoPDFFile(Object entityDataObject, Document document,
     * Map<String, Method> getterMethodsMap, String columnsNames, boolean newPage) { try {
     * document.open(); StringBuilder preCrdData = new StringBuilder(); Method getMethod =
     * null; String[] columnsNamesArray = columnsNames.split(","); int columnCount =
     * columnsNamesArray.length; for (int index = 0; index < columnCount; index++) {
     * String colName = columnsNamesArray[index]; if
     * (getterMethodsMap.containsKey(colName)) { getMethod =
     * getterMethodsMap.get(colName); if (index == columnCount - 1) {
     * preCrdData.append(getMethod.invoke(entityDataObject)); } else {
     * preCrdData.append(getMethod.invoke(entityDataObject));
     * preCrdData.append(StringPool.COMMA); } } } logger.info(preCrdData.toString());
     * document.add(new Paragraph(preCrdData.toString())); if (newPage) {
     * document.newPage(); } } catch (DocumentException e) {
     * logger.error("Error while writing Expoert file: " + e.getMessage());
     * logger.error(e.getMessage()); } catch (Exception e) {
     * logger.error("Error when writing Expoert file: " + e.getMessage());
     * logger.error(e.getMessage()); } }
     */
    /**
     * Writes data into the pdf file.
     *
     * @param dataRow the data row
     * @param document the document
     * @param newPage the new page
     */
    // TODO: resolve compilation error
    /*
     * public static void writeDataIntoPDFFile(String dataRow, Document document, boolean
     * newPage) { try { document.open(); document.add(new Paragraph(dataRow)); if
     * (newPage) { document.newPage(); } } catch (DocumentException e) {
     * logger.error("Error while writing Expoert file: " + e.getMessage());
     * logger.error(e.getMessage()); } }
     */
    // save uploaded file to new location
    public static File writeToFile(InputStream uploadedInputStream, String uploadedFileLocation)
    {
        File file = null;
        try
        {
            file = new File(uploadedFileLocation);
            File directory = new File(file.getParent());
            if (!directory.exists())
            {
                directory.mkdirs();
            }
            OutputStream out = new FileOutputStream(file);
            int read = 0;
            byte[] bytes = new byte[1024];
            out = new FileOutputStream(new File(uploadedFileLocation));
            while ((read = uploadedInputStream.read(bytes)) != -1)
            {
                out.write(bytes, 0, read);
            }
            out.flush();
            out.close();
        }
        catch (IOException e)
        {
            logger.error("Error while writing Expoert file: " + e.getMessage());
            logger.error(e.getMessage());
        }
        return file;
    }


    // Deletes the given folder and its all files
    public static boolean deleteDirectory(File folder)
    {
        try
        {
            File[] allFiles = folder.listFiles();
            for (File f : allFiles)
            {
                f.delete();
            }
            return folder.delete();
        }
        catch (Exception e)
        {
            logger.error("Error " + e);
        }
        return false;
    }
}
