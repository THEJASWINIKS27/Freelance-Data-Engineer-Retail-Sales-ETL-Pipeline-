package com.Data.retail.hive

import com.Data.retail.utils.{ConfigLoader, LoggerUtil}
import org.apache.spark.sql.SparkSession

/**
 * Hive Loader
 *
 * Creates Hive tables over Bronze, Silver, Gold Parquet data.
 */
class HiveLoader {

  private val logger = LoggerUtil.getLogger(getClass)

  def registerTables(spark: SparkSession): Unit = {

    logger.info("Starting Hive table registration...")

    // Create database
    spark.sql(s"CREATE DATABASE IF NOT EXISTS ${ConfigLoader.hiveDatabase}")

    spark.sql(s"USE ${ConfigLoader.hiveDatabase}")

    // ---------------- BRONZE ----------------
    spark.sql(
      s"""
         |CREATE TABLE IF NOT EXISTS bronze_orders
         |USING PARQUET
         |LOCATION '${ConfigLoader.bronzePath}/orders'
         |""".stripMargin
    )

    // ---------------- SILVER ----------------
    spark.sql(
      s"""
         |CREATE TABLE IF NOT EXISTS silver_sales
         |USING PARQUET
         |LOCATION '${ConfigLoader.silverPath}/sales'
         |""".stripMargin
    )

    // ---------------- GOLD ----------------
    spark.sql(
      s"""
         |CREATE TABLE IF NOT EXISTS gold_daily_sales
         |USING PARQUET
         |LOCATION '${ConfigLoader.goldPath}/daily_sales'
         |""".stripMargin
    )

    spark.sql(
      s"""
         |CREATE TABLE IF NOT EXISTS gold_top_products
         |USING PARQUET
         |LOCATION '${ConfigLoader.goldPath}/top_products'
         |""".stripMargin
    )

    logger.info("Hive tables created successfully.")
  }
}