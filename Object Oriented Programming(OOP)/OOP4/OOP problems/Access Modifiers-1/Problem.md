Topic 1: Access Modifiers (private, default, protected, public) & Encapsulation
Core Implementation (CredentialVault)

Signatures:

Class CredentialVault in com.riju.oop4.security with private String ownerName, private int rotationIntervalDays, and public String vaultLabel.

public CredentialVault(String ownerName, int rotationIntervalDays, String vaultLabel)

public int getRotationIntervalDays()

public void setRotationIntervalDays(int days)

Expected behavior: setRotationIntervalDays rejects values less than 1 or greater than 365 without altering rotationIntervalDays. Direct access to ownerName and rotationIntervalDays from outside CredentialVault must fail compilation, while vaultLabel is publicly readable and writable.

Tricky Edge Case (ProtectedCrossPackageTrap)

Signatures:

Base class BaseNode in com.riju.oop4.cluster.core with protected int nodeWeight.

Subclass WorkerNode in com.riju.oop4.cluster.nodes extending BaseNode, with method public int inspectWeights(BaseNode baseRef, WorkerNode workerRef).

Expected behavior: Inside WorkerNode, accessing this.nodeWeight or workerRef.nodeWeight is valid, whereas accessing baseRef.nodeWeight on a BaseNode reference outside com.riju.oop4.cluster.core fails compilation. Structure your classes so you verify both the compiling access and the exact compiler error on baseRef.nodeWeight.

Jenkins / CI-CD Theme (PipelineStage & BuildJob)

Signatures:

PipelineStage in com.riju.ci.engine with private String stageName, default (package-private) int retryLimit, protected long timeoutSeconds, and public boolean skippable.

BuildJob in com.riju.ci.runner extending PipelineStage, with public void configureRetry(int retries) and public long effectiveTimeout().

Expected behavior: BuildJob can read/write timeoutSeconds via inheritance and expose effectiveTimeout(), while retryLimit is accessible only within com.riju.ci.engine and stageName is strictly encapsulated inside PipelineStage.

