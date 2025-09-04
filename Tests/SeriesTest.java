package tvseriousapp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

/**
 * JUnit 5 Tests for Series class.
 */
public class SeriesTest {
    private Series seriesManager;

    @BeforeEach
    void setup() {
        seriesManager = new Series();

        // Manually add some series
        seriesManager.testAddSeries(new SeriesModel("001", "Game of Thrones", "18", "20"));
        seriesManager.testAddSeries(new SeriesModel("002", "Breaking Bad", "16", "30"));
    }

    @Test
    void testSearchSeriesFound() {
        SeriesModel result = seriesManager.testSearch("001");
        assertNotNull(result);
        assertEquals("Game of Thrones", result.SeriesName);
    }

    @Test
    void testSearchSeriesNotFound() {
        SeriesModel result = seriesManager.testSearch("999");
        assertNull(result);
    }

    @Test
    void testUpdateValidAge() {
        boolean updated = seriesManager.testUpdate("002", "18");
        assertTrue(updated);
        SeriesModel updatedSeries = seriesManager.testSearch("002");
        assertEquals("18", updatedSeries.SeriesAge);
    }

    @Test
    void testUpdateInvalidAge() {
        boolean updated = seriesManager.testUpdate("002", "100"); // invalid
        assertFalse(updated);
    }

    @Test
    void testDeleteYes() {
        boolean deleted = seriesManager.testDelete("001", true);
        assertTrue(deleted);
        assertNull(seriesManager.testSearch("001"));
    }

    @Test
    void testDeleteNo() {
        boolean deleted = seriesManager.testDelete("002", false);
        assertFalse(deleted);
        assertNotNull(seriesManager.testSearch("002"));
    }

    @Test
    void testReportNotEmpty() {
        String report = seriesManager.testReport();
        assertTrue(report.contains("Game of Thrones"));
        assertTrue(report.contains("Breaking Bad"));
    }
}
