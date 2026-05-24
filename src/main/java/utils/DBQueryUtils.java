package utils;

import java.util.List;
import java.util.Map;

public class DBQueryUtils {

	// To get OTP from production
	public static String getOTPByMobile(String mobile) {
		String query = "SELECT property.mobile_otp(?) as OTP";
		List<Map<String, Object>> result = DBUtilsUpdated.runSelectQuery(query, mobile);

		if (result.isEmpty() || result.get(0).get("OTP") == null) {
			throw new RuntimeException("No OTP found for mobile: " + mobile);
		}

		String OTP = result.get(0).get("OTP").toString();
		System.out.println("OTP FROM DB :" + OTP);
		return OTP;
	}

	public static String getOTPByMobileSafe(String mobile) {

		String query = "SELECT property.mobile_otp(?) as OTP";
		List<Map<String, Object>> result = DBUtilsUpdated.runSelectQuery(query, mobile);

		if (result.isEmpty() || result.get(0).get("OTP") == null) {
			return null; // 🔥 DO NOT throw exception
		}

		String OTP = result.get(0).get("OTP").toString();
		System.out.println("OTP FROM DB :" + OTP);
		return OTP;
	}

	// Get latest contactId as query return pipe separated result in case of
	// multiple tpsbm
	public static String getSbmrfnumByMobile(String mobile) throws InterruptedException {
		Thread.sleep(3000);
		String query = "SELECT get_Contact_id(?) AS contact_id";
		List<Map<String, Object>> result = DBUtilsUpdated.runSelectQuery(query, mobile);

		if (result.isEmpty() || result.get(0).get("contact_id") == null) {
			throw new RuntimeException("No contact_id found for mobile: " + mobile);
		}

		String contactIds = result.get(0).get("contact_id").toString();
		String[] ids = contactIds.split("\\|");
		return ids[ids.length - 1].trim(); // pick last ID (latest)
	}

	// to Fetch TPSBM row
	public static Map<String, Object> getTpsbmRow(String contactId) {
		String query = "SELECT m.sbmrfnum, m.Exfield2, s.SBMDINTERFACE, s.Sbmdmobileverified, "
				+ "m.sbmisActive, m.sbmpmtrfnum,m.sbmprjrfnum "
				+ "FROM tpsbm m LEFT JOIN tpsbmdetails s ON s.SBMDSBMRFNUM=m.SBMRFNUM " + "WHERE m.sbmrfnum = ?";

		return DBUtilsUpdated.runSelectQuery(query, contactId).get(0);
	}

	// to Fetch TPPPMT row
	public static Map<String, Object> getTppmtRow(String propertyId) {
		String query = "SELECT * FROM tppmt nn WHERE nn.PMTRFNUM= ?";

		return DBUtilsUpdated.runSelectQuery(query, propertyId).get(0);
	}

	public static Map<String, Object> getTPUOTRow(String orderNumber) {

		String query = "select * from tpuot where UOTRFNUM= ? " + " order by createdate desc limit 1";

		return DBUtilsUpdated.runSelectQuery(query, orderNumber).get(0);
	}

	public static Map<String, Object> getSiteVisitEntry() {

		String query = "select * from tpsitevisitbook cc " + "where cc.buyer_ubirfnum = 63199677 "
				+ "order by createdate desc limit 1";

		return DBUtilsUpdated.runSelectQuery(query).get(0);
	}
	/*
	 * // Main method for testing public static void main(String[] args) { // Test
	 * getOTPByMobile try { String mobile = "6830101326"; // Replace with an actual
	 * mobile number in the DB String otp = getOTPByMobile(mobile);
	 * System.out.println("Received OTP: " + otp); } catch (Exception e) {
	 * e.printStackTrace();
	 * 
	 * }
	 * 
	 * // Test getSbmrfnumByMobile try { String mobile = "6830101326"; // Replace
	 * with an actual mobile number in the DB
	 * 
	 * String contactId = getSbmrfnumByMobile(mobile);
	 * System.out.println("Latest contactId: " + contactId); } catch (Exception e) {
	 * e.printStackTrace(); }
	 * 
	 * // Test getTpsbmRow
	 * 
	 * try {
	 * 
	 * String contactId = "5015193781"; // Replace with an actual contactId from the
	 * DB Map<String, Object> tpsbmRow = getTpsbmRow(contactId);
	 * System.out.println("TPSBM Row: " + tpsbmRow); } catch(Exception e) {
	 * e.printStackTrace(); } }
	 */

	/*
	 * 
	 * // Main method for testing public static void main(String[] args) { // Test
	 * getOTPByMobile try {
	 * 
	 * String propertyId = "71191017"; // Replace with an actual contactId from the
	 * DB Map<String, Object> tppmtRow = getTppmtRow(propertyId);
	 * System.out.println("TPPMT Row: " + tppmtRow);
	 * 
	 * }
	 * 
	 * catch(Exception e) { e.printStackTrace(); } }
	 */
}
