package Helper;


import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExcelReader {//kugyf

    public ExcelReader() throws IOException {
    }

    public static Object freaddata_diff(String excelpath, String sheetName) {

        try {
            Dictionary<String, String> dict = new Hashtable<String, String>();
            Fillo fillo = new Fillo();
            Connection connection = fillo.getConnection(excelpath);
            String strQuery = "Select * from " + sheetName + " where Status = 'No'  order by ID";
            Recordset rs = connection.executeQuery(strQuery);
            int noOfColumns = rs.getFieldNames().size();
            ArrayList<String> fieldnames = rs.getFieldNames();
            rs.moveNext();
            for (int readloop = 0; readloop < noOfColumns; readloop++) {
                String colname = fieldnames.get(readloop);
                // if (!colname.equals("Application_Details")) {
                String dat = rs.getField(readloop).value();
                if (dat == null) {
                    dict.put(colname, "");
                } else {

                    dict.put(colname, dat);
                }
            }
            rs.close();
            connection.close();
            System.out.println("the returned object is " + dict.toString());
            return dict;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void StoreValue(String excelPath, String SheetName, String ColName, String Nid) {
        try {
            Fillo fillo = new Fillo();
            Connection connection = fillo.getConnection(excelPath);
            String StrQuery;
            StrQuery = "Update " + SheetName + " set " + ColName + "='" + "Used" + "'where ID='" + Nid + "'";
            connection.executeUpdate(StrQuery);
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void InsertResored(String excelPath, String SheetName, String StockName, String StockCode, String SellPrice, String BuyPrice, String BidQty, String AskQty) {
        try {
            Fillo fillo = new Fillo();
            Connection connection = fillo.getConnection(excelPath);
            String StrQuery;
            //StrQuery = "Update " + SheetName + " set " + ColName + "='" + "Used" + "'where ID='" + Nid + "'";
            StrQuery = "INSERT INTO " + SheetName + " (StockName,StockCode,SellPrice,BuyPrice,BidQty,AskQty) VALUES ('" + StockName + "', '" + StockCode + "', '" + SellPrice + "','" + BuyPrice + "', '" + BidQty + "','" + AskQty + "')";
            connection.executeUpdate(StrQuery);
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public static String getColValue(String excelPath, String SheetName, String fieldName, String filterfield, String filtervalue) {
        String queryValue;
        try {

            Fillo fillo = new Fillo();
            Connection connection = fillo.getConnection(excelPath);
            String StrQuery;
            StrQuery = "Select " + fieldName + " from " + SheetName + " where " + filterfield + " = '" + filtervalue + "'";
            Recordset rs = connection.executeQuery(StrQuery);
            rs.moveNext();
            queryValue = (rs.getField(0).value());
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
            queryValue = "Null";

        }
        return queryValue;

    }

    public static void setColValue(String excelPath, String SheetName, String filtercol, String filterval, String filterfield, String filtervalue) {
        try {
            Fillo fillo = new Fillo();
            Connection connection = fillo.getConnection(excelPath);
            String StrQuery;
            StrQuery = "UPDATE " + SheetName + " Set " + filterfield + "='" + filtervalue + "' where " + filtercol + " = '" + filterval + "'";
            connection.executeUpdate(StrQuery);
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public static void deleteRow(String excelPath, String SheetName, String filtercol, String filterval) {
        try {
            Fillo fillo = new Fillo();
            System.out.println("excelPath: "+excelPath);
            Connection connection = fillo.getConnection(excelPath);
            String StrQuery;
            StrQuery = "DELETE FROM " + SheetName + " where " + filtercol + " = '" + filterval + "'";
            connection.executeUpdate(StrQuery);
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public static void deleteAllRows(String excelPath) {
        try {
            Fillo fillo = new Fillo();
            Connection connection = fillo.getConnection(excelPath);
            String StrQuery;
            StrQuery = "DELETE FROM Summary_Report";
            connection.executeUpdate(StrQuery);
            connection.close();
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public static int getRecordCount(String excelPath, String SheetName, String StockCode) throws Exception {
        int rscount;
        Recordset rs;
        try {
            Fillo fillo = new Fillo();
            Connection connection = fillo.getConnection(excelPath);
            String strQuery = "Select * from " + SheetName + " where StockCode = '" + StockCode + "'";
            rs = connection.executeQuery(strQuery);
            //rs.moveLast();
            rscount = rs.getCount();

        } catch (FilloException e) {
            rscount = 0;
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println(rscount);
        return rscount;
    }

    public static String GetID(String FullString) {
        System.out.println("The full str is " + FullString);
        String ID = "";
        // Define regex patterns for each value
        Pattern patternId = Pattern.compile("ID=([^,}]+)");
        // Create matchers for each pattern
        Matcher matcherId = patternId.matcher(FullString);
        // Find and print the values
        if (matcherId.find()) {
            ID = matcherId.group(1);
            System.out.println("ID: " + matcherId.group(1));
        }
        return ID;
    }

    public static String GetMobileNumber(String FullString) {
        String MobileNumber = "";
        System.out.println("The full str is " + FullString);
        // Define regex patterns for each value
        Pattern patternMobileNumber = Pattern.compile("MobileNumber=(\\d+)");
        // Create matchers for each pattern
        Matcher matcherMobileNumber = patternMobileNumber.matcher(FullString);
        // Find and print the values
        if (matcherMobileNumber.find()) {
            MobileNumber = matcherMobileNumber.group(1);
            System.out.println("MobileNumber: " + matcherMobileNumber.group(1));
        }
        return MobileNumber;
    }

    public static String GetFatherNumber(String FullString) {
        String FatherNumber = "";
        System.out.println("The full str is " + FullString);
        // Define regex patterns for each value
        Pattern patternFatherNumber = Pattern.compile("FatherNumber=(\\d+)");
        // Create matchers for each pattern
        Matcher matcherFatherNumber = patternFatherNumber.matcher(FullString);
        // Find and print the values
        if (matcherFatherNumber.find()) {
            FatherNumber = matcherFatherNumber.group(1);
            System.out.println("FatherNumber: " + matcherFatherNumber.group(1));
        }
        return FatherNumber;
    }

    public static String GetFamilyMemberID(String FullString) {
        String FamilyMemberID = "";
        System.out.println("The full str is " + FullString);
        // Define regex patterns for each value
        Pattern patternFamilyMemberID = Pattern.compile("FamilyMember=(\\d+)");
        // Create matchers for each pattern
        Matcher matcherFamilyMemberID = patternFamilyMemberID.matcher(FullString);
        // Find and print the values
        if (matcherFamilyMemberID.find()) {
            FamilyMemberID = matcherFamilyMemberID.group(1);
            System.out.println("FamilyMemberID: " + matcherFamilyMemberID.group(1));
        }
        return FamilyMemberID;
    }
      public static String GetUserName(String FullString) {
        String UserName = "";
        System.out.println("The full str is " + FullString);
        // Define regex patterns for each value
        Pattern patternUserName = Pattern.compile("UserName=([^,}]*)");
        // Create matchers for each pattern
        Matcher matcherUserName = patternUserName.matcher(FullString);
        // Find and print the values
        if (matcherUserName.find()) {
            UserName = matcherUserName.group(1);
            System.out.println("UserName: " + matcherUserName.group(1));
        }
        return UserName;
    }




}


