package utils;


import utils.DBUtilsUpdated;
import java.util.List;
import java.util.Map;

public class DBValidationPage {

    // Validates SBMDMOBILEVERIFIED & SBMUBIRECV for latest contact rows
    public void validateMobileVerificationAndUBIRecv(String date, int limit) throws Exception {

        String query ="SELECT TS.SBMEVTUUID, TS.SBMRFNUM, TS.SBMSENDERNAME, TS.SBMMVTUUID, TD.MODIDATE, " +
                "TS.SBMCONTACT, TS.SBMUBIRECV, TS.SBMUBISENDER, TS.SBMISACTIVE, TD.SBMDREMARKS, " +
                "TS.CREATEDATE, TS.SBMSENDERUSERTYPE, TS.SBMCONTACT, TD.SBMDINTERFACE, " +
                "TD.SBMDMOBILEVERIFIED, TS.SBMMOBILEISD, TS.EXFIELD2, TS.SBMPMTRFNUM, TS.SBMPRJRFNUM " +
                "FROM TPSBM TS JOIN TPSBMDETAILS TD ON TS.SBMRFNUM = TD.SBMDSBMRFNUM " +
                "WHERE TS.CREATEDATE >= ? ORDER BY TS.CREATEDATE DESC LIMIT ?";
        		
        		
        		
        		/*"SELECT TS.SBMRFNUM, TS.SBMMVTUUID, TS.SBMDATE, TS.SBMSENDERNAME,  TD.MODIDATE, TS.SBMCONTACT,"+
        	    " TS.SBMUBIRECV, TS.SBMUBISENDER, TS.SBMISACTIVE, TS.CREATEDATE, TS.SBMSENDERUSERTYPE, TS.SBMCONTACT, TD.SBMDINTERFACE, " +
        	     "TD.SBMDMOBILEVERIFIED, TS.SBMMOBILEISD, TS.EXFIELD2, TS.SBMPMTRFNUM, TS.SBMPRJRFNUM FROM TPSBM TS JOIN TPSBMDETAILS "+
        	    " TD ON TS.SBMRFNUM = TD.SBMDSBMRFNUM WHERE TS.SBMMVTUUID ='767dd16c-7ee4-4a96-b53f-b211285b3551_tpm' "+
        	    " AND TD.MODIDATE >= CURRENT_TIMESTAMP - INTERVAL '5' DAY ORDER BY TD.MODIDATE DESC LIMIT ?";*/
        		
        		/*
                "SELECT TS.SBMEVTUUID, TS.SBMRFNUM, TS.SBMSENDERNAME, TS.SBMMVTUUID, TD.MODIDATE, " +
                "TS.SBMCONTACT, TS.SBMUBIRECV, TS.SBMUBISENDER, TS.SBMISACTIVE, TD.SBMDREMARKS, " +
                "TS.CREATEDATE, TS.SBMSENDERUSERTYPE, TS.SBMCONTACT, TD.SBMDINTERFACE, " +
                "TD.SBMDMOBILEVERIFIED, TS.SBMMOBILEISD, TS.EXFIELD2, TS.SBMPMTRFNUM, TS.SBMPRJRFNUM " +
                "FROM TPSBM TS JOIN TPSBMDETAILS TD ON TS.SBMRFNUM = TD.SBMDSBMRFNUM " +
                "WHERE TS.CREATEDATE >= ? ORDER BY TS.CREATEDATE DESC LIMIT ?";
                */

        List<Map<String, Object>> rows = DBUtilsUpdated.runSelectQuery(query, date, limit);

        if (rows.isEmpty()) {
            throw new Exception("❌ No DB rows found for validation for date ≥ " + date);
        }

        for (Map<String, Object> row : rows) {

            String verified = String.valueOf(row.get("SBMDMOBILEVERIFIED")).trim();
            Object ubiObj = row.get("SBMUBIRECV");
            String ubi = (ubiObj == null ? "" : ubiObj.toString().trim());

            // Validation 1 – SBMDMOBILEVERIFIED must be Y
            if (!verified.equals("Y")) {
                throw new AssertionError(
                        "❌ FAILED: SBMDMOBILEVERIFIED is NOT 'Y'. Found: " + verified +
                        "\nRow: " + row
                );
            }

            // Validation 2 – SBMUBIRECV must not be null/blank
            if (ubi.isEmpty()) {
                throw new AssertionError(
                        "❌ FAILED: SBMUBIRECV is NULL or blank.\nRow: " + row
                );
            }

            System.out.println("✅ PASS: Row validated successfully → SBMRFNUM: " + row.get("SBMRFNUM") + "   SBMMVTUUID: " +row.get("SBMMVTUUID") +"   SBMDMOBILEVERIFIED: "+row.get("SBMDMOBILEVERIFIED"));
        }
    }
}

