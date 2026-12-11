enablePlugins(ScalaJSPlugin)

ThisBuild / wingnutsDownloads := Seq(
  _.fromGithubTag(
    repo = "raquo/scalafmt-config",
    filePath = ".scalafmt.shared.conf",
    tag = "v0.1.0"
  ).withDoNotEditComment(_.`#`)
)

// Auto-increment version for local development
ThisBuild / version := wingnutsDynVer.version.value

ThisBuild / dynver := wingnutsDynVer.dynver.value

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

// https://github.com/JetBrains/sbt-ide-settings
SettingKey[Seq[File]]("ide-excluded-directories").withRank(KeyRanks.Invisible) := Seq(
  ".claude",
  ".wingnuts", ".idea", ".metals", ".bloop", ".bsp",
  "target", "project/target", "project/project/target", "project/project/project/target",
  "node_modules"
).map(file)
