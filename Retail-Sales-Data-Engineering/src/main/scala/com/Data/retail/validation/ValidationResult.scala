package com.Data.retail.validation

/**
 * Stores validation statistics.
 */
case class ValidationResult(

    totalRecords: Long,

    duplicateRecordsRemoved: Long,

    nullRecordsRemoved: Long,

    invalidRecordsRemoved: Long,

    validRecords: Long

)