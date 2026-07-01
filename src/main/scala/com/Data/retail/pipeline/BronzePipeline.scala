package com.Data.retail.pipeline

import com.Data.retail.ingestion._
import com.Data.retail.utils.{ConfigLoader, LoggerUtil}
import com.Data.retail.validation.Validation
import org.apache.spark.sql.SparkSession

/**
 * Bronze Layer Pipeline
 *
 * Responsibilities:
 * - Read source CSV files
 * - Perform basic validation
 * - Write validated data as Parquet
 */
class BronzePipeline(
    customerIngestion: CustomerIngestion,
    productIngestion: ProductIngestion,
    storeIngestion: StoreIngestion,
    orderIngestion: OrderIngestion,
    validation: Validation
) {

  private val logger = LoggerUtil.getLogger(getClass)

  def run(spark: SparkSession): Unit = {

    logger.info("========== Bronze Pipeline Started ==========")

    // ------------------------------------------------
    // Customers
    // ------------------------------------------------

    val customerDF =
      customerIngestion.load(spark)

    val (validatedCustomers, customerStats) =
      validation.validate(
        customerDF,
        requiredColumns = Seq(
          "customerId",
          "firstName",
          "lastName"
        ),
        numericColumns = Seq("loyaltyPoints")
      )

    validatedCustomers.write
      .mode(ConfigLoader.outputMode)
      .parquet(
        s"${ConfigLoader.bronzePath}/customers"
      )

    logger.info(customerStats.toString)

    // ------------------------------------------------
    // Products
    // ------------------------------------------------

    val productDF =
      productIngestion.load(spark)

    val (validatedProducts, productStats) =
      validation.validate(
        productDF,
        requiredColumns = Seq(
          "productId",
          "productName",
          "unitPrice"
        ),
        numericColumns = Seq(
          "unitPrice",
          "stockQuantity"
        )
      )

    validatedProducts.write
      .mode(ConfigLoader.outputMode)
      .parquet(
        s"${ConfigLoader.bronzePath}/products"
      )

    logger.info(productStats.toString)

    // ------------------------------------------------
    // Stores
    // ------------------------------------------------

    val storeDF =
      storeIngestion.load(spark)

    val (validatedStores, storeStats) =
      validation.validate(
        storeDF,
        requiredColumns = Seq(
          "storeId",
          "storeName"
        ),
        numericColumns = Seq()
      )

    validatedStores.write
      .mode(ConfigLoader.outputMode)
      .parquet(
        s"${ConfigLoader.bronzePath}/stores"
      )

    logger.info(storeStats.toString)

    // ------------------------------------------------
    // Orders
    // ------------------------------------------------

    val orderDF =
      orderIngestion.load(spark)

    val (validatedOrders, orderStats) =
      validation.validate(
        orderDF,
        requiredColumns = Seq(
          "orderId",
          "customerId",
          "productId",
          "storeId"
        ),
        numericColumns = Seq(
          "quantity",
          "unitPrice",
          "discountPercent",
          "taxPercent"
        )
      )

    validatedOrders.write
      .mode(ConfigLoader.outputMode)
      .parquet(
        s"${ConfigLoader.bronzePath}/orders"
      )

    logger.info(orderStats.toString)

    logger.info("========== Bronze Pipeline Completed ==========")

  }

}