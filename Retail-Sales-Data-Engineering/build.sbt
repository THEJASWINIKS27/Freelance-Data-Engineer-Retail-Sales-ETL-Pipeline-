name := "Retail-Sales-Data-Engineering"

version := "1.0.0"

scalaVersion := "2.12.18"

val sparkVersion = "3.5.1"

libraryDependencies ++= Seq(

  // Spark
  "org.apache.spark" %% "spark-core" % sparkVersion,
  "org.apache.spark" %% "spark-sql" % sparkVersion,
  "org.apache.spark" %% "spark-hive" % sparkVersion,

  // Typesafe Config
  "com.typesafe" % "config" % "1.4.3",

  // Logging
  "org.apache.logging.log4j" % "log4j-api" % "2.23.1",
  "org.apache.logging.log4j" % "log4j-core" % "2.23.1",

  // Testing
  "org.scalatest" %% "scalatest" % "3.2.18" % Test
)

Compile / run / mainClass := Some(
  "com.Data.retail.driver.Main"
)

fork := true

Test / parallelExecution := false

ThisBuild / organization := "com.Data"

ThisBuild / versionScheme := Some("semver-spec")