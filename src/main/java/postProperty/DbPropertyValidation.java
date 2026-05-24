package postProperty;

import java.util.Map;

import org.testng.asserts.SoftAssert;

import base.TestBase;
import utils.DBQueryUtils;

public class DbPropertyValidation extends TestBase {
	SoftAssert softAssert = new SoftAssert();

	public void DbPropertyValidationSale(String tppmtrfnum, String pmtlisttype, String pmtCNDProptype) {
		Map<String, Object> pmtData = DBQueryUtils.getTppmtRow(tppmtrfnum);
		// print all the DB columns for given PMTRFNUM to verify which columns are
		// coming null or with wrong values, as per requirement we can remove the
		// columns which are not required for validation and keep only required ones
		/*
		 * // ✅ Print all DB columns System.out.println("===== DB DATA FOR PMTRFNUM: " +
		 * tppmtrfnum + " ====="); for (Map.Entry<String, Object> entry :
		 * pmtData.entrySet()) { System.out.println(entry.getKey() + " = " +
		 * entry.getValue()); }
		 * System.out.println("==============================================");
		 */
		softAssert.assertTrue(pmtData.get("PMTISACTIVE").toString().equalsIgnoreCase("Y"), "Property Is not Active");
		softAssert.assertTrue(pmtData.get("PMTCNDPROPTYPE").toString().equalsIgnoreCase(pmtCNDProptype),
				"pmtCNDProptype value mismatch");
		softAssert.assertTrue(pmtData.get("PMTLISTTYPE").toString().equalsIgnoreCase(pmtlisttype),
				"pmtlisttype value mismatch");
		softAssert.assertNotNull(pmtData.get("PMTSALEPRICE"), "PMTSALEPRICE value is null");
		softAssert.assertAll();
	}

	public void DbPropertyValidationRent(String tppmtrfnum, String pmtlisttype, String pmtCNDProptype) {
		Map<String, Object> pmtData = DBQueryUtils.getTppmtRow(tppmtrfnum);
		// print all the DB columns for given PMTRFNUM to verify which columns are
		// coming null or with wrong values, as per requirement we can remove the
		// columns which are not required for validation and keep only required ones
		/*
		 * // ✅ Print all DB columns System.out.println("===== DB DATA FOR PMTRFNUM: " +
		 * tppmtrfnum + " ====="); for (Map.Entry<String, Object> entry :
		 * pmtData.entrySet()) { System.out.println(entry.getKey() + " = " +
		 * entry.getValue()); }
		 * System.out.println("==============================================");
		 */
		softAssert.assertTrue(pmtData.get("PMTISACTIVE").toString().equalsIgnoreCase("Y"), "Property Is not Active");
		softAssert.assertTrue(pmtData.get("PMTCNDPROPTYPE").toString().equalsIgnoreCase(pmtCNDProptype),
				"pmtCNDProptype value mismatch");
		softAssert.assertTrue(pmtData.get("PMTLISTTYPE").toString().equalsIgnoreCase(pmtlisttype),
				"pmtlisttype value mismatch");
		softAssert.assertNotNull(pmtData.get("PMTRENTPRICE"), "PMTRENTPRICE value is null");
		softAssert.assertAll();
	}

	public void printDBValues() {

	}

	public void validatePaymentFailureDB(String orderNumber) {
		Map<String, Object> paymentData = DBQueryUtils.getTPUOTRow(orderNumber);
		System.out.println("===== PAYMENT FAILURE DB DATA =====");
		for (Map.Entry<String, Object> entry : paymentData.entrySet()) {
			System.out.println(entry.getKey() + " = " + entry.getValue());
		}
		System.out.println("===================================");
		softAssert.assertNotNull(paymentData, "No entry found in TPUOT table");
		String payState = paymentData.get("UOTCNDPAYSTATE").toString();
		softAssert.assertTrue(payState.equalsIgnoreCase("50000") || payState.equalsIgnoreCase("50002"),
				"Payment failure status mismatch");
		softAssert.assertAll();
	}

	public void validateBookSiteVisitDB() {

		Map<String, Object> siteVisitData = DBQueryUtils.getSiteVisitEntry();

		System.out.println("===== SITE VISIT DB DATA =====");

		for (Map.Entry<String, Object> entry : siteVisitData.entrySet()) {

			System.out.println(entry.getKey() + " = " + entry.getValue());
		}

		System.out.println("===================================");

		softAssert.assertNotNull(siteVisitData, "No DB entry found in tpsitevisitbook");

		softAssert.assertNotNull(siteVisitData.get("slot"), "Slot value is null");

		softAssert.assertNotNull(siteVisitData.get("interface"), "Interface value is null");

		System.out.println("Book Site Visit DB validated successfully");

		softAssert.assertAll();
	}
}
