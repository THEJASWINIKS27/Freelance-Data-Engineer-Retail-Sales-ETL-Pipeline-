package com.Data.retail.utils

import com.typesafe.config.{Config, ConfigFactory}

/**
 * Centralized configuration loader.
 *
 * All configuration values used in the application
 * should be accessed through this object.
 */
object ConfigLoader {

  /**
   * Load application.conf once.
   */
  private val config: Config = ConfigFactory.load()

  // ==========================================================
  // Application
  // ==========================================================

  val applicationName: String =
    config.getString("application.name")

  val applicationVersion: String =
    config.getString("application.version")

  // ==========================================================
  // Spark
  // ==========================================================

  val sparkAppName: String =
    config.getString("spark.appName")

  val sparkMaster: String =
    config.getString("spark.master")

  val sparkLogLevel: String =
    config.getString("spark.logLevel")

  val shufflePartitions: Int =
    config.getInt("spark.sql.shufflePartitions")

  val autoBroadcastJoinThreshold: Long =
    config.getLong("spark.sql.autoBroadcastJoinThreshold")

  val adaptiveExecution: Boolean =
    config.getBoolean("spark.sql.adaptiveExecution")

  // ==========================================================
  // Input Paths
  // ==========================================================

  val customerInputPath: String =
    config.getString("paths.input.customers")

  val productInputPath: String =
    config.getString("paths.input.products")

  val orderInputPath: String =
    config.getString("paths.input.orders")

  val storeInputPath: String =
    config.getString("paths.input.stores")

  // ==========================================================
  // Output Paths
  // ==========================================================

  val bronzePath: String =
    config.getString("paths.output.bronze")

  val silverPath: String =
    config.getString("paths.output.silver")

  val goldPath: String =
    config.getString("paths.output.gold")

  // ==========================================================
  // Hive
  // ==========================================================

  val hiveEnabled: Boolean =
    config.getBoolean("hive.enable")

  val hiveWarehouse: String =
    config.getString("hive.warehouse")

  val hiveDatabase: String =
    config.getString("hive.database")

  // ==========================================================
  // Validation
  // ==========================================================

  val removeDuplicates: Boolean =
    config.getBoolean("validation.removeDuplicates")

  val allowNullEmails: Boolean =
    config.getBoolean("validation.allowNullEmails")

  val allowNegativeQuantity: Boolean =
    config.getBoolean("validation.allowNegativeQuantity")

  val allowNegativePrice: Boolean =
    config.getBoolean("validation.allowNegativePrice")

  val allowFutureOrderDate: Boolean =
    config.getBoolean("validation.allowFutureOrderDate")

  // ==========================================================
  // Output Configuration
  // ==========================================================

  val outputFormat: String =
    config.getString("output.format")

  val outputMode: String =
    config.getString("output.mode")

  val compression: String =
    config.getString("output.compression")

  // ==========================================================
  // Performance
  // ==========================================================

  val repartitionEnabled: Boolean =
    config.getBoolean("performance.repartition")

  val repartitionCount: Int =
    config.getInt("performance.repartitionCount")

  val cacheDataFrames: Boolean =
    config.getBoolean("performance.cacheDataFrames")

}