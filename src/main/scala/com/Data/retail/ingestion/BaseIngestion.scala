package com.Data.retail.ingestion

import com.Data.retail.utils.{CSVReader, LoggerUtil}
import org.apache.logging.log4j.Logger
import org.apache.spark.sql.{DataFrame, SparkSession}
import org.apache.spark.sql.types.StructType

/**
 * Base class for all ingestion components.
 *
 * Provides reusable CSV reading, logging,
 * record counting, and exception handling.
 */
abstract class BaseIngestion {

  protected val logger: Logger =
    LoggerUtil.getLogger(this.getClass)

  /**
   * Reads a CSV file using an explicit Spark schema.
   *
   * @param spark SparkSession
   * @param path Input CSV path
   * @param schema Explicit schema
   * @return DataFrame
   */
  protected def readCsv(
      spark: SparkSession,
      path: String,
      schema: StructType
  ): DataFrame = {

    logger.info(s"Reading file: $path")

    try {

      val df = CSVReader.readWithSchema(
        spark = spark,
        path = path,
        schema = schema
      )

      logger.info(s"Successfully loaded ${df.count()} records from $path")

      df

    } catch {

      case ex: Exception =>

        logger.error(s"Failed to read file: $path", ex)

        throw ex

    }

  }

}