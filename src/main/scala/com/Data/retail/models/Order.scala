package com.Data.retail.models

import java.math.RoundingMode

/**
 * Order Fact Model
 *
 * Represents a retail sales transaction.
 * This is the primary fact entity used throughout the ETL pipeline.
 */
case class Order(

    orderId: Long,

    customerId: Long,

    productId: Long,

    storeId: Long,

    orderDate: String,

    quantity: Int,

    unitPrice: Double,

    discountPercent: Double,

    taxPercent: Double,

    paymentMethod: String,

    orderStatus: String

) {

  /**
   * Total amount before discount and tax.
   */
  def subtotal: Double =
    quantity * unitPrice

  /**
   * Discount amount.
   */
  def discountAmount: Double =
    subtotal * (discountPercent / 100)

  /**
   * Amount after discount.
   */
  def taxableAmount: Double =
    subtotal - discountAmount

  /**
   * Tax amount.
   */
  def taxAmount: Double =
    taxableAmount * (taxPercent / 100)

  /**
   * Final payable amount.
   */
  def totalAmount: Double =
    BigDecimal(taxableAmount + taxAmount)
      .setScale(2, RoundingMode.HALF_UP)
      .toDouble

  /**
   * Checks if the order is delivered.
   */
  def isDelivered: Boolean =
    orderStatus.equalsIgnoreCase("Delivered")

  /**
   * Checks if the order is cancelled.
   */
  def isCancelled: Boolean =
    orderStatus.equalsIgnoreCase("Cancelled")

}