Topic 2: Packages & In-Built Packages (java.lang, java.io, java.util, etc.)
Core Implementation (PackageScopeProbe)

Package & Class: com.riju.oop4.packages.PackageScopeProbe with public static int computePeak(int a, int b) and public static List<String> buildTagList(String first, String second).

Expected Behavior: Uses Math.max and String from java.lang with zero import statements for java.lang, while importing java.util.List and java.util.ArrayList to return a populated list.

Tricky Edge Case (ShadowingAndImportCollision)

Classes: Custom Math inside com.riju.oop4.packages with public static int max(int a, int b) returning a + b (intentionally deceptive), and ImportAudit in another package using java.lang.Math.max(...) alongside com.riju.oop4.packages.Math.max(...).

Expected Behavior: Demonstrates how a custom class named Math in a package shadows unqualified Math references within that package, and how fully qualified names (java.lang.Math) disambiguate intent.

Jenkins / CI-CD Theme (ArtifactLogInspector)

Package & Class: com.riju.ci.artifacts.ArtifactLogInspector with public List<String> summarizeLines(List<String> rawLines) and public String formatReportHeader(String jobId).

Expected Behavior: Uses java.util collections (List, ArrayList) and java.lang (String, StringBuilder) cleanly across a distinct sub-package (com.riju.ci.artifacts).