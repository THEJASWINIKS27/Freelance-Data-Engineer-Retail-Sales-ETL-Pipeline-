package com.Data.retail.utils

import org.apache.spark.sql.SparkSession

/**
 * Singleton SparkSession provider.
 *
 * Creates and manages a single SparkSession instance
 * for the entire application.
 */
object SparkSessionBuilder {

  @transient
  private lazy val sparkSession: SparkSession = {

    val builder = SparkSession
      .builder()
      .appName(ConfigLoader.sparkAppName)
      .master(ConfigLoader.sparkMaster)
      .config(
        "spark.sql.shuffle.partitions",
        ConfigLoader.shufflePartitions
      )
      .config(
        "spark.sql.autoBroadcastJoinThreshold",
        ConfigLoader.autoBroadcastJoinThreshold
      )
      .config(
        "spark.sql.adaptive.enabled",
        ConfigLoader.adaptiveExecution
      )
      .config(
        "spark.sql.warehouse.dir",
        ConfigLoader.hiveWarehouse
      )

    val spark =
      if (ConfigLoader.hiveEnabled)
        builder.enableHiveSupport().getOrCreate()
      else
        builder.getOrCreate()

    spark.sparkContext.setLogLevel(
      ConfigLoader.sparkLogLevel
    )

    spark
  }

  /**
   * Returns the singleton SparkSession.
   */
  def getSparkSession: SparkSession =
    sparkSession

  /**
   * Stops Spark gracefully.
   */
  def stopSparkSession(): Unit = {

    if (!sparkSession.sparkContext.isStopped) {

      sparkSession.stop()

    }

  }

}