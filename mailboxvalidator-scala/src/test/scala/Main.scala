import com.mailboxvalidator._

object Main {
  def main(args: Array[String]): Unit = {
    try {
      val mbv = new SingleValidation("PASTE_YOUR_API_KEY_HERE")

      val rec = mbv.validateEmail("example@example.com")
      if (rec.errorMessage == "") {
        System.out.println("email_address: " + rec.emailAddress)
        System.out.println("domain: " + rec.domain)
        System.out.println("is_free: " + rec.isFree)
        System.out.println("is_syntax: " + rec.isSyntax)
        System.out.println("is_domain: " + rec.isDomain)
        System.out.println("is_smtp: " + rec.isSMTP)
        System.out.println("is_verified: " + rec.isVerified)
        System.out.println("is_server_down: " + rec.isServerDown)
        System.out.println("is_greylisted: " + rec.isGreylisted)
        System.out.println("is_disposable: " + rec.isDisposable)
        System.out.println("is_suppressed: " + rec.isSuppressed)
        System.out.println("is_role: " + rec.isRole)
        System.out.println("is_high_risk: " + rec.isHighRisk)
        System.out.println("is_catchall: " + rec.isCatchall)
        System.out.println("mailboxvalidator_score: " + rec.mailboxValidatorScore)
        System.out.println("time_taken: " + rec.timeTaken)
        System.out.println("status: " + rec.status)
        System.out.println("credits_available: " + rec.creditsAvailable)
      }
      else {
        System.out.println("error_code: " + rec.errorCode)
        System.out.println("error_message: " + rec.errorMessage)
      }
      System.out.println("version: " + rec.version)
      val rec2 = mbv.disposableEmail("example@example.com")
      if (rec2.errorMessage == "") {
        System.out.println("email_address: " + rec2.emailAddress)
        System.out.println("is_disposable: " + rec2.isDisposable)
        System.out.println("credits_available: " + rec2.creditsAvailable)
      }
      else {
        System.out.println("error_code: " + rec2.errorCode)
        System.out.println("error_message: " + rec2.errorMessage)
      }
      System.out.println("version: " + rec2.version)
      val rec3 = mbv.freeEmail("example@example.com")
      if (rec3.errorMessage == "") {
        System.out.println("email_address: " + rec3.emailAddress)
        System.out.println("is_free: " + rec3.isFree)
        System.out.println("credits_available: " + rec3.creditsAvailable)
      }
      else {
        System.out.println("error_code: " + rec3.errorCode)
        System.out.println("error_message: " + rec3.errorMessage)
      }
      System.out.println("version: " + rec3.version)
    } catch {
      case e: Exception =>
        e.printStackTrace(System.out)
    }
  }
}

class Main {
}