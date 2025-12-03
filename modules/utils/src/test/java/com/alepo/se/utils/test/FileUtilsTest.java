package com.alepo.se.utils.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.alepo.se.utils.io.FileUtils;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.util.FileImpl;

import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;


public class FileUtilsTest
{

    @Test
    public void testReadContents_FileExists() throws IOException
    {
        File file = mock(File.class);
        when(file.exists()).thenReturn(true);
        try (MockedStatic<FileImpl> mockedFileImpl = Mockito.mockStatic(FileImpl.class);
                MockedStatic<LogFactoryUtil> mockedLogFactory = Mockito.mockStatic(LogFactoryUtil.class))
        {
            FileImpl fileImplMock = mock(FileImpl.class);
            mockedFileImpl.when(FileImpl::getInstance).thenReturn(fileImplMock);
            Log logMock = mock(Log.class);
            mockedLogFactory.when(() -> LogFactoryUtil.getLog(any(Class.class))).thenReturn(logMock);
            List<String> expectedList = Arrays.asList("Line 1", "Line 2");
            when(fileImplMock.toList(any(InputStreamReader.class))).thenReturn(expectedList);
            List<String> result = FileUtils.readContents(file);
            assertEquals(expectedList, result, "The read contents should match the expected list.");
            verify(logMock).warn("File successfully read!!!");
        }
    }


    @Test
    public void testWriteContents_FileNotWritable() throws IOException
    {
        File file = mock(File.class);
        List<String> content = Arrays.asList("Content 1", "Content 2");
        try (MockedStatic<FileImpl> mockedFileImpl = Mockito.mockStatic(FileImpl.class);
                MockedStatic<LogFactoryUtil> mockedLogFactory = Mockito.mockStatic(LogFactoryUtil.class))
        {
            FileImpl fileImplMock = mock(FileImpl.class);
            mockedFileImpl.when(FileImpl::getInstance).thenReturn(fileImplMock);
            Log logMock = mock(Log.class);
            mockedLogFactory.when(() -> LogFactoryUtil.getLog(any(Class.class))).thenReturn(logMock);
            doThrow(new IOException()).when(fileImplMock).write(file, "Content 1", false, true);
            boolean result = FileUtils.writeContents(file, content, true);
            assertFalse(result, "Writing content should fail and return false.");
            verify(logMock).error(anyString());
        }
    }
    // Additional test cases can be added here for other methods like remoteFileUpload,
    // writeToFile, and deleteDirectory
}
