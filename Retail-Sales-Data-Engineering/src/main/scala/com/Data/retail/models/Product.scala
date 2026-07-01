package com.Data.retail.models

/**
 * Product Dimension
 *
 * Represents product master data used in the ETL pipeline.
 */
case class Product(

    productId: Long,

    productName: String,

    category: String,

    subCategory: String,

    brand: String,

    unitPrice: Double,

    supplier: String,

    stockQuantity: Int,

    reorderLevel: Int,

    isActive: Boolean

) {

  /**
   * Checks whether the product needs restocking.
   */
  def needsRestock: Boolean =
    stockQuantity <= reorderLevel

  /**
   * Checks whether the product is available for sale.
   */
  def isAvailable: Boolean =
    isActive && stockQuantity > 0

  /**
   * Returns a display name.
   */
  def displayName: String =
    s"$brand $productName"

}