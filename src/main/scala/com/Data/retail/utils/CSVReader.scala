package com.Data.retail.utils

import org.apache.spark.sql.{DataFrame, SparkSession}
import org.apache.spark.sql.types.StructType

/**
 * Utility object for reading CSV files.
 *
 * Supports both schema inference and
 * explicit schema loading.
 */
object CSVReader {

  /**
   * Reads a CSV file using Spark's schema inference.
   *
   * @param spark SparkSession
   * @param path CSV file path
   * @param header Whether the CSV contains a header row
   * @param inferSchema Whether Spark should infer schema
   * @param delimiter Field delimiter
   * @return DataFrame
   */
  def read(
      spark: SparkSession,
      path: String,
      header: Boolean = true,
      inferSchema: Boolean = true,
      delimiter: String = ","
  ): DataFrame = {

    spark.read
      .format("csv")
      .option("header", header.toString)
      .option("inferSchema", inferSchema.toString)
      .option("delimiter", delimiter)
      .option("mode", "PERMISSIVE")
      .option("nullValue", "")
      .option("ignoreLeadingWhiteSpace", "true")
      .option("ignoreTrailingWhiteSpace", "true")
      .load(path)
  }

  /**
   * Reads a CSV file using an explicit schema.
   *
   * Recommended for production workloads.
   *
   * @param spark SparkSession
   * @param path CSV file path
   * @param schema Explicit StructType schema
   * @param header Whether the CSV contains a header row
   * @param delimiter Field delimiter
   * @return DataFrame
   */
  def readWithSchema(
      spark: SparkSession,
      path: String,
      schema: StructType,
      header: Boolean = true,
      delimiter: String = ","
  ): DataFrame = {

    spark.read
      .format("csv")
      .schema(schema)
      .option("header", header.toString)
      .option("delimiter", delimiter)
      .option("mode", "PERMISSIVE")
      .option("nullValue", "")
      .option("ignoreLeadingWhiteSpace", "true")
      .option("ignoreTrailingWhiteSpace", "true")
      .load(path)
  }

}