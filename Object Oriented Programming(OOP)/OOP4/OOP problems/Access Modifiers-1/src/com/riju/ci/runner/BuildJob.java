package com.riju.ci.runner;

import com.riju.ci.engine.PipelineStage;

public class BuildJob extends PipelineStage {
    public BuildJob(String stageName, int retryLimit, long timeoutSeconds, boolean skippable){
        super(stageName, retryLimit, timeoutSeconds, skippable);
    }
    public void configureRetry(int retries){
        updateRetryLimit( retries );
    
    }
    public void setTimeoutSeconds(long seconds){
        if(seconds < 0){
            throw new IllegalArgumentException("Timeout seconds must be a positive value.");
        }
        this.timeoutSeconds = seconds;
    }
    public long effectiveTimeout(){
        return this.timeoutSeconds;
    }
}
