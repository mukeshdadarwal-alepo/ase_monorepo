package com.alepo.se.crm.inventory.util;

import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.processor.InventoryTransferData;
import com.alepo.se.utils.pojo.LogWriterVO;
import com.alepo.se.workflow.handler.DelegateContext;
import com.liferay.petra.string.StringPool;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class InventoryTransferTaskData
{
    private  long successCount=0l, failedCount=0l, noteIndex;
    private  String transferTo;
    private  Map<String, String> statusMap;
    private  Lock successCountLock=new ReentrantLock();
    private  Lock failedCountLock=new ReentrantLock();
    private  Lock logWriterLock=new ReentrantLock();
    private  Lock InventoryRepositoryListLock=new ReentrantLock();
    private  List<LogWriterVO> listLogWriterVO=new ArrayList<LogWriterVO>();
    private  DelegateContext context;
    private  final String InventoryitemInUse = "Inventory item is in use by the subscriber : ";
    private  final String InventoryitemNotTransfer = "Inventory item can't be transfered : ";
    private  final String InventoryitemInUseErrorDetail = "Inventory item is in use by the subscriber >> UserIndex : ";
    private  final String InventoryitemNotTransferErrorDetail = "Inventory item is in status : ";
    private final Log logger_ = LogFactoryUtil.getLog(this.getClass());
    private  Map<Long, InventoryTransferData> InventoryTransferDataMap;
    private  List<String> inventoryTypeIndexArray;
    private  String[] discounts;
    private  String[] discountType;
    private  String[] taxTypeIndex;
    private  boolean throwCustomException=false;
    private  List<InventoryRepository> Old_InventoryRepositoryList=new ArrayList<>();
    private  Map<String, Integer> autoAcceptMap=new HashMap<String, Integer>();
    private  int status=5;
    private  String errorMessageKey=StringPool.BLANK;
    
    public InventoryTransferTaskData()
    {
       
    }

    
    public long getSuccessCount()
    {
        return successCount;
    }

    
    public void setSuccessCount(long successCount)
    {
        this.successCount = successCount;
    }

    
    public long getFailedCount()
    {
        return failedCount;
    }

    
    public void setFailedCount(long failedCount)
    {
        this.failedCount = failedCount;
    }

    
    public long getNoteIndex()
    {
        return noteIndex;
    }

    
    public void setNoteIndex(long noteIndex)
    {
        this.noteIndex = noteIndex;
    }

    
    public String getTransferTo()
    {
        return transferTo;
    }

    
    public void setTransferTo(String transferTo)
    {
        this.transferTo = transferTo;
    }

    
    public Map<String, String> getStatusMap()
    {
        return statusMap;
    }

    
    public void setStatusMap(Map<String, String> statusMap)
    {
        this.statusMap = statusMap;
    }

    
    public Lock getSuccessCountLock()
    {
        return successCountLock;
    }

    
    public void setSuccessCountLock(Lock successCountLock)
    {
        this.successCountLock = new ReentrantLock();
    }

    
    public Lock getFailedCountLock()
    {
        return failedCountLock;
    }

    
    public void setFailedCountLock(Lock failedCountLock)
    {
        this.failedCountLock = failedCountLock;
    }

    
    public Lock getLogWriterLock()
    {
        return logWriterLock;
    }

    
    public void setLogWriterLock(Lock logWriterLock)
    {
        this.logWriterLock = logWriterLock;
    }

    
    public Lock getInventoryRepositoryListLock()
    {
        return InventoryRepositoryListLock;
    }

    
    public void setInventoryRepositoryListLock(Lock inventoryRepositoryListLock)
    {
        InventoryRepositoryListLock = inventoryRepositoryListLock;
    }

    
    public List<LogWriterVO> getListLogWriterVO()
    {
        return listLogWriterVO;
    }

    
    public void setListLogWriterVO(List<LogWriterVO> listLogWriterVO)
    {
        this.listLogWriterVO = listLogWriterVO;
    }

    
    public DelegateContext getContext()
    {
        return context;
    }

    
    public void setContext(DelegateContext context)
    {
        this.context = context;
    }

    
    public Map<Long, InventoryTransferData> getInventoryTransferDataMap()
    {
        return InventoryTransferDataMap;
    }

    
    public void setInventoryTransferDataMap(Map<Long, InventoryTransferData> inventoryTransferDataMap)
    {
        InventoryTransferDataMap = inventoryTransferDataMap;
    }

    
    public List<String> getInventoryTypeIndexArray()
    {
        return inventoryTypeIndexArray;
    }

    
    public void setInventoryTypeIndexArray(List<String> inventoryTypeIndexArray)
    {
        this.inventoryTypeIndexArray = inventoryTypeIndexArray;
    }

    
    public String[] getDiscounts()
    {
        return discounts;
    }

    
    public void setDiscounts(String[] discounts)
    {
        this.discounts = discounts;
    }

    
    public String[] getDiscountType()
    {
        return discountType;
    }

    
    public void setDiscountType(String[] discountType)
    {
        this.discountType = discountType;
    }

    
    public String[] getTaxTypeIndex()
    {
        return taxTypeIndex;
    }

    
    public void setTaxTypeIndex(String[] taxTypeIndex)
    {
        this.taxTypeIndex = taxTypeIndex;
    }

    
    public boolean isThrowCustomException()
    {
        return throwCustomException;
    }

    
    public void setThrowCustomException(boolean throwCustomException)
    {
        this.throwCustomException = throwCustomException;
    }

    
    public List<InventoryRepository> getOld_InventoryRepositoryList()
    {
        return Old_InventoryRepositoryList;
    }

    
    public void setOld_InventoryRepositoryList(List<InventoryRepository> old_InventoryRepositoryList)
    {
        Old_InventoryRepositoryList = old_InventoryRepositoryList;
    }

    
    public Map<String, Integer> getAutoAcceptMap()
    {
        return autoAcceptMap;
    }

    
    public void setAutoAcceptMap(Map<String, Integer> autoAcceptMap)
    {
        this.autoAcceptMap = autoAcceptMap;
    }

    
    public int getStatus()
    {
        return status;
    }

    
    public void setStatus(int status)
    {
        this.status = status;
    }

    
    public String getErrorMessageKey()
    {
        return errorMessageKey;
    }

    
    public void setErrorMessageKey(String errorMessageKey)
    {
        this.errorMessageKey = errorMessageKey;
    }

    
    public String getInventoryitemInUse()
    {
        return InventoryitemInUse;
    }

    
    public String getInventoryitemNotTransfer()
    {
        return InventoryitemNotTransfer;
    }

    
    public String getInventoryitemInUseErrorDetail()
    {
        return InventoryitemInUseErrorDetail;
    }

    
    public String getInventoryitemNotTransferErrorDetail()
    {
        return InventoryitemNotTransferErrorDetail;
    }

    
    public Log getLogger_()
    {
        return logger_;
    }
    
    
}
