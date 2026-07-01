package com.Data.retail.models

/**
 * Customer Dimension
 *
 * Represents customer master data used in the ETL pipeline.
 */
case class Customer(

    customerId: Long,

    firstName: String,

    lastName: String,

    gender: String,

    email: String,

    phone: String,

    city: String,

    state: String,

    country: String,

    postalCode: String,

    registrationDate: String,

    loyaltyPoints: Int,

    isActive: Boolean

) {

  /**
   * Returns customer's full name.
   */
  def fullName: String =
    s"$firstName $lastName"

  /**
   * Checks whether the customer has a valid email.
   */
  def hasValidEmail: Boolean =
    email != null &&
    email.trim.nonEmpty &&
    email.contains("@")

  /**
   * Returns true if the customer is eligible for premium membership.
   */
  def isPremiumCustomer: Boolean =
    loyaltyPoints >= 5000

}