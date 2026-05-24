package testcases;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;
import utils.DataProviderUtils;
import utils.SolrUtils;
import utils.SolrUtilsUpdated;

public class SolrTestUpdated {

	
	@Test(dataProvider = "solrQueriesFromExcel", dataProviderClass = DataProviderUtils.class)
	public void testSolrQueries(Map<String, String> data) {
	    String coreName = data.get("coreName");
	    String params = data.get("params");
	    int expectedNumFound = Integer.parseInt(data.get("expectedNumFound"));

	    List<Map<String, String>> results = SolrUtilsUpdated.querySolr(coreName, params);

	    // Validate row count
	    Assert.assertEquals(results.size(), expectedNumFound, "Row count mismatch!");

	    // Collect IDs
	    List<String> ids = new ArrayList<>();

	    // Validate specific fields
	    for (Map<String, String> row : results) {
	        Assert.assertNotNull(row.get("id"), "id should not be null");
	        Assert.assertTrue(
	                row.get("url").contains("Noida") || row.get("url").contains("Madurai"),
	                "URL must contain valid city: " + row.get("url")
	        );

	        // Save ID
	        ids.add(row.get("id"));
	    }

	    // Print all IDs
	    System.out.println("🔑 All IDs: " + ids);
	}


	}

