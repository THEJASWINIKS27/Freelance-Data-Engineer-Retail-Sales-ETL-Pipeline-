package com.Data.retail.validation

import com.thejaswini.retail.utils.LoggerUtil
import org.apache.spark.sql.{DataFrame, SparkSession}
import org.apache.spark.sql.functions._

/**
 * Generic validation utility.
 *
 * Performs:
 * 1. Duplicate removal
 * 2. Null validation
 * 3. Business rule validation
 */
class Validation {

  private val logger = LoggerUtil.getLogger(getClass)

  /**
   * Validates a DataFrame.
   *
   * @param df Input DataFrame
   * @param requiredColumns Columns that cannot contain NULL
   * @param numericColumns Numeric columns that cannot be negative
   * @return (Validated DataFrame, ValidationResult)
   */
  def validate(
      df: DataFrame,
      requiredColumns: Seq[String],
      numericColumns: Seq[String]
  ): (DataFrame, ValidationResult) = {

    val totalRecords = df.count()

    logger.info(s"Validation started. Total records: $totalRecords")

    // ----------------------------------------
    // Remove duplicate rows
    // ----------------------------------------

    val distinctDF = df.dropDuplicates()

    val duplicateRemoved =
      totalRecords - distinctDF.count()

    // ----------------------------------------
    // Remove rows containing NULL
    // ----------------------------------------

    val nullFilteredDF =
      distinctDF.na.drop(requiredColumns)

    val nullRemoved =
      distinctDF.count() - nullFilteredDF.count()

    // ----------------------------------------
    // Business rule validation
    // Numeric columns must be >= 0
    // ----------------------------------------

    var validatedDF = nullFilteredDF

    numericColumns.foreach { column =>

      validatedDF =
        validatedDF.filter(col(column) >= 0)

    }

    val invalidRemoved =
      nullFilteredDF.count() - validatedDF.count()

    val validRecords =
      validatedDF.count()

    val result = ValidationResult(

      totalRecords = totalRecords,

      duplicateRecordsRemoved = duplicateRemoved,

      nullRecordsRemoved = nullRemoved,

      invalidRecordsRemoved = invalidRemoved,

      validRecords = validRecords

    )

    logger.info(s"Validation completed.")
    logger.info(s"Valid records: $validRecords")

    (validatedDF, result)

  }

}