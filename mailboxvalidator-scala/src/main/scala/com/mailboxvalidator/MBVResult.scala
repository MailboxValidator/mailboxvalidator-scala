package com.mailboxvalidator

case class MBVResult(
                      var emailAddress: String = "",
                      var baseEmailAddress: String = "",
                      var domain: String = "",
                      var isFree: String = "",
                      var isSyntax: String = "",
                      var isDomain: String = "",
                      var isSMTP: String = "",
                      var isVerified: String = "",
                      var isServerDown: String = "",
                      var isGreylisted: String = "",
                      var isDisposable: String = "",
                      var isSuppressed: String = "",
                      var isRole: String = "",
                      var isHighRisk: String = "",
                      var isCatchall: String = "",
                      var isDMARCEnforced: String = "",
                      var isStrictSPF: String = "",
                      var websiteExist: String = "",
                      var mailboxValidatorScore: Float = 0.0f,
                      var timeTaken: Float = 0.0f,
                      var status: String = "",
                      var creditsAvailable: Int = 0,
                      var errorCode: String = "",
                      var errorMessage: String = "",
                      val version: String = "2.0.0"
                    )
