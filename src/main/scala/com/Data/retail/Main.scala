package com.Data.retail

import com.Data.retail.ingestion._
import com.Data.retail.pipeline._
import com.Data.retail.utils.SparkSessionBuilder
import com.Data.retail.validation.Validation
import com.Data.retail.hive.HiveLoader

/**
 * Entry point of Retail Data Engineering Pipeline
 */
object Main {

  def main(args: Array[String]): Unit = {

    val spark = SparkSessionBuilder.getSparkSession

    try {

      // ---------------- INGESTION ----------------
      val customerIngestion = new CustomerIngestion()
      val productIngestion = new ProductIngestion()
      val storeIngestion = new StoreIngestion()
      val orderIngestion = new OrderIngestion()

      val validation = new Validation()

      // ---------------- BRONZE ----------------
      val bronze = new BronzePipeline(
        customerIngestion,
        productIngestion,
        storeIngestion,
        orderIngestion,
        validation
      )

      bronze.run(spark)

      // ---------------- SILVER ----------------
      val silver = new SilverPipeline()
      silver.run(spark)

      // ---------------- GOLD ----------------
      val gold = new GoldPipeline()
      gold.run(spark)

      // ---------------- HIVE ----------------
      val hive = new HiveLoader()
      hive.registerTables(spark)

      println("PIPELINE COMPLETED SUCCESSFULLY")

    } catch {

      case e: Exception =>
        println(s"PIPELINE FAILED: ${e.getMessage}")
        e.printStackTrace()

    } finally {

      spark.stop()
    }
  }
}