package com.Data.retail.ingestion

import com.Data.retail.schema.CustomerSchema
import com.Data.retail.utils.ConfigLoader
import org.apache.spark.sql.{DataFrame, SparkSession}

/**
 * Customer data ingestion.
 *
 * Reads customer master data using
 * an explicit Spark schema.
 */
class CustomerIngestion extends BaseIngestion {

  /**
   * Loads the customer dataset.
   *
   * @param spark SparkSession
   * @return Customer DataFrame
   */
  def load(spark: SparkSession): DataFrame = {

    logger.info("Starting customer data ingestion.")

    val customerDF = readCsv(
      spark = spark,
      path = ConfigLoader.customerInputPath,
      schema = CustomerSchema.schema
    )

    logger.info("Customer data ingestion completed successfully.")

    customerDF

  }

}