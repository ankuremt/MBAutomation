package testcases;


import utils.DBUtilsUpdated;
import java.util.*;

public class DBTestupdated {
    public static void main(String[] args) {
        String query = "SELECT TS.SBMEVTUUID,TS.sbmrfnum,TS.SBMSENDERNAME,TS.SBMMVTUUID,TD.MODIDATE , ts.sbmcontact ,TS.SBMUBIRECV, TS.SBMUBISENDER,\r\n"
        		+ "TS.SBMISACTIVE,TD.SBMDREMARKS,TS.CREATEDATE, TS.SBMSENDERUSERTYPE,TS.SBMCONTACT,TD.SBMDINTERFACE, TD.SBMDMOBILEVERIFIED,\r\n"
        		+ "ts.SBMMOBILEISD,TS.EXFIELD2,TS.SBMPMTRFNUM, TS.sbmprjrfnum  FROM TPSBM TS JOIN TPSBMDETAILS\r\n"
        		+ "TD ON TS.SBMRFNUM=TD.SBMDSBMRFNUM WHERE TS.createdate >=? ORDER BY TS.createdate DESC LIMIT ?";
        
        		//"SELECT * FROM tpsbm tt WHERE tt.CREATEDATE >= ? LIMIT ?";

        
        /*String query = "SELECT TS.SBMEVTUUID,TS.sbmrfnum,TS.SBMSENDERNAME,TS.SBMMVTUUID,TD.MODIDATE , ts.sbmcontact ,TS.SBMUBIRECV, TS.SBMUBISENDER,\r\n"
        		+ "TS.SBMISACTIVE,TD.SBMDREMARKS,TS.CREATEDATE, TS.SBMSENDERUSERTYPE,TS.SBMCONTACT,TD.SBMDINTERFACE, TD.SBMDMOBILEVERIFIED,\r\n"
        		+ "ts.SBMMOBILEISD,TS.EXFIELD2,TS.SBMPMTRFNUM, TS.sbmprjrfnum  FROM TPSBM TS JOIN TPSBMDETAILS\r\n"
        		+ "TD ON TS.SBMRFNUM=TD.SBMDSBMRFNUM WHERE TS.createdate >=? ORDER BY TS.createdate DESC";
        		
        		*/
        
        
        //with the limit 
        List<Map<String, Object>> rows = DBUtilsUpdated.runSelectQuery(query, "2026-05-05",5);
        
      //without the limit 
      //  List<Map<String, Object>> rows = DBUtilsUpdated.runSelectQuery(query, "2025-12-08");

        for (Map<String, Object> row : rows) {
            System.out.println("Row Data: " + row);
            // Example: access column by name
            System.out.println("Created Date: " + row.get("CREATEDATE"));
        }
    }
}
