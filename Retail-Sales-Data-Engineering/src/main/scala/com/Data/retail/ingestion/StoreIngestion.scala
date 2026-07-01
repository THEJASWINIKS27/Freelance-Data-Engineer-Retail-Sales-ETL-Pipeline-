package com.Data.retail.ingestion

import com.Data.retail.schema.StoreSchema
import com.Data.retail.utils.ConfigLoader
import org.apache.spark.sql.{DataFrame, SparkSession}

/**
 * Store data ingestion.
 *
 * Reads store master data using
 * an explicit Spark schema.
 */
class StoreIngestion extends BaseIngestion {

  /**
   * Loads the store dataset.
   *
   * @param spark SparkSession
   * @return Store DataFrame
   */
  def load(spark: SparkSession): DataFrame = {

    logger.info("Starting store data ingestion.")

    val storeDF = readCsv(
      spark = spark,
      path = ConfigLoader.storeInputPath,
      schema = StoreSchema.schema
    )

    logger.info("Store data ingestion completed successfully.")

    storeDF

  }

}