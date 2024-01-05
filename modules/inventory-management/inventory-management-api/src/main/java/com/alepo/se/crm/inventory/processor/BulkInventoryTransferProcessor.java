/*
 * Alepo Copyright
 */
package com.alepo.se.crm.inventory.processor;

import com.alepo.se.administrator.custom.exception.AlepoCustomException;
import com.alepo.se.administrator.service.SystemConfigurationsLocalServiceUtil;
import com.alepo.se.crm.inventory.constants.InventoryErrorKeys;
import com.alepo.se.crm.inventory.model.InventoryRepository;
import com.alepo.se.crm.inventory.model.StockTransferItems;
import com.alepo.se.crm.inventory.model.StockTransferNotes;
import com.alepo.se.crm.inventory.service.InventoryRepositoryLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferItemsLocalServiceUtil;
import com.alepo.se.crm.inventory.service.StockTransferNotesLocalServiceUtil;
import com.alepo.se.crm.reseller.model.Affiliates;
import com.alepo.se.crm.reseller.service.AffiliatesLocalServiceUtil;
import com.alepo.se.utils.pojo.LogWriterVO;
import com.alepo.se.workflow.handler.DelegateContext;
import com.alepo.se.workflow.handler.DelegateResponse;
import com.alepo.se.workflow.processor.base.RequestProcessor;
import com.liferay.counter.kernel.service.CounterLocalServiceUtil;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.exception.SystemException;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.PropsUtil;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;


// TODO: Auto-generated Javadoc
/**
 * The class InventoryTransferProcessor manages inventory transfer movement from one
 * location to another.
 */
@SuppressWarnings("serial")
import org.osgi.service.component.annotations.Component;

@Component(service = RequestProcessorAbstract.class)
public class BulkInventoryTransferProcessor extends RequestProcessor
{
    private Map<String,String>  StockTransferTypeMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "StockTransferType");    
    private Map<String, String> statusMap = new HashMap<String, String>();
    private List<String>[] dataItemArray  = new List[5];
    private String[] columns = new String[5] ;
    private Map<String, Integer> columnNameIndex = new HashMap<String,Integer>();
    private Map<String,String> affiliateNameMap =  new HashMap<String, String>();
    List<Affiliates> affiliateList = AffiliatesLocalServiceUtil.getAffiliateses(0,AffiliatesLocalServiceUtil.getAffiliatesesCount());
   
    /**
     * Instantiates a new Bulk inventory transfer processor.
     * 
     * @throws Exception the exception
     */

    
    public BulkInventoryTransferProcessor() throws Exception
    {
        super(null, false);
     
    }


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.alepo.se.workflow.processor.base.RequestProcessorAbstract#processRequest(com.alepo
     * .delegate.handler.DelegateContext)
     */
    @Override
    protected DelegateResponse processRequest(DelegateContext ctx)
    {
        return transferBulkInventory(ctx);
    }
    
   
    private void templateParser(BufferedReader br){
        String line ="";
        boolean first = true;
        int index = 0; 
        int dataIndex = 0; 
        for(int i =0 ; i<5;i++)
        {
            dataItemArray[i] = null;
            dataItemArray[i] = new ArrayList<>();
        }
         columnNameIndex = null;
         columnNameIndex = new HashMap<String,Integer>();
        try
        {
            while ((line = br.readLine()) != null)
            { 
                if (first)
                {
                    columns = line.split("\\|", -1);
                    if(columns.length > 1) 
                    {
                        
                        first = false;
                        for (String str : columns)
                        {
                            if(!(str.isEmpty()))
                            {
                                columnNameIndex.put(str.replace("@", "").trim(), index);
                                index++;
                            }
                        }
                        logger_.debug("Import Header [" + columnNameIndex.toString() + "]");
                     }
                }
                else
                {
                    String[] dataArray = line.split("\\|",-1);
                    logger_.debug("Data Array"+line);
                    try                        
                    {  
                        if(dataArray.length > 1) 
                        {
                            dataIndex = 0;
                            for (String str : dataArray) 
                            {                         
                                if(!(str.isEmpty())) 
                                {                                   
                                    dataItemArray[dataIndex].add(str.trim());
                                    dataIndex++;
                                }
                            }
                       }      
                    }
                    catch (Exception e)
                    {
                        
                    }
                   
                }  
            }
            br.close();
        }
        catch (IOException e)
        {
            logger_.error(e);
        }
           
      }
     
      
  
    
    /**
     * Accepts the delegate context and transfers the inventory to a selected location.
     * 
     * @param ctx the ctx
     * @return the delegate response
     */
    
    private DelegateResponse transferBulkInventory(DelegateContext ctx)
    {
        DelegateResponse response = getNewResponseObject();
        try
        {
            String logFilePath = "";
            boolean transferTypeCheck = true ;
            int methodCode = 0;
            Object[]   inventoryItemArray =  null;
            Object[]   inventoryserialNumberArray =  null;
            for (Iterator<Affiliates> iterator = affiliateList.iterator(); iterator.hasNext();)
            {
            Affiliates affiliates=  iterator.next();
            affiliateNameMap.put(affiliates.getAffiliateName(),"value");
            }
            affiliateNameMap.put(PropsUtil.get("ServiceProviderName"),"value");
            Map<String, Object> KeyparamMap  = ctx.getKeyparamMap();
            BufferedReader br  =    (BufferedReader) KeyparamMap.get("BufferedReader");
            templateParser(br);
            br = null;
         
            Object[] inventoryArray = null;
            Map<String, String[]> parameterMap = ctx.getHTTPParameterMap();
            
            String transferFrom = dataItemArray[columnNameIndex.get("transferFrom")].get(0);
            String transferTo = dataItemArray[columnNameIndex.get("transferTo")].get(0); 
            String transferType = dataItemArray[columnNameIndex.get("transferType")].get(0);
            Set<Entry<String,String>> transferTypeSet = StockTransferTypeMap.entrySet();
            for (Entry<String,String> entry: transferTypeSet) {
                if(transferType.equals(entry.getValue()))  { 
                transferType = entry.getKey();
                transferTypeCheck = false ;
                   break;
                }
                
            }
          
           String affiliatecheck = affiliateNameMap.get(transferTo);
           if(affiliatecheck.isEmpty() || transferTypeCheck )
           {
               throw new SystemException("Invalid affiliate OR transferType") ;
           }  
            String issuedBy = String.valueOf(parameterMap.get("issuedBy")[0]);
            String comment = String.valueOf(parameterMap.get("comment")[0]);
                if(columnNameIndex.get("inventoryItem") != null) {
                  inventoryItemArray =  dataItemArray[columnNameIndex.get("inventoryItem")].toArray();
                  inventoryArray = inventoryItemArray ;
                }else if(columnNameIndex.get("serialNumber") != null) {
                 methodCode = 1;
                 inventoryserialNumberArray =  dataItemArray[columnNameIndex.get("serialNumber")].toArray();
                 inventoryArray = inventoryserialNumberArray ;
                }
          
             KeyparamMap.clear();
            logger_.debug(" transferFrom check:" + transferFrom + "\n transferTo :" + transferTo + "\n issuedBy :" + issuedBy + "\n comment :" + comment
                    + "\n inventoryItemArray " + Arrays.toString(inventoryItemArray)+ "\n inventoryserialNumberArray: "+Arrays.toString(inventoryserialNumberArray)+ "\n inventoryArray: "+Arrays.toString(inventoryArray)+"\n methodCode: "+methodCode);
            long noteIndex = CounterLocalServiceUtil.increment(StockTransferNotes.class.getName());
            statusMap = SystemConfigurationsLocalServiceUtil.getConfiguration("admin", "InventoryStatus");
            /**
             * First Insert the stock transfer Items , If all inserted successfully then
             * insert stock note.
             */
     
      
            long successCount = insertStockTransferItems(transferTo, noteIndex, inventoryArray, ctx, methodCode);
        
            /**
             * Inserting StockTransferNotes entry after all items are transfered.
             */
            if (ctx.containsKey("logFilePath"))
            {
                logFilePath = GetterUtil.getString(String.valueOf(ctx.getValue("logFilePath")));
                response.setValue("logFilePath", logFilePath);
            }
            if (successCount > 0)
            {
                StockTransferNotes transferNote = StockTransferNotesLocalServiceUtil.createStockTransferNotes(noteIndex);
                transferNote.setTransferType(transferType);
                transferNote.setCreationTime(new Date());
                transferNote.setCreatedBy(issuedBy);
                transferNote.setIssuedBy(issuedBy);
                transferNote.setIssuedWhen(new Date());
                transferNote.setTransferFrom(transferFrom);
                transferNote.setTransferTo(transferTo);
                transferNote.setComment(comment);
                StockTransferNotesLocalServiceUtil.addStockTransferNotes(transferNote);
                response.setValue("noteIndex", noteIndex);
                response.setValue("successCount", successCount);
                response.setStatusKey(operation, InventoryErrorKeys.KEY_SUCCESSFULLY_TRANSFERED, Long.toString(noteIndex));
            }
            else
            {
                String failedCount = "";
                if (ctx.containsKey("failedCount"))
                {
                    failedCount = GetterUtil.getString(String.valueOf(ctx.getValue("failedCount")));
                }
                response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY, failedCount, logFilePath);
            }
        }
        catch (AlepoCustomException ex)
        {
            logger_.error(ex.getMessage());
            logger_.debug(ex);
            response.setStatus(ex); 
        }
        catch (SystemException e)
        {
            logger_.error(e.getMessage());
            logger_.debug(e);
            response.setStatusKey(ctx.getOperationCode(), InventoryErrorKeys.KEY_FAILED_TO_TRANSFER_INVENTORY, "ALL");
        }
        catch (PortalException e)
        {

            logger_.error(e);
        }
        catch (Exception e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        try
        {
        
            super.finalize();
        }
        catch (Throwable e)
        {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }  
        return response;
    }


    /**
     * Inserts the stock transfer items.
     *
     * @param transferTo the transfer to
     * @param noteIndex the note index
     * @param inventoryIndexArray the inventory index array
     * @param context the context
     * @return the long
     * @throws AlepoCustomException the alepo custom exception
     */
    private long insertStockTransferItems(String transferTo, long noteIndex, Object[] inventoryArray, DelegateContext context,int methodCode)
            throws AlepoCustomException, PortalException
    {
        long successCount = 0, failedCount = 0;
        try
        {
            List<LogWriterVO> listLogWriterVO = new ArrayList<LogWriterVO>();
            for (Object inventoryItem : inventoryArray)
            {
           
                logger_.debug("inventoryItem is :" + inventoryItem);
                /**
                 * Update Location of the inventory
                 */
                InventoryRepository inventoryRepository = null;
                   if (methodCode == 0) {
                      inventoryRepository = InventoryRepositoryLocalServiceUtil.getInventoryRepository(inventoryItem+"");
                   }
                   else if(methodCode == 1) {
                      inventoryRepository = InventoryRepositoryLocalServiceUtil.getInventoryBySerialNumber(inventoryItem+"");  
                     }
                if (inventoryRepository.getLocation().equalsIgnoreCase(transferTo))
                {
                    throw new AlepoCustomException(operation, InventoryErrorKeys.KEY_CAN_NOT_TRANSFER_TO_SAME_AFFILIATE);
                }
                if (inventoryRepository.getStatus() != 0 && inventoryRepository.getStatus() != 7)
                {
                    logger_.debug("Inventory items are in use by the subscriber" + inventoryRepository.getInventoryItem());
                    LogWriterVO logWriterVO = new LogWriterVO();
                    logWriterVO.setErrorCode("999");
                    if (inventoryRepository.getStatus() == 1)
                    {
                        logWriterVO.setErrorMessage("Inventory item is in use by the subscriber : ");
                        logWriterVO.setColumnList("Inventory item is in use by the subscriber >> UserIndex : " + inventoryRepository.getUserIndex()
                                + " , InventoryItem : " + inventoryRepository.getInventoryItem());
                    }
                    else
                    {
                        logWriterVO.setErrorMessage("Inventory item can't be transfered : ");
                        logWriterVO.setColumnList("Inventory item is in status : " + statusMap.get(String.valueOf(inventoryRepository.getStatus()))
                                + " , InventoryItem : " + inventoryRepository.getInventoryItem());
                    }
                    listLogWriterVO.add(logWriterVO);
                    failedCount++;
                }
                else
                {
                    inventoryRepository.setStatus(5);
                    inventoryRepository.setLocation(transferTo);
                    InventoryRepositoryLocalServiceUtil.updateInventoryRepository(inventoryRepository);
                    /**
                     * Insert StockTransferItems entry
                     */
                    StockTransferItems inventoryTransferItemsImpl = StockTransferItemsLocalServiceUtil
                            .createStockTransferItems(CounterLocalServiceUtil.increment(StockTransferItems.class.getName()));
                    inventoryTransferItemsImpl.setItemIndex(inventoryRepository.getInventoryRepositoryIndex());
                    inventoryTransferItemsImpl.setNoteIndex(noteIndex);
                    StockTransferItemsLocalServiceUtil.addStockTransferItems(inventoryTransferItemsImpl);
                    successCount++;
                }
            }
            if (failedCount > 0)
            {
                String complete_path = "";
                try
                {
                    complete_path = LogWriterVO.writeLogFile(listLogWriterVO, true);
                    logger_.info("adding errorlogs to log file, log file written at :" + complete_path);
                    context.setValue("logFilePath", complete_path);
                }
                catch (Exception e)
                {
                    logger_.error("cannot write file for userImport/BatchOperation");
                    logger_.error(e.getMessage(), e);
                }
            }
            context.setValue("successCount", successCount);
            context.setValue("failedCount", failedCount);
        }
        catch (SystemException e)
        {
            logger_.error(e);
            throw new AlepoCustomException(operation, InventoryErrorKeys.KEY_FAILED_TO_INSERT_TRANSFER_ITEMS, e);
        }
        return successCount;
    }
}