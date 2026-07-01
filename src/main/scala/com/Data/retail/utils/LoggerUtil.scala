package com.Data.retail.utils

import org.apache.logging.log4j.{LogManager, Logger}

/**
 * Logger Utility
 *
 * Provides a centralized Log4j2 logger
 * for all application components.
 */
object LoggerUtil {

  /**
   * Returns a logger instance for the given class.
   *
   * Usage:
   * private val logger = LoggerUtil.getLogger(getClass)
   */
  def getLogger(clazz: Class[_]): Logger = {
    LogManager.getLogger(clazz)
  }

}