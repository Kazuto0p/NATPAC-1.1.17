package com.natpac.myapp;

import android.util.Log;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;


public class ExcelManager {
    XSSFWorkbook workbook = null;
    Sheet sheetPoints, sheetRID, sheetRCS;
    private static ExcelManager INSTANCE = null;
    private ExcelManager() {};
    public static synchronized ExcelManager getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new ExcelManager();
        }
        return(INSTANCE);
    }
    public void deletePointData(String pId){
        try {
            if (sheetPoints != null) {
                int rows = sheetPoints.getLastRowNum();//0 based
                Log.i(Constants.TAG, "Point data list size " + rows);
                for (int i = 0; i <= rows; i++) {
                    Row rowActive = sheetPoints.getRow(i);
                    Cell cell = rowActive.getCell(0);
                    String PID = cell.getStringCellValue();
                    if (PID.compareTo(pId) == 0) {
                        deleteRow(rowActive, sheetPoints);
                        Log.i(Constants.TAG, "Removed PID Row: " + i);
                        break;
                    }
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }

    }
    public void deleteRIDData(String pId){
        try {
            if (sheetRID != null) {
                int rows = sheetRID.getLastRowNum();//0 based
                Log.i(Constants.TAG, "RID data list size " + rows);

                for (int i = 0; i <= rows; i++) {
                    Row rowActive = sheetRID.getRow(i);
                    Cell cell = rowActive.getCell(0);
                    String PID = cell.getStringCellValue();
                    if (PID.compareTo(pId) == 0) {
                        deleteRow(rowActive, sheetRID);
                        Log.i(Constants.TAG, "Removed RID Row: " + i);
                        break;
                    }
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteRCSData(String pId){
        try {
            if (sheetRCS != null) {
                int rows = sheetRCS.getLastRowNum();//0 based
                Log.i(Constants.TAG, "RCS data list size " + rows);
                for (int i = 0; i <= rows; i++) {
                    Row rowActive = sheetRCS.getRow(i);
                    Cell cell = rowActive.getCell(0);
                    String PID = cell.getStringCellValue();
                    if (PID.compareTo(pId) == 0) {
                        deleteRow(rowActive, sheetRCS);
                        Log.i(Constants.TAG, "Removed RCS Row: " + i);
                        break;
                    }
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteRow(Row row, Sheet mysheet) {
        try {
            int lastRowNum = mysheet.getLastRowNum();
            int rowIndex = row.getRowNum();
            if (rowIndex >= 0 && rowIndex < lastRowNum) {
                mysheet.shiftRows(rowIndex + 1, lastRowNum, -1);
            }
            if (rowIndex == lastRowNum) {
                Row removingRow = mysheet.getRow(rowIndex);
                if (removingRow != null) {
                    mysheet.removeRow(removingRow);
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void createPointSheet (XSSFWorkbook workbook){
        sheetPoints = workbook.createSheet("Points");
        Row row = sheetPoints.createRow(0);

        Cell cell = row.createCell(0);
        cell.setCellValue("PID");
        cell = row.createCell(1);
        cell.setCellValue("Lat, Lng");
        cell = row.createCell(2);
        cell.setCellValue("Type");
        cell = row.createCell(3);
        cell.setCellValue("Details");
        cell = row.createCell(4);
        cell.setCellValue("Timestamp");
        cell = row.createCell(5);
        cell.setCellValue("Photos");

    }
    private void createRIDSheet (XSSFWorkbook workbook){
        sheetRID = workbook.createSheet("Road Inventory");
        Row row = sheetRID.createRow(0);

        Cell cell = row.createCell(0);
        cell.setCellValue("PID");
        cell = row.createCell(1);
        cell.setCellValue("Lat, Lng");
        cell = row.createCell(2);
        cell.setCellValue("Track Name");

        cell = row.createCell(3);
        cell.setCellValue("Pavement Type");

        cell = row.createCell(4);
        cell.setCellValue("Shoulder Type (LHS)");

        cell = row.createCell(5);
        cell.setCellValue("Shoulder Type (RHS)");

        cell = row.createCell(6);
        cell.setCellValue("Footpath Type (LHS)");

        cell = row.createCell(7);
        cell.setCellValue("Footpath Type (RHS)");

        cell = row.createCell(8);
        cell.setCellValue("Side Drain Type (LHS)");

        cell = row.createCell(9);
        cell.setCellValue("Side Drain Type (RHS)");

        cell = row.createCell(10);
        cell.setCellValue("Land Use (LHS)");

        cell = row.createCell(11);
        cell.setCellValue("Land Use (RHS)");

        cell = row.createCell(12);
        cell.setCellValue("Posted Speed Limit (Kmph)");

        cell = row.createCell(13);
        cell.setCellValue("Auto Stand");

        cell = row.createCell(14);
        cell.setCellValue("Taxi Stand");

        cell = row.createCell(15);
        cell.setCellValue("Bus Route");

        cell = row.createCell(16);
        cell.setCellValue("No. of Bus stops");

        cell = row.createCell(17);
        cell.setCellValue("Surface Condition");

        cell = row.createCell(18);
        cell.setCellValue("Encroachment");

        cell = row.createCell(19);
        cell.setCellValue("Street light position");

        cell = row.createCell(20);
        cell.setCellValue("Street light type");

        cell = row.createCell(21);
        cell.setCellValue("Sign boards");

        cell = row.createCell(22);
        cell.setCellValue("Road markings");

        cell = row.createCell(23);
        cell.setCellValue("Remarks");

        cell = row.createCell(24);
        cell.setCellValue("Timestamp");

     }
    private void createRCSSheet (XSSFWorkbook workbook){
        sheetRCS = workbook.createSheet("Road Cross Section");
        Row row = sheetRCS.createRow(0);


        Cell cell = row.createCell(0);
        cell.setCellValue("PID");
        cell = row.createCell(1);
        cell.setCellValue("Lat, Lng");

        cell = row.createCell(2);
        cell.setCellValue("Road category");

        cell = row.createCell(3);
        cell.setCellValue("No. of lanes");

        cell = row.createCell(4);
        cell.setCellValue("Divided");

        cell = row.createCell(5);
        cell.setCellValue("Lane type");

        cell = row.createCell(6);
        cell.setCellValue("Side Drain (LHS)");

        cell = row.createCell(7);
        cell.setCellValue("Side Drain (RHS)");

        cell = row.createCell(8);
        cell.setCellValue("Footpath (LHS)");

        cell = row.createCell(9);
        cell.setCellValue("Footpath (RHS)");

        cell = row.createCell(10);
        cell.setCellValue("Shoulder (LHS)");

        cell = row.createCell(11);
        cell.setCellValue("Carriageway (LHS)");

        cell = row.createCell(12);
        cell.setCellValue("Median");

        cell = row.createCell(13);
        cell.setCellValue("Carriageway (RHS)");

        cell = row.createCell(14);
        cell.setCellValue("Shoulder (RHS)");

        cell = row.createCell(15);
        cell.setCellValue("Roadway width");

        cell = row.createCell(16);
        cell.setCellValue("Timestamp");

    }
    public void exportExcelProject(String projectName){
        Log.i(Constants.TAG, "save excel sheets");
        try{
            if (workbook == null) {
                setupNewSheets();
            }
            File outFile = new File(Utils.getDefaultPathForAndroid("") + "/" + projectName + "_excel.xlsx");
            File parent = outFile.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }

            FileOutputStream outputStream = new FileOutputStream(outFile.getAbsolutePath());
            workbook.write(outputStream);

            outputStream.flush();
            outputStream.close();
        }catch (Exception e) {
            e.printStackTrace();
        }

    }
    public void addRCSData(List<Bean_RCS> listdatarcs){
        try {
            if (sheetRCS != null) {
                int crsh3 = sheetRCS.getLastRowNum();
                Log.i(Constants.TAG, "Rows -> " + crsh3);
                Log.i(Constants.TAG, "addRCSData");
                for (int i = 0; i < listdatarcs.size(); i++) {
                    Log.i(Constants.TAG, listdatarcs.get(i).getpid() + " added to excel");

                    Row row = sheetRCS.createRow(crsh3 + 1);

                    Cell cell = row.createCell(0);
                    cell.setCellValue(listdatarcs.get(i).getpid());

                    cell = row.createCell(1);
                    cell.setCellValue(listdatarcs.get(i).getlatlng());

                    cell = row.createCell(2);
                    cell.setCellValue(listdatarcs.get(i).getrcat());

                    cell = row.createCell(3);
                    cell.setCellValue(listdatarcs.get(i).getlaneName());

                    cell = row.createCell(4);
                    cell.setCellValue(listdatarcs.get(i).getlaned());

                    cell = row.createCell(5);
                    cell.setCellValue(listdatarcs.get(i).getlanet());

                    cell = row.createCell(6);
                    cell.setCellValue(listdatarcs.get(i).getsdlhs());

                    cell = row.createCell(7);
                    cell.setCellValue(listdatarcs.get(i).getsdrhs());

                    cell = row.createCell(8);
                    cell.setCellValue(listdatarcs.get(i).getfplhs());

                    cell = row.createCell(9);
                    cell.setCellValue(listdatarcs.get(i).getfprhs());

                    cell = row.createCell(10);
                    cell.setCellValue(listdatarcs.get(i).getfsw());

                    cell = row.createCell(11);
                    cell.setCellValue(listdatarcs.get(i).getcwwlhs());

                    cell = row.createCell(12);
                    cell.setCellValue(listdatarcs.get(i).getmdw());

                    cell = row.createCell(13);
                    cell.setCellValue(listdatarcs.get(i).getcwwrhs());

                    cell = row.createCell(14);
                    cell.setCellValue(listdatarcs.get(i).getssw());

                    cell = row.createCell(15);
                    cell.setCellValue(listdatarcs.get(i).getrww());

                    cell = row.createCell(16);
                    cell.setCellValue(listdatarcs.get(i).getts());

                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void addRIDData (List<Bean_RID> listdatarid){
        try {
            if (sheetRID != null) {
                int crsh2 = sheetRID.getLastRowNum();
                Log.i(Constants.TAG, "Rows -> " + crsh2);
                Log.i(Constants.TAG, "addRIDData");

                for (int i = 0; i < listdatarid.size(); i++) {

                    Log.i(Constants.TAG, listdatarid.get(i).getpid() + " added to excel");

                    Row row = sheetRID.createRow(crsh2 + 1);

                    Cell cell = row.createCell(0);
                    cell.setCellValue(listdatarid.get(i).getpid());

                    cell = row.createCell(1);
                    cell.setCellValue(listdatarid.get(i).getlatlng());

                    cell = row.createCell(2);
                    cell.setCellValue(listdatarid.get(i).gettname());

                    cell = row.createCell(3);
                    cell.setCellValue(listdatarid.get(i).getpavt());

                    cell = row.createCell(4);
                    cell.setCellValue(listdatarid.get(i).getshlt());

                    cell = row.createCell(5);
                    cell.setCellValue(listdatarid.get(i).getshltr());

                    cell = row.createCell(6);
                    cell.setCellValue(listdatarid.get(i).getfpt());

                    cell = row.createCell(7);
                    cell.setCellValue(listdatarid.get(i).getfptr());

                    cell = row.createCell(8);
                    cell.setCellValue(listdatarid.get(i).getsdt());

                    cell = row.createCell(9);
                    cell.setCellValue(listdatarid.get(i).getsdtr());

                    cell = row.createCell(10);
                    cell.setCellValue(listdatarid.get(i).getlu());

                    cell = row.createCell(11);
                    cell.setCellValue(listdatarid.get(i).getlur());

                    cell = row.createCell(12);
                    cell.setCellValue(listdatarid.get(i).getspeed());

                    cell = row.createCell(13);
                    cell.setCellValue(listdatarid.get(i).getats());

                    cell = row.createCell(14);
                    cell.setCellValue(listdatarid.get(i).gettxs());

                    cell = row.createCell(15);
                    cell.setCellValue(listdatarid.get(i).getbsr());

                    cell = row.createCell(16);
                    cell.setCellValue(listdatarid.get(i).getnbs());

                    cell = row.createCell(17);
                    cell.setCellValue(listdatarid.get(i).getsc());

                    cell = row.createCell(18);
                    cell.setCellValue(listdatarid.get(i).getenc());

                    cell = row.createCell(19);
                    cell.setCellValue(listdatarid.get(i).getslp());

                    cell = row.createCell(20);
                    cell.setCellValue(listdatarid.get(i).getslt());

                    cell = row.createCell(21);
                    cell.setCellValue(listdatarid.get(i).getsb());

                    cell = row.createCell(22);
                    cell.setCellValue(listdatarid.get(i).getrm());

                    cell = row.createCell(23);
                    cell.setCellValue(listdatarid.get(i).getrmks());

                    cell = row.createCell(24);
                    cell.setCellValue(listdatarid.get(i).getts());

                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void addPointData(List<Bean> pointlist){
        try {
            if (sheetPoints != null) {
                int crsh1 = sheetPoints.getLastRowNum();
                Log.i(Constants.TAG, "Rows -> " + crsh1);
                Log.i(Constants.TAG, "addPointData");

                for (int i = 0; i < pointlist.size(); i++) {
                    Log.i(Constants.TAG, pointlist.get(i).getpid() + " added to excel");

                    Row row = sheetPoints.createRow(crsh1 + 1);

                    Cell cell = row.createCell(0);
                    cell.setCellValue(pointlist.get(i).getpid());

                    cell = row.createCell(1);
                    cell.setCellValue(pointlist.get(i).getlatlng());

                    cell = row.createCell(2);
                    cell.setCellValue(pointlist.get(i).gettype());

                    cell = row.createCell(3);
                    cell.setCellValue(pointlist.get(i).getdesc());

                    cell = row.createCell(4);
                    cell.setCellValue(pointlist.get(i).getts());


                    String[] splitimg = pointlist.get(i).getimg().split(" ");
                    for (int j = 0; j < splitimg.length; j++) {
                        if (!splitimg[j].isEmpty()) {
                            cell = row.createCell(5 + j);
                            cell.setCellValue("=HYPERLINK(\"" + splitimg[j] + "\",\"" + splitimg[j] + "\")");
                        }
                    }
                }
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void setupNewSheets(){
        workbook = new XSSFWorkbook();
        createPointSheet(workbook);
        createRIDSheet(workbook);
        createRCSSheet(workbook);
        Log.i(Constants.TAG, "setup excel new sheets");
        //exportExcelProject(projectName);
    }
    public void setupExcelProject(String projectName, Boolean bOverwrite) {
        try{
            Log.i(Constants.TAG, "setup excel sheets");
            File excelFile = new File(Utils.getDefaultPathForAndroid("") + "/" + projectName + "_excel.xlsx");

            if (bOverwrite && excelFile.exists()){
                excelFile.delete();
                setupNewSheets();
                Log.i(Constants.TAG, " excel creation " + excelFile.getAbsolutePath());
            }
            else if (excelFile.exists()){//open and ready for reads and writes
                FileInputStream fis = new FileInputStream(excelFile );
                workbook = new XSSFWorkbook( fis);
                sheetPoints = workbook.getSheetAt(0);
                sheetRID = workbook.getSheetAt(1);
                sheetRCS = workbook.getSheetAt(2);
                Log.i(Constants.TAG, "setup excel load sheets " + excelFile.getAbsolutePath());
            }
            else { // file need to be created
                setupNewSheets();
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void DeleteSaveData(String projectName) {
        try {


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
