package com.riju.ci.engine;

public class PipelineStage {
    private String stageName;
    int retryLimit;
    protected long timeoutSeconds;
    public boolean skippable;
}
