package com.Data.retail.schema

import org.apache.spark.sql.types._

/**
 * Explicit Spark schema for Order dataset.
 *
 * Defines the structure of retail sales transactions.
 */
object OrderSchema {

  val schema: StructType = StructType(

    Seq(

      StructField(
        "orderId",
        LongType,
        nullable = false
      ),

      StructField(
        "customerId",
        LongType,
        nullable = false
      ),

      StructField(
        "productId",
        LongType,
        nullable = false
      ),

      StructField(
        "storeId",
        LongType,
        nullable = false
      ),

      StructField(
        "orderDate",
        StringType,
        nullable = false
      ),

      StructField(
        "quantity",
        IntegerType,
        nullable = false
      ),

      StructField(
        "unitPrice",
        DoubleType,
        nullable = false
      ),

      StructField(
        "discountPercent",
        DoubleType,
        nullable = false
      ),

      StructField(
        "taxPercent",
        DoubleType,
        nullable = false
      ),

      StructField(
        "paymentMethod",
        StringType,
        nullable = false
      ),

      StructField(
        "orderStatus",
        StringType,
        nullable = false
      )

    )

  )

}