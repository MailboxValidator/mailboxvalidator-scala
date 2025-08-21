package com.mailboxvalidator

import java.net.URLEncoder
import java.util
import java.util.regex.Pattern
import java.util.regex.Matcher
import scala.jdk.CollectionConverters._
import java.io.BufferedReader
import java.io.IOException
import java.net.MalformedURLException
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

private object SingleValidation {
  private final val apiUrl = "https://api.mailboxvalidator.com/v2/validation/single"
  private final val apiUrl2 = "https://api.mailboxvalidator.com/v2/email/disposable"
  private final val apiUrl3 = "https://api.mailboxvalidator.com/v2/email/free"
  private final val jsonPattern = Pattern.compile("\"([^\"]+)\":(\"[^\"]+\"|[0-9.]+|null|true|false)", Pattern.CASE_INSENSITIVE)
}

class SingleValidation(apiKey: String) {
  private val key = apiKey

  /**
   * This function to validate an email address using the MailboxValidator API
   *
   * @param emailAddress The email address to validate.
   * @return MailboxValidator API results
   * @throws IOException If API call fails.
   */
  @throws[IOException]
  def validateEmail(emailAddress: String): MBVResult = {
    val record = MBVResult(emailAddress)
    try {
      val data = new util.Hashtable[String, String]
      data.put("format", "json")
      data.put("email", emailAddress)
      data.put("key", key)
      // build query string
      val dataStr = data.entrySet().asScala
        .map(entry => entry.getKey + "=" + URLEncoder.encode(entry.getValue, "UTF-8"))
        .mkString("&")
      val url = new URL(SingleValidation.apiUrl + "?" + dataStr)
      val conn = url.openConnection.asInstanceOf[HttpURLConnection]
      conn.setRequestMethod("GET")
      conn.setRequestProperty("Accept", "application/json")
      if ((conn.getResponseCode != 200) && (conn.getResponseCode != 400) && (conn.getResponseCode != 401)) throw new RuntimeException("Error connecting to API.")
      var output: String = null
      var br: BufferedReader = null
      var m: Matcher = null
      val keyMatches = new util.ArrayList[String]
      val valMatches = new util.ArrayList[String]
      if ((conn.getResponseCode == 400) || (conn.getResponseCode == 401)) br = new BufferedReader(new InputStreamReader(conn.getErrorStream))
      else br = new BufferedReader(new InputStreamReader(conn.getInputStream))
      val output2 = Iterator.continually(br.readLine())
        .takeWhile(_ != null)
        .mkString
      conn.disconnect()
      m = SingleValidation.jsonPattern.matcher(output2)
      while (m.find) {
        keyMatches.add(m.group(1))
        valMatches.add(m.group(2))
      }
      var x = 0
      val max = keyMatches.size
      var v1 = ""
      var v2 = ""
      x = 0
      while (x < max) {
        v1 = keyMatches.get(x)
        v2 = valMatches.get(x)
        v2 = v2.replaceAll("^\"", "")
        v2 = v2.replaceAll("\"$", "")
        v1 match {
          case "email_address" =>
            record.emailAddress = v2
          case "base_email_address" =>
            record.baseEmailAddress = v2
          case "domain" =>
            record.domain = v2
          case "is_free" =>
            record.isFree = v2
          case "is_syntax" =>
            record.isSyntax = v2
          case "is_domain" =>
            record.isDomain = v2
          case "is_smtp" =>
            record.isSMTP = v2
          case "is_verified" =>
            record.isVerified = v2
          case "is_server_down" =>
            record.isServerDown = v2
          case "is_greylisted" =>
            record.isGreylisted = v2
          case "is_disposable" =>
            record.isDisposable = v2
          case "is_suppressed" =>
            record.isSuppressed = v2
          case "is_role" =>
            record.isRole = v2
          case "is_high_risk" =>
            record.isHighRisk = v2
          case "is_catchall" =>
            record.isCatchall = v2
          case "is_dmarc_enforced" =>
            record.isDMARCEnforced = v2
          case "is_strict_spf" =>
            record.isStrictSPF = v2
          case "website_exist" =>
            record.websiteExist = v2
          case "mailboxvalidator_score" =>
            record.mailboxValidatorScore = if (v2.nonEmpty) v2.toFloat
            else 0.0.toFloat
          case "time_taken" =>
            record.timeTaken = v2.toFloat
          case "status" =>
            record.status = v2
          case "credits_available" =>
            record.creditsAvailable = if (v2.nonEmpty) v2.toInt
            else 0
          case "error_code" =>
            record.errorCode = v2
          case "error_message" =>
            record.errorMessage = v2
          case _ =>
        }
        x += 1
      }
      record
    } catch {
      case ex: MalformedURLException =>
        throw ex
      case ex: IOException =>
        throw ex
    } finally {
    }
  }

  /**
   * This function to check if an email address is from a disposable email provider
   *
   * @param emailAddress The email address to check.
   * @return MailboxValidator API results
   * @throws IOException If API call fails.
   */
  @throws[IOException]
  def disposableEmail(emailAddress: String): MBVResult = {
    val record = MBVResult(emailAddress)
    try {
      val data = new util.Hashtable[String, String]
      data.put("format", "json")
      data.put("email", emailAddress)
      data.put("key", key)
      // build query string
      val dataStr = data.entrySet().asScala
        .map(entry => entry.getKey + "=" + URLEncoder.encode(entry.getValue, "UTF-8"))
        .mkString("&")
      val url = new URL(SingleValidation.apiUrl2 + "?" + dataStr)
      val conn = url.openConnection.asInstanceOf[HttpURLConnection]
      conn.setRequestMethod("GET")
      conn.setRequestProperty("Accept", "application/json")
      if ((conn.getResponseCode != 200) && (conn.getResponseCode != 400) && (conn.getResponseCode != 401)) throw new RuntimeException("Error connecting to API.")
      var output: String = null
      var br: BufferedReader = null
      var m: Matcher = null
      val keyMatches = new util.ArrayList[String]
      val valMatches = new util.ArrayList[String]
      if ((conn.getResponseCode == 400) || (conn.getResponseCode == 401)) br = new BufferedReader(new InputStreamReader(conn.getErrorStream))
      else br = new BufferedReader(new InputStreamReader(conn.getInputStream))
      val output2 = Iterator.continually(br.readLine())
        .takeWhile(_ != null)
        .mkString
      conn.disconnect()
      m = SingleValidation.jsonPattern.matcher(output2)
      while (m.find) {
        keyMatches.add(m.group(1))
        valMatches.add(m.group(2))
      }
      var x = 0
      val max = keyMatches.size
      var v1 = ""
      var v2 = ""
      x = 0
      while (x < max) {
        v1 = keyMatches.get(x)
        v2 = valMatches.get(x)
        v2 = v2.replaceAll("^\"", "")
        v2 = v2.replaceAll("\"$", "")
        v1 match {
          case "email_address" =>
            record.emailAddress = v2
          case "is_disposable" =>
            record.isDisposable = v2
          case "credits_available" =>
            record.creditsAvailable = if (v2.nonEmpty) v2.toInt
            else 0
          case "error_code" =>
            record.errorCode = v2
          case "error_message" =>
            record.errorMessage = v2
          case _ =>
        }
        x += 1
      }
      record
    } catch {
      case ex: MalformedURLException =>
        throw ex
      case ex: IOException =>
        throw ex
    } finally {
    }
  }

  /**
   * This function to check if an email address is from a free email provider
   *
   * @param emailAddress The email address to check.
   * @return MailboxValidator API results
   * @throws IOException If API call fails.
   */
  @throws[IOException]
  def freeEmail(emailAddress: String): MBVResult = {
    val record = MBVResult(emailAddress)
    try {
      val data = new util.Hashtable[String, String]
      data.put("format", "json")
      data.put("email", emailAddress)
      data.put("key", key)
      // build query string
      val dataStr = data.entrySet().asScala
        .map(entry => entry.getKey + "=" + URLEncoder.encode(entry.getValue, "UTF-8"))
        .mkString("&")
      val url = new URL(SingleValidation.apiUrl3 + "?" + dataStr)
      val conn = url.openConnection.asInstanceOf[HttpURLConnection]
      conn.setRequestMethod("GET")
      conn.setRequestProperty("Accept", "application/json")
      if ((conn.getResponseCode != 200) && (conn.getResponseCode != 400) && (conn.getResponseCode != 401)) throw new RuntimeException("Error connecting to API.")
      var output: String = null
      var br: BufferedReader = null
      var m: Matcher = null
      val keyMatches = new util.ArrayList[String]
      val valMatches = new util.ArrayList[String]
      if ((conn.getResponseCode == 400) || (conn.getResponseCode == 401)) br = new BufferedReader(new InputStreamReader(conn.getErrorStream))
      else br = new BufferedReader(new InputStreamReader(conn.getInputStream))
      val output2 = Iterator.continually(br.readLine())
        .takeWhile(_ != null)
        .mkString
      conn.disconnect()
      m = SingleValidation.jsonPattern.matcher(output2)
      while (m.find) {
        keyMatches.add(m.group(1))
        valMatches.add(m.group(2))
      }
      var x = 0
      val max = keyMatches.size
      var v1 = ""
      var v2 = ""
      x = 0
      while (x < max) {
        v1 = keyMatches.get(x)
        v2 = valMatches.get(x)
        v2 = v2.replaceAll("^\"", "")
        v2 = v2.replaceAll("\"$", "")
        v1 match {
          case "email_address" =>
            record.emailAddress = v2
          case "is_free" =>
            record.isFree = v2
          case "credits_available" =>
            record.creditsAvailable = if (v2.nonEmpty) v2.toInt
            else 0
          case "error_code" =>
            record.errorCode = v2
          case "error_message" =>
            record.errorMessage = v2
          case _ =>
        }
        x += 1
      }
      record
    } catch {
      case ex: MalformedURLException =>
        throw ex
      case ex: IOException =>
        throw ex
    } finally {
    }
  }
}