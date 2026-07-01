package com.Data.retail.schema

import org.apache.spark.sql.types._

/**
 * Explicit Spark schema for Product dataset.
 *
 * Defines the structure of product master data.
 */
object ProductSchema {

  val schema: StructType = StructType(

    Seq(

      StructField(
        "productId",
        LongType,
        nullable = false
      ),

      StructField(
        "productName",
        StringType,
        nullable = false
      ),

      StructField(
        "category",
        StringType,
        nullable = false
      ),

      StructField(
        "subCategory",
        StringType,
        nullable = true
      ),

      StructField(
        "brand",
        StringType,
        nullable = true
      ),

      StructField(
        "unitPrice",
        DoubleType,
        nullable = false
      ),

      StructField(
        "supplier",
        StringType,
        nullable = true
      ),

      StructField(
        "stockQuantity",
        IntegerType,
        nullable = false
      ),

      StructField(
        "reorderLevel",
        IntegerType,
        nullable = false
      ),

      StructField(
        "isActive",
        BooleanType,
        nullable = false
      )

    )

  )

}