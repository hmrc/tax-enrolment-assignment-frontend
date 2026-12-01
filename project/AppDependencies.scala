import sbt._

object AppDependencies {

  val bootstrapVersion = "10.9.0"
  val hmrcMongoVersion = "2.14.0"
  val playVersion = "play-30"

  val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% s"bootstrap-frontend-$playVersion"  % bootstrapVersion,
    "uk.gov.hmrc"       %% s"play-frontend-hmrc-$playVersion"  % "13.18.0",
    "org.typelevel"     %% "cats-core"                         % "2.13.0",
    "uk.gov.hmrc"       %% s"domain-$playVersion"              % "13.0.0",
    "uk.gov.hmrc.mongo" %% s"hmrc-mongo-$playVersion"          % hmrcMongoVersion,
    "uk.gov.hmrc"   %% s"crypto-json-$playVersion"                  % "8.4.0"
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% s"bootstrap-test-$playVersion"  % bootstrapVersion,
    "org.scalatestplus" %% "mockito-5-23" % "3.2.20.0",
    "uk.gov.hmrc"       %% s"domain-test-$playVersion"              % "13.0.0",
    "org.jsoup"          % "jsoup"                         % "1.24.1",
    "uk.gov.hmrc.mongo" %% s"hmrc-mongo-test-$playVersion" % hmrcMongoVersion
  ).map(_ % "test")

  val all: Seq[ModuleID] = compile ++ test
}
