package com.keithcontridas.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * TablePage for The Internet test application.
 * Provides methods for interacting with and validating table elements.
 * Demonstrates complex element interactions and data extraction from tables.
 */
public class TablePage extends BasePage {

    // Locators
    private static final By TABLE = By.id("table1");
    private static final By TABLE_ROWS = By.xpath("//table[@id='table1']//tr");
    private static final By TABLE_HEADERS = By.xpath("//table[@id='table1']//th");
    private static final By PAGE_HEADING = By.xpath("//h3");

    /**
     * Initialize TablePage with WebDriver.
     *
     * @param driver the WebDriver instance
     */
    public TablePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Get the number of rows in the table (excluding header row).
     *
     * @return the number of table rows
     */
    public int getTableRowCount() {
        logger.info("Getting table row count");
        List<WebElement> rows = findElements(TABLE_ROWS);
        return rows.size() - 1; // Subtract 1 for header row
    }

    /**
     * Get the number of columns in the table.
     *
     * @return the number of table columns
     */
    public int getTableColumnCount() {
        logger.info("Getting table column count");
        List<WebElement> headers = findElements(TABLE_HEADERS);
        return headers.size();
    }

    /**
     * Get text from a specific table cell.
     *
     * @param row    the row number (1-indexed)
     * @param column the column number (1-indexed)
     * @return the cell text
     */
    public String getTableCellText(int row, int column) {
        logger.info("Getting table cell text: row=" + row + ", column=" + column);
        By cellLocator = By.xpath("//table[@id='table1']//tr[" + (row + 1) + "]//td[" + column + "]");
        return getText(cellLocator);
    }

    /**
     * Verify that the table page is loaded.
     *
     * @return true if table page is displayed
     */
    public boolean isTablePageLoaded() {
        return isElementDisplayed(TABLE);
    }

    /**
     * Get all text from a specific row.
     *
     * @param row the row number (1-indexed)
     * @return list of cell texts in the row
     */
    public List<WebElement> getTableRowCells(int row) {
        logger.info("Getting cells for row: " + row);
        By rowLocator = By.xpath("//table[@id='table1']//tr[" + (row + 1) + "]//td");
        return findElements(rowLocator);
    }
}
