ThisBuild / version := "2.0.0"

ThisBuild / scalaVersion := "3.3.6"

lazy val root = (project in file("."))
  .settings(
    name := "mailboxvalidator-scala"
  )
