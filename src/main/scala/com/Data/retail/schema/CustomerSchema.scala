package com.Data.retail.schema

import org.apache.spark.sql.types._

/**
 * Explicit Spark schema for Customer dataset.
 *
 * Using explicit schemas improves:
 * - Performance
 * - Data consistency
 * - Schema validation
 * - Production reliability
 */
object CustomerSchema {

  val schema: StructType = StructType(

    Seq(

      StructField(
        "customerId",
        LongType,
        nullable = false
      ),

      StructField(
        "firstName",
        StringType,
        nullable = false
      ),

      StructField(
        "lastName",
        StringType,
        nullable = false
      ),

      StructField(
        "gender",
        StringType,
        nullable = true
      ),

      StructField(
        "email",
        StringType,
        nullable = true
      ),

      StructField(
        "phone",
        StringType,
        nullable = true
      ),

      StructField(
        "city",
        StringType,
        nullable = true
      ),

      StructField(
        "state",
        StringType,
        nullable = true
      ),

      StructField(
        "country",
        StringType,
        nullable = true
      ),

      StructField(
        "postalCode",
        StringType,
        nullable = true
      ),

      StructField(
        "registrationDate",
        StringType,
        nullable = true
      ),

      StructField(
        "loyaltyPoints",
        IntegerType,
        nullable = true
      ),

      StructField(
        "isActive",
        BooleanType,
        nullable = true
      )

    )

  )

}