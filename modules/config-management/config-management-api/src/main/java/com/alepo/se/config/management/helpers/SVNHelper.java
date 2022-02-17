/*
 * Alepo Copyright
 */
package com.alepo.se.config.management.helpers;

import com.alepo.se.administrator.conf.ConfUtil;
import com.alepo.se.config.management.model.ConfFilePath;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.util.DateUtil;
import com.liferay.portal.kernel.util.GetterUtil;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.tmatesoft.svn.core.SVNCommitInfo;
import org.tmatesoft.svn.core.SVNErrorCode;
import org.tmatesoft.svn.core.SVNErrorMessage;
import org.tmatesoft.svn.core.SVNException;
import org.tmatesoft.svn.core.SVNLogEntry;
import org.tmatesoft.svn.core.SVNNodeKind;
import org.tmatesoft.svn.core.SVNProperties;
import org.tmatesoft.svn.core.SVNURL;
import org.tmatesoft.svn.core.auth.ISVNAuthenticationManager;
import org.tmatesoft.svn.core.internal.io.dav.DAVRepositoryFactory;
import org.tmatesoft.svn.core.internal.io.fs.FSRepositoryFactory;
import org.tmatesoft.svn.core.internal.io.svn.SVNRepositoryFactoryImpl;
import org.tmatesoft.svn.core.io.ISVNEditor;
import org.tmatesoft.svn.core.io.SVNRepository;
import org.tmatesoft.svn.core.io.SVNRepositoryFactory;
import org.tmatesoft.svn.core.io.diff.SVNDeltaGenerator;
import org.tmatesoft.svn.core.wc.SVNWCUtil;


// TODO: Auto-generated Javadoc
/**
 * The class SVNHelper is used for configuration management SVN authentication.
 * 
 */
public final class SVNHelper
{

    /** The Constant instance. */
    private static final SVNHelper instance = new SVNHelper();
    
    /** The svn enabled. */
    private boolean svnEnabled;
    
    /** The svn url. */
    private String svnURL;
    
    /** The svn user name. */
    private String svnUserName;
    
    /** The svn password. */
    private String svnPassword;
    
    /** The _log. */
    private static Log _log = LogFactoryUtil.getLog(SVNHelper.class);


    /**
     * Instantiates a new SVN helper.
     */
    private SVNHelper()
    {
        setSvnEnabled(GetterUtil.getBoolean(ConfUtil.getInstance().getKeyValue("[ConfigurationManagement]", "SVNEnabled", "admin.conf"), false));
        if (svnEnabled)
        {
            svnURL = GetterUtil.getString(ConfUtil.getInstance().getKeyValue("[ConfigurationManagement]", "SVNRepositiryURL", "admin.conf"));
            svnUserName = ConfUtil.getInstance().getKeyValue("[ConfigurationManagement]", "SVNUserName", "admin.conf");
            svnPassword = ConfUtil.getInstance().getKeyValue("[ConfigurationManagement]", "SVNPassword", "admin.conf");
            setupLibrary();
        }
    }


    /**
     * Returns the single instance of SVN helper.
     *
     * @return single instance of SVNHelper
     */
    public static SVNHelper getInstance()
    {
        return instance;
    }


    /**
     * Returns the repository.
     *
     * @return the repository
     * @throws SVNException the SVN exception
     */
    private SVNRepository getRepository() throws SVNException
    {
        SVNRepository repository = null;
        /*
         * Creates an instance of SVNRepository to work with the repository. All user's
         * requests to the repository are relative to the repository location used to
         * create this SVNRepository. SVNURL is a wrapper for URL strings that refer to
         * repository locations.
         */
        repository = SVNRepositoryFactory.create(SVNURL.parseURIEncoded(svnURL));
        ISVNAuthenticationManager authManager = SVNWCUtil.createDefaultAuthenticationManager(svnUserName, svnPassword);
        repository.setAuthenticationManager(authManager);
        return repository;
    }


    /**
     * Updates the SVN.
     *
     * @param configFileContents the config file contents
     * @param comments the comments
     * @param confFile the conf file
     * @param global the global
     * @return the long
     * @throws Exception the exception
     */
    public long updateSVN(String configFileContents, String comments, ConfFilePath confFile, boolean global) throws Exception
    {
        if (isSvnEnabled())
        {
            SVNRepository repository = getRepository();
            // got svn repository...
            String directoryPath = null;
            String filePath = null;
            if (global)
            {
                directoryPath = "/cluster/" + confFile.getNodeType();
            }
            else
            {
                directoryPath = "/node/" + confFile.getNodeType();
            }
            File f1 = new File(confFile.getPath());
            File localfile = new File(confFile.getPrimaryKey() + "_" + f1.getName());
            filePath = directoryPath + "/" + localfile.getName();
            // create directory and file path...
            SVNNodeKind nodeKind = repository.checkPath(directoryPath, -1);
            /*
             * Checks up if the current path really corresponds to a directory. If it
             * doesn't, the program exits. SVNNodeKind is that one who says what is
             * located at a path in a revision.
             */
            if (nodeKind == SVNNodeKind.NONE)
            {
                // directory not found create one here...
                _log.info("SVN folder not present adding folder");
                ISVNEditor editor = repository.getCommitEditor("Adding " + directoryPath, null);
                addDir(editor, directoryPath);
            }
            else if (nodeKind == SVNNodeKind.FILE)
            {
                SVNErrorMessage err = SVNErrorMessage.create(SVNErrorCode.UNKNOWN, "Entry at URL ''{0}'' is a file while directory was expected",
                        directoryPath);
                throw new SVNException(err);
            }
            SVNProperties fileProperties = new SVNProperties();
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            nodeKind = repository.checkPath(filePath, -1);
            ISVNEditor editor = null;
            if (nodeKind == SVNNodeKind.NONE)
            {
                _log.info("SVN file not present adding file");
                // file not present in svn, add new file...
                editor = repository.getCommitEditor("Adding File  " + filePath + ", " + comments, null);
                /*
                 * Add a directory and a file within that directory.
                 * 
                 * SVNCommitInfo object contains basic information on the committed
                 * revision, i.e. revision number, author name, commit date and commit
                 * message.
                 */
                SVNCommitInfo commitInfo = addFile(editor, directoryPath, filePath, configFileContents.getBytes(Charset.defaultCharset()));
                _log.info("File Added to repository: " + commitInfo);
            }
            else if (nodeKind == SVNNodeKind.DIR)
            {
                SVNErrorMessage err = SVNErrorMessage.create(SVNErrorCode.UNKNOWN, "Entry at URL ''{0}'' is a directory while file was expected",
                        directoryPath);
                throw new SVNException(err);
            }
            else
            {
                _log.info("SVN file is present modifying contents of file");
                // modify file contents here...
                repository.getFile(filePath, -1, fileProperties, baos);
                byte[] latestSVNContent = baos.toByteArray();
                if (!Arrays.equals(latestSVNContent, configFileContents.getBytes(Charset.defaultCharset())))
                {
                    editor = repository.getCommitEditor(comments, null);
                    SVNCommitInfo commitInfo = modifyFile(editor, directoryPath, filePath, latestSVNContent,
                            configFileContents.getBytes(Charset.defaultCharset()));
                    _log.info("File Modified in repository: " + commitInfo);
                }
                else
                {
                    _log.info("File contents are not modified, compare to latest revision..., commit skipped.");
                }
            }
            return repository.getLatestRevision();
        }
        _log.error("SVN is disabled, operating in normal mode!!!");
        return -9999;
    }


    /**
     * Sets the SVN to enable.
     *
     * @param svnEnabled the new svn enabled
     */
    private void setSvnEnabled(boolean svnEnabled)
    {
        this.svnEnabled = svnEnabled;
    }


    /**
     * Checks if SVN is enabled.
     *
     * @return true, if is svn enabled
     */
    public boolean isSvnEnabled()
    {
        return svnEnabled;
    }


    /**
     * Performs committing of an additional directory containing a file.
     *
     * @param editor the editor
     * @param dirPath the dir path
     * @return the SVN commit info
     * @throws SVNException the SVN exception
     */
    private SVNCommitInfo addDir(ISVNEditor editor, String dirPath) throws SVNException
    {
        /*
         * Always called first. Opens the current root directory. It means all
         * modifications will be applied to this directory until a next entry (located
         * inside the root) is opened/added.
         * 
         * -1 - revision is HEAD (actually, for a comit editor this number is irrelevant)
         */
        editor.openRoot(-1);
        /*
         * Adds a new directory (in this case - to the root directory for which the
         * SVNRepository was created). Since this moment all changes will be applied to
         * this new directory.
         * 
         * dirPath is relative to the root directory.
         * 
         * copyFromPath (the 2nd parameter) is set to null and copyFromRevision (the 3rd)
         * parameter is set to -1 since the directory is not added with history (is not
         * copied, in other words).
         */
        SVNRepository repository = getRepository();
        StringBuilder directoryPath = new StringBuilder("");
        String[] dirs = dirPath.split("/");
        for (String dir : dirs)
        {
            try
            {
                if (!dir.equals(""))
                {
                    directoryPath.append("/");
                    directoryPath.append(dir);
                    SVNNodeKind nodeKind = repository.checkPath(directoryPath.toString(), -1);
                    if (nodeKind != SVNNodeKind.NONE)
                    {
                        editor.openDir(directoryPath.toString(), -1);
                    }
                    else
                    {
                        editor.addDir(dir, null, -1);
                    }
                }
            }
            catch (Exception e)
            {
                _log.error(e.getMessage());
                editor.openDir(directoryPath.toString(), -1);
            }
        }
        /*
         * Adds a new file to the just added directory. The file path is also defined as
         * relative to the root directory.
         * 
         * copyFromPath (the 2nd parameter) is set to null and copyFromRevision (the 3rd
         * parameter) is set to -1 since the file is not added with history.
         */
        // editor.addFile(filePath, null, -1);
        /*
         * The next steps are directed to applying delta to the file (that is the full
         * contents of the file in this case).
         */
        // editor.applyTextDelta(filePath, null);
        /*
         * Use delta generator utility class to generate and send delta
         * 
         * Note that you may use only 'target' data to generate delta when there is no
         * access to the 'base' (previous) version of the file. However, using 'base' data
         * will result in smaller network overhead.
         * 
         * SVNDeltaGenerator will call editor.textDeltaChunk(...) method for each
         * generated "diff window" and then editor.textDeltaEnd(...) in the end of delta
         * transmission. Number of diff windows depends on the file size.
         */
        // SVNDeltaGenerator deltaGenerator = new SVNDeltaGenerator();
        // String checksum = deltaGenerator.sendDelta(filePath, new
        // ByteArrayInputStream(data), editor, true);
        /*
         * Closes the new added file.
         */
        // editor.closeFile(filePath, checksum);
        /*
         * Closes the new added directory.
         */
        for (String dir : dirs)
        {
            if (!dir.equals(""))
                editor.closeDir();
        }
        /*
         * Closes the root directory.
         */
        editor.closeDir();
        /*
         * This is the final point in all editor handling. Only now all that new
         * information previously described with the editor's methods is sent to the
         * server for committing. As a result the server sends the new commit information.
         */
        return editor.closeEdit();
    }


    /**
     * Adds the file.
     *
     * @param editor the editor
     * @param dirPath the dir path
     * @param filePath the file path
     * @param data the data
     * @return the SVN commit info
     * @throws SVNException the SVN exception
     */
    private SVNCommitInfo addFile(ISVNEditor editor, String dirPath, String filePath, byte[] data) throws SVNException
    {
        /*
         * Always called first. Opens the current root directory. It means all
         * modifications will be applied to this directory until a next entry (located
         * inside the root) is opened/added.
         * 
         * -1 - revision is HEAD (actually, for a comit editor this number is irrelevant)
         */
        editor.openRoot(-1);
        /*
         * Adds a new directory (in this case - to the root directory for which the
         * SVNRepository was created). Since this moment all changes will be applied to
         * this new directory.
         * 
         * dirPath is relative to the root directory.
         * 
         * copyFromPath (the 2nd parameter) is set to null and copyFromRevision (the 3rd)
         * parameter is set to -1 since the directory is not added with history (is not
         * copied, in other words).
         */
        editor.openDir(dirPath, -1);
        /*
         * Adds a new file to the just added directory. The file path is also defined as
         * relative to the root directory.
         * 
         * copyFromPath (the 2nd parameter) is set to null and copyFromRevision (the 3rd
         * parameter) is set to -1 since the file is not added with history.
         */
        editor.addFile(filePath, null, -1);
        /*
         * The next steps are directed to applying delta to the file (that is the full
         * contents of the file in this case).
         */
        editor.applyTextDelta(filePath, null);
        /*
         * Use delta generator utility class to generate and send delta
         * 
         * Note that you may use only 'target' data to generate delta when there is no
         * access to the 'base' (previous) version of the file. However, using 'base' data
         * will result in smaller network overhead.
         * 
         * SVNDeltaGenerator will call editor.textDeltaChunk(...) method for each
         * generated "diff window" and then editor.textDeltaEnd(...) in the end of delta
         * transmission. Number of diff windows depends on the file size.
         */
        SVNDeltaGenerator deltaGenerator = new SVNDeltaGenerator();
        String checksum = deltaGenerator.sendDelta(filePath, new ByteArrayInputStream(data), editor, true);
        /*
         * Closes the new added file.
         */
        editor.closeFile(filePath, checksum);
        /*
         * Closes the new added directory.
         */
        editor.closeDir();
        /*
         * Closes the root directory.
         */
        editor.closeDir();
        /*
         * This is the final point in all editor handling. Only now all that new
         * information previously described with the editor's methods is sent to the
         * server for committing. As a result the server sends the new commit information.
         */
        return editor.closeEdit();
    }


    /**
     * Modifies the file.
     *
     * @param editor the editor
     * @param dirPath the dir path
     * @param filePath the file path
     * @param oldData the old data
     * @param newData the new data
     * @return the SVN commit info
     * @throws SVNException the SVN exception
     */
    private SVNCommitInfo modifyFile(ISVNEditor editor, String dirPath, String filePath, byte[] oldData, byte[] newData) throws SVNException
    {
        /*
         * Always called first. Opens the current root directory. It means all
         * modifications will be applied to this directory until a next entry (located
         * inside the root) is opened/added.
         * 
         * -1 - revision is HEAD
         */
        editor.openRoot(-1);
        /*
         * Opens a next subdirectory (in this example program it's the directory added in
         * the last commit). Since this moment all changes will be applied to this
         * directory.
         * 
         * dirPath is relative to the root directory. -1 - revision is HEAD
         */
        editor.openDir(dirPath, -1);
        /*
         * Opens the file added in the previous commit.
         * 
         * filePath is also defined as a relative path to the root directory.
         */
        editor.openFile(filePath, -1);
        /*
         * The next steps are directed to applying and writing the file delta.
         */
        editor.applyTextDelta(filePath, null);
        /*
         * Use delta generator utility class to generate and send delta
         * 
         * Note that you may use only 'target' data to generate delta when there is no
         * access to the 'base' (previous) version of the file. However, here we've got
         * 'base' data, what in case of larger files results in smaller network overhead.
         * 
         * SVNDeltaGenerator will call editor.textDeltaChunk(...) method for each
         * generated "diff window" and then editor.textDeltaEnd(...) in the end of delta
         * transmission. Number of diff windows depends on the file size.
         */
        SVNDeltaGenerator deltaGenerator = new SVNDeltaGenerator();
        String checksum = deltaGenerator.sendDelta(filePath, new ByteArrayInputStream(oldData), 0, new ByteArrayInputStream(newData), editor, true);
        /*
         * Closes the file.
         */
        editor.closeFile(filePath, checksum);
        /*
         * Closes the directory.
         */
        editor.closeDir();
        /*
         * Closes the root directory.
         */
        editor.closeDir();
        /*
         * This is the final point in all editor handling. Only now all that new
         * information previously described with the editor's methods is sent to the
         * server for committing. As a result the server sends the new commit information.
         */
        return editor.closeEdit();
    }


    /**
     * Sets up the library.
     */
    private static void setupLibrary()
    {
        /*
         * For using over http:// and https://
         */
        DAVRepositoryFactory.setup();
        /*
         * For using over svn:// and svn+xxx://
         */
        SVNRepositoryFactoryImpl.setup();
        /*
         * For using over file:///
         */
        FSRepositoryFactory.setup();
    }


    /**
     * Reads the file.
     *
     * @param confFile the conf file
     * @param revision the revision
     * @return the string
     * @throws Exception the exception
     */
    public String readFile(ConfFilePath confFile, long revision) throws Exception
    {
        String directoryPath = null;
        String filePath = null;
        if (confFile.getIsGlobal() == 1)
        {
            directoryPath = "/cluster/" + confFile.getNodeType();
        }
        else
        {
            directoryPath = "/node/" + confFile.getNodeType();
        }
        File f1 = new File(confFile.getPath());
        File localfile = new File(confFile.getPrimaryKey() + "_" + f1.getName());
        filePath = directoryPath + "/" + localfile.getName();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        SVNProperties fileProperties = new SVNProperties();
        SVNRepository repository = instance.getRepository();
        repository.getFile(filePath, revision, fileProperties, baos);
        return new String(baos.toByteArray(), Charset.defaultCharset());
    }


    /**
     * Returns the file history.
     *
     * @param confFile the conf file
     * @return the file history
     */
    public List<Map<String, String>> getFileHistory(ConfFilePath confFile)
    {
        List<Map<String, String>> list = new ArrayList<Map<String, String>>();
        try
        {
            String directoryPath = null;
            String filePath = null;
            if (confFile.getIsGlobal() == 1)
            {
                directoryPath = "/cluster/" + confFile.getNodeType();
            }
            else
            {
                directoryPath = "/node/" + confFile.getNodeType();
            }
            File f1 = new File(confFile.getPath());
            File localfile = new File(confFile.getPrimaryKey() + "_" + f1.getName());
            filePath = directoryPath + "/" + localfile.getName();
            SVNRepository repository = instance.getRepository();
            Collection logEntries = null;
            try
            {
                logEntries = repository.log(new String[]{filePath}, null, 0, -1, true, true);
            }
            catch (SVNException svne)
            {
                throw svne;
            }
            for (Iterator entries = logEntries.iterator(); entries.hasNext();)
            {
                /*
                 * gets a next SVNLogEntry
                 */
                SVNLogEntry logEntry = (SVNLogEntry) entries.next();
                Map<String, String> data = new HashMap<String, String>();
                _log.debug("revision: " + logEntry.getRevision());
                /*
                 * gets the author of the changes made in that revision
                 */
                _log.debug("author: " + logEntry.getAuthor());
                /*
                 * gets the time moment when the changes were committed
                 */
                _log.debug("date: " + logEntry.getDate());
                /*
                 * gets the commit log message
                 */
                _log.debug("log message: " + logEntry.getMessage());
                String currentDate = DateUtil.getDate(logEntry.getDate(), "dd MMM yyyy HH:mm:ss", Locale.getDefault());
                data.put("revision", "" + logEntry.getRevision());
                data.put("author", logEntry.getAuthor());
                data.put("date", currentDate);
                data.put("message", logEntry.getMessage());
                list.add(data);
            }
        }
        catch (Exception ex)
        {
            _log.error(ex);
        }
        return list;
    }
}
