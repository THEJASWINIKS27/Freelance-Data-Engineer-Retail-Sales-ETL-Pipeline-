package com.Data.retail.schema

import org.apache.spark.sql.types._

/**
 * Explicit Spark schema for Store dataset.
 *
 * Defines the structure of retail store master data.
 */
object StoreSchema {

  val schema: StructType = StructType(

    Seq(

      StructField(
        "storeId",
        LongType,
        nullable = false
      ),

      StructField(
        "storeName",
        StringType,
        nullable = false
      ),

      StructField(
        "city",
        StringType,
        nullable = false
      ),

      StructField(
        "state",
        StringType,
        nullable = false
      ),

      StructField(
        "region",
        StringType,
        nullable = false
      ),

      StructField(
        "country",
        StringType,
        nullable = false
      ),

      StructField(
        "managerName",
        StringType,
        nullable = true
      ),

      StructField(
        "contactNumber",
        StringType,
        nullable = true
      ),

      StructField(
        "openingDate",
        StringType,
        nullable = true
      ),

      StructField(
        "isActive",
        BooleanType,
        nullable = false
      )

    )

  )

}