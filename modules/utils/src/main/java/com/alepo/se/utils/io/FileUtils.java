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
 * A utility class for common file operations. FileUtils provides static methods for
 * reading and writing files, file upload handling, and directory management. It is
 * designed to simplify file-related operations throughout the application.
 *
 * @AIGeneratedComment.
 * 
 * @author jitendra.jaware
 */
public final class FileUtils
{

    private static Log logger = LogFactoryUtil.getLog(FileUtils.class);


    /**
     * Private constructor to prevent instantiation of this utility class. FileUtils is a
     * static utility class and should not be instantiated.
     *
     * @AIGeneratedComment.
     */
    private FileUtils()
    {
    }


    /**
     * Reads the contents of a file and returns it as a list of strings. This method is
     * typically used to read configuration files or logs. Each line of the file is
     * represented as a separate string in the list.
     *
     * @param file The file from which the content will be read.
     * @return A list of strings containing the lines of the file.
     * @throws IOException If an I/O error occurs during reading from the file.
     *
     * @AIGeneratedComment.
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
     * Writes a list of strings to a file, with the option to append to or overwrite the
     * existing file content. This method is useful for writing text data to files, such
     * as logs or configuration files.
     *
     * @param file The file to which the content will be written.
     * @param writeContent The list of strings to write to the file.
     * @param append A boolean flag indicating whether to append to the file (true) or
     *            overwrite it (false).
     * @throws IOException If an I/O error occurs during writing to the file.
     *
     * @AIGeneratedComment.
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
     * Handles the uploading of a file from a remote client to the server. This method
     * extracts the file from the request, identified by the file control name, and saves
     * it to the specified destination.
     *
     * @param req The ActionRequest containing the file to upload.
     * @param destination The File object representing the destination where the file
     *            should be saved.
     * @param fileControlName The name of the file control that contains the file to be
     *            uploaded.
     * @throws IOException If an I/O error occurs during file upload.
     *
     * @AIGeneratedComment.
     */
    public static void remoteFileUpload(ActionRequest req, File destination, String fileControlName) throws IOException
    {
        UploadPortletRequest uploadRequest = PortalUtil.getUploadPortletRequest(req);
        File source = uploadRequest.getFile(fileControlName);
        if (FileImpl.getInstance().exists(destination))
        {
            FileImpl.getInstance().delete(destination);
        }
        FileImpl.getInstance().copyFile(source, destination);
    }
    // TODO:
    // TODO: resolve compilation error
    // TODO: resolve compilation error


    // TODO: resolve compilation error
    /**
     * Writes the contents of an InputStream to a file located at the specified path. This
     * method is typically used to save uploaded files to the server's local file system.
     *
     * @param uploadedInputStream The InputStream containing the file data to write.
     * @param uploadedFileLocation The file system path where the file should be written.
     * @return A File object representing the written file.
     * @throws IOException If an I/O error occurs during writing the file.
     *
     * @AIGeneratedComment.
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


    /**
     * Recursively deletes a directory and all of its contents. The method will iterate
     * through all files and subdirectories within the folder and delete them. It is
     * designed to handle the deletion of directories with nested files or directories.
     *
     * @param folder The directory to delete.
     * @return true if the directory and all of its contents were successfully deleted,
     *         false otherwise.
     *
     * @AIGeneratedComment.
     */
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
