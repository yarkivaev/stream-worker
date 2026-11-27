ThisBuild / scalaVersion := "3.5.2"
organization := "io.yarkivaev"
name := "stream-worker"
version := "0.1.0"
licenses := Seq("MIT" -> url("https://opensource.org/license/mit"))
homepage := Some(url("https://github.com/yarkivaev/stream-worker"))
Compile / packageBin / mappings += baseDirectory.value / "LICENSE" -> "META-INF/LICENSE"

libraryDependencies ++= Seq(
  "org.typelevel" %% "cats-effect" % "3.5.7",
  "co.fs2" %% "fs2-core" % "3.11.0",
  "io.circe" %% "circe-core" % "0.14.10",
  "io.circe" %% "circe-generic" % "0.14.10",
  "io.circe" %% "circe-parser" % "0.14.10",
  "org.tpolecat" %% "doobie-postgres" % "1.0.0-RC6",
  "org.typelevel" %% "munit-cats-effect" % "2.0.0" % Test
)
