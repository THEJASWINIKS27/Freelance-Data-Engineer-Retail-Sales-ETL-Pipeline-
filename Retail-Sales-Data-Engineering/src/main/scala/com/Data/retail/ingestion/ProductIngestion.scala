package com.Data.retail.ingestion

import com.Data.retail.schema.ProductSchema
import com.Data.retail.utils.ConfigLoader
import org.apache.spark.sql.{DataFrame, SparkSession}

/**
 * Product data ingestion.
 *
 * Reads product master data using
 * an explicit Spark schema.
 */
class ProductIngestion extends BaseIngestion {

  /**
   * Loads the product dataset.
   *
   * @param spark SparkSession
   * @return Product DataFrame
   */
  def load(spark: SparkSession): DataFrame = {

    logger.info("Starting product data ingestion.")

    val productDF = readCsv(
      spark = spark,
      path = ConfigLoader.productInputPath,
      schema = ProductSchema.schema
    )

    logger.info("Product data ingestion completed successfully.")

    productDF

  }

}