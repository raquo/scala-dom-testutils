enablePlugins(ScalaJSPlugin)

ThisBuild / buildKitDownloads := Seq(
  _.fromGithubTag(
    repo = "raquo/scalafmt-config",
    filePath = ".scalafmt.shared.conf",
    tag = "v0.1.0"
  ).withDoNotEditComment(_.`#`)
)

// Auto-increment version for local development
ThisBuild / version := buildKitDynVer.version.value

ThisBuild / dynver := buildKitDynVer.dynver.value

scalaVersion := Versions.Scala_2_13

crossScalaVersions := Seq(Versions.Scala_3, Versions.Scala_2_13, Versions.Scala_2_12)

libraryDependencies ++= Seq(
  "org.scala-js" %%% "scalajs-dom" % Versions.ScalaJsDom,
  "org.scalatest" %%% "scalatest" % Versions.ScalaTest
)

scalacOptions ++= Seq(
  "-deprecation",
  "-feature",
  "-language:higherKinds",
  "-language:implicitConversions",
)

scalacOptions += pointScalaJsSourceMapsToGithub("raquo/scala-dom-testutils").value

jsEnv := new org.scalajs.jsenv.jsdomnodejs.JSDOMNodeJSEnv()

(Test / parallelExecution) := false
