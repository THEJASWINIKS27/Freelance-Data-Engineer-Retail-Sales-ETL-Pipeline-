package com.Data.retail.models

/**
 * Store Dimension
 *
 * Represents a retail store where customer orders are fulfilled.
 */
case class Store(

    storeId: Long,

    storeName: String,

    city: String,

    state: String,

    region: String,

    country: String,

    managerName: String,

    contactNumber: String,

    openingDate: String,

    isActive: Boolean

) {

  /**
   * Returns the complete store address.
   */
  def fullAddress: String =
    s"$storeName, $city, $state, $country"

  /**
   * Checks whether the store is operational.
   */
  def isOperational: Boolean =
    isActive

  /**
   * Returns the store location.
   */
  def location: String =
    s"$city, $state"

}