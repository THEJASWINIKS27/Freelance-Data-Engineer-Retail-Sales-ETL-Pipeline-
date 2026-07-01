# Retail Sales Data Engineering Pipeline

[Apache Spark](https://img.shields.io/badge/Apache%20Spark-3.5.1-orange)
[Scala](https://img.shields.io/badge/Scala-2.12-red)
[Hive](https://img.shields.io/badge/Hive-Enabled-blue)
[SBT](https://img.shields.io/badge/Build-SBT-green)
[License](https://img.shields.io/badge/License-MIT-lightgrey)


# Overview

Retail organizations receive thousands of sales transactions every day from multiple stores.

These datasets often contain:

- Duplicate records
- Missing values
- Invalid customer IDs
- Incorrect product information
- Incorrect order dates
- Inconsistent data formats

This project demonstrates a **production-style ETL pipeline** developed using **Apache Spark**, **Scala**, **Hive**, and **Spark SQL** to automate the complete data engineering workflow.

The pipeline ingests raw retail datasets, validates data quality, transforms the records, generates business-ready datasets, and stores the results for analytical reporting.


# Business Problem

The retail company receives daily CSV files from multiple stores.

The existing process is manual and suffers from:

- Slow processing
- Data duplication
- Invalid records
- Missing customer information
- Incorrect pricing
- Poor reporting

The objective is to automate the complete ETL pipeline while ensuring scalability, reliability, and high data quality.


# Solution Architecture


                    CSV Files
                        │
                        ▼
                 Data Ingestion
                        │
                        ▼
              Data Validation Layer
                        │
                        ▼
                  Bronze Layer
                        │
                        ▼
              Data Cleansing Layer
                        │
                        ▼
                  Silver Layer
                        │
                        ▼
            Business Transformations
                        │
                        ▼
                   Gold Layer
                        │
                        ▼
                 Hive Data Warehouse
                        │
                        ▼
                  Business Reports
```

---

# Technology Stack

| Technology    |           Purpose           |
|---------------|-----------------------------|
| Apache Spark  | Distributed Data Processing |
| Scala         | ETL Development             |
| Spark SQL     | Data Transformation         |
| Apache Hive   | Data Warehouse              |
| SBT           | Build Tool                  |
| Log4j2        | Logging                     |
| Git           | Version Control             |
| GitHub        | Source Code Hosting         |



# Project Structure
Retail-Sales-Data-Engineering

│
├── build.sbt
├── README.md
├── .gitignore
│
├── dataset/
│
├── docs/
│
├── src/
│
│── main/
│   │
│   ├── resources/
│   │      application.conf
│   │      log4j2.xml
│   │
│   └── scala/
│       └── com/
│           └── Data/
│               └── retail/
│                   ├── config/
│                   ├── models/
│                   ├── utils/
│                   ├── ingestion/
│                   ├── validation/
│                   ├── bronze/
│                   ├── silver/
│                   ├── gold/
│                   ├── hive/
│                   └── driver/
│
└── test/


# Medallion Architecture

## Bronze Layer

- Raw data ingestion
- Schema validation
- Initial quality checks



## Silver Layer

- Remove duplicates
- Handle null values
- Standardize formats
- Apply business rules


## Gold Layer

Generate business-ready datasets.

Examples:

- Sales Summary
- Monthly Revenue
- Store Performance
- Customer Spending
- Product Revenue
- Top Selling Products
- Top Customers



# Spark Features Used

- Spark SQL
- DataFrames
- Dataset API
- Window Functions
- Broadcast Join
- Repartition
- Cache
- Persist
- Aggregations
- Partitioned Output


# Hive Tables

The pipeline creates the following tables.

- customer_dim
- product_dim
- store_dim
- sales_fact


# Performance Optimizations

- Broadcast Join
- Column Pruning
- Predicate Pushdown
- Cache
- Persist
- Repartition
- Snappy Compression


# Sample Analytics

The pipeline produces reports such as:

- Daily Revenue
- Monthly Revenue
- Region-wise Sales
- Top 10 Products
- Top Customers
- Average Order Value
- Sales by Category


# Logging

The application uses Log4j2.

Log Levels

- INFO
- WARN
- ERROR

# Future Improvements

- Delta Lake
- Kafka Streaming
- Apache Airflow
- AWS S3
- Docker
- Kubernetes


# How to Run

Clone the repository.

bash
git clone https://github.com/<your-github-username>/Retail-Sales-Data-Engineering.git


Move into the project.

bash
cd Retail-Sales-Data-Engineering


Compile the project.

bash
sbt compile


Run the application.

bash
sbt run


# Author

**Thejaswini K S**

Computer Science Engineer

Data Engineer

Apache Spark | Scala | Hive | SQL | Python


# License

MIT License