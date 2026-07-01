package com.Data.retail.pipeline

import com.Data.retail.utils.{ConfigLoader, LoggerUtil}
import org.apache.spark.sql.SparkSession
import org.apache.spark.sql.functions._

/**
 * Gold Layer Pipeline
 *
 * Responsibilities:
 * - Read Silver layer
 * - Generate business KPIs
 * - Write Gold datasets
 */
class GoldPipeline {

  private val logger = LoggerUtil.getLogger(getClass)

  def run(spark: SparkSession): Unit = {

    logger.info("========== Gold Pipeline Started ==========")

    // Read Silver sales dataset
    val salesDF = spark.read.parquet(
      s"${ConfigLoader.silverPath}/sales"
    )

    // =====================================================
    // KPI 1 - Daily Sales
    // =====================================================

    val dailySales = salesDF
      .groupBy("orderDate")
      .agg(
        sum("netAmount").alias("totalSales"),
        count("orderId").alias("totalOrders")
      )

    dailySales.write
      .mode(ConfigLoader.outputMode)
      .parquet(
        s"${ConfigLoader.goldPath}/daily_sales"
      )

    // =====================================================
    // KPI 2 - Top Selling Products
    // =====================================================

    val topProducts = salesDF
      .groupBy("productId", "productName")
      .agg(
        sum("quantity").alias("totalQuantity"),
        sum("netAmount").alias("totalRevenue")
      )
      .orderBy(desc("totalRevenue"))

    topProducts.write
      .mode(ConfigLoader.outputMode)
      .parquet(
        s"${ConfigLoader.goldPath}/top_products"
      )

    // =====================================================
    // KPI 3 - Store Performance
    // =====================================================

    val storePerformance = salesDF
      .groupBy("storeId", "storeName")
      .agg(
        sum("netAmount").alias("totalRevenue"),
        count("orderId").alias("totalOrders")
      )
      .orderBy(desc("totalRevenue"))

    storePerformance.write
      .mode(ConfigLoader.outputMode)
      .parquet(
        s"${ConfigLoader.goldPath}/store_performance"
      )

    // =====================================================
    // KPI 4 - Customer Revenue
    // =====================================================

    val customerRevenue = salesDF
      .groupBy("customerId", "firstName", "lastName")
      .agg(
        sum("netAmount").alias("lifetimeRevenue"),
        count("orderId").alias("totalOrders")
      )
      .orderBy(desc("lifetimeRevenue"))

    customerRevenue.write
      .mode(ConfigLoader.outputMode)
      .parquet(
        s"${ConfigLoader.goldPath}/customer_revenue"
      )

    logger.info("Gold layer generated successfully.")

    logger.info(s"Daily Sales Records: ${dailySales.count()}")
    logger.info(s"Top Products Records: ${topProducts.count()}")
    logger.info(s"Store Performance Records: ${storePerformance.count()}")
    logger.info(s"Customer Revenue Records: ${customerRevenue.count()}")

    logger.info("========== Gold Pipeline Completed ==========")

  }

}