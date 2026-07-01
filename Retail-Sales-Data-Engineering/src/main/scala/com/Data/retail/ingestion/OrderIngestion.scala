package com.Data.retail.ingestion

import com.Data.retail.schema.OrderSchema
import com.Data.retail.utils.ConfigLoader
import org.apache.spark.sql.{DataFrame, SparkSession}

/**
 * Order data ingestion.
 *
 * Reads the retail sales transactions
 * using an explicit Spark schema.
 */
class OrderIngestion extends BaseIngestion {

  /**
   * Loads the order dataset.
   *
   * @param spark SparkSession
   * @return Order DataFrame
   */
  def load(spark: SparkSession): DataFrame = {

    logger.info("Starting order data ingestion.")

    val orderDF = readCsv(
      spark = spark,
      path = ConfigLoader.orderInputPath,
      schema = OrderSchema.schema
    )

    val recordCount = orderDF.count()

    if (recordCount == 0) {

      logger.error("Orders dataset is empty.")

      throw new IllegalStateException(
        "Orders dataset contains no records."
      )

    }

    logger.info(s"Successfully loaded $recordCount orders.")

    logger.info(
      s"Order dataset contains ${orderDF.columns.length} columns."
    )

    logger.info("Order data ingestion completed successfully.")

    orderDF

  }

}