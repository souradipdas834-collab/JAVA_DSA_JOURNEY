package com.riju.oop4;
import com.riju.oop4.security.CredentialVault;
import com.riju.oop4.cluster.nodes.WorkerNode;
import com.riju.ci.runner.BuildJob;
import com.riju.oop4.cluster.core.BaseNode;



public class Driver {
    public static void main(String[] args) {
        testCredentialVault();
        testWorkerNode();
        testBuildJob();
    }
    public static void testCredentialVault(){
        System.out.println("--- Testing CredentialVault ---");
        CredentialVault vault = new CredentialVault("deploy-bot", 90, "prod-k8s-secrets");
        System.out.println("Owner: " + vault.getOwnerName());
        System.out.println("Initial rotation (days): " + vault.getRotationIntervalDays());
        System.out.println("Label: " + vault.vaultLabel);
        //public field mutation and valid boundary update
        vault.vaultLabel = "prod-k8s-secrets-v2";
        vault.setRotationIntervalDays(1);
        System.out.println("Updated label: " + vault.vaultLabel);
        System.out.println("Min boundary rotation (1): " + vault.getRotationIntervalDays());

        vault.setRotationIntervalDays(365);
        System.out.println("Max boundary rotation (365): " + vault.getRotationIntervalDays());

        // Invalid rotation intervals should throw without corrupting state
        expectIllegalArgument("rotation = 0", () -> vault.setRotationIntervalDays(0));
        expectIllegalArgument("rotation = 366", () -> vault.setRotationIntervalDays(366));
        System.out.println("Rotation after rejected updates: " + vault.getRotationIntervalDays());
    }
    private static void testWorkerNode() {
        System.out.println("\n--- Testing WorkerNode ---");
        BaseNode base = new BaseNode(25);
        WorkerNode worker = new WorkerNode(40);

        // inspectWeights reads this.nodeWeight (40) + workerRef.nodeWeight (40)
        int combinedWeight = worker.inspectWeights(base, worker);
        System.out.println("Combined own + worker weight: " + combinedWeight);
    }
    private static void testBuildJob() {
        System.out.println("\n--- Testing BuildJob ---");
        BuildJob job = new BuildJob("compile-and-test", 0, 120L, false);
        System.out.println("Stage name: " + job.getStageName());
        System.out.println("Skippable: " + job.skippable);
        System.out.println("Initial effective timeout (s): " + job.effectiveTimeout());

        // Valid retry boundaries (0 and 10) and timeout update
        job.configureRetry(0);
        job.configureRetry(10);
        job.setTimeoutSeconds(300L);
        System.out.println("Updated effective timeout (s): " + job.effectiveTimeout());

        // Invalid retry and negative timeout edge cases
        expectIllegalArgument("retries = -1", () -> job.configureRetry(-1));
        expectIllegalArgument("retries = 11", () -> job.configureRetry(11));
        expectIllegalArgument("timeout = -5L", () -> job.setTimeoutSeconds(-5L));
        System.out.println("Effective timeout after rejected negative update: " + job.effectiveTimeout());
    }
    private static void expectIllegalArgument(String caseName, Runnable action) {
        try {
            action.run();
            System.out.println("FAIL [" + caseName + "]: expected IllegalArgumentException");
        } catch (IllegalArgumentException ex) {
            System.out.println("PASS [" + caseName + "]: caught " + ex.getMessage());
        }
    }
}
