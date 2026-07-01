package com.Data.retail.pipeline

import com.Data.retail.utils.{ConfigLoader, LoggerUtil}
import org.apache.spark.sql.SparkSession
import org.apache.spark.sql.functions._

/**
 * Silver Layer Pipeline
 *
 * Responsibilities:
 * - Read Bronze Parquet files
 * - Clean and standardize data
 * - Join fact and dimension tables
 * - Add derived columns
 * - Write Silver Parquet files
 */
class SilverPipeline {

  private val logger = LoggerUtil.getLogger(getClass)

  def run(spark: SparkSession): Unit = {

    logger.info("========== Silver Pipeline Started ==========")

    // --------------------------------------------------
    // Read Bronze Layer
    // --------------------------------------------------

    val customers = spark.read.parquet(
      s"${ConfigLoader.bronzePath}/customers"
    )

    val products = spark.read.parquet(
      s"${ConfigLoader.bronzePath}/products"
    )

    val stores = spark.read.parquet(
      s"${ConfigLoader.bronzePath}/stores"
    )

    val orders = spark.read.parquet(
      s"${ConfigLoader.bronzePath}/orders"
    )

    // --------------------------------------------------
    // Standardize order date
    // --------------------------------------------------

    val cleanedOrders = orders
      .withColumn(
        "orderDate",
        to_date(col("orderDate"), "yyyy-MM-dd")
      )
      .withColumn(
        "salesAmount",
        col("quantity") * col("unitPrice")
      )
      .withColumn(
        "discountAmount",
        col("salesAmount") * col("discountPercent") / 100
      )
      .withColumn(
        "taxAmount",
        (col("salesAmount") - col("discountAmount")) *
          col("taxPercent") / 100
      )
      .withColumn(
        "netAmount",
        col("salesAmount") -
          col("discountAmount") +
          col("taxAmount")
      )

    // --------------------------------------------------
    // Join fact with dimensions
    // --------------------------------------------------

    val salesDF = cleanedOrders
      .join(customers, Seq("customerId"), "left")
      .join(products, Seq("productId"), "left")
      .join(stores, Seq("storeId"), "left")

    // --------------------------------------------------
    // Write Silver Layer
    // --------------------------------------------------

    salesDF.write
      .mode(ConfigLoader.outputMode)
      .parquet(
        s"${ConfigLoader.silverPath}/sales"
      )

    logger.info(s"Silver records: ${salesDF.count()}")

    logger.info("========== Silver Pipeline Completed ==========")

  }

}