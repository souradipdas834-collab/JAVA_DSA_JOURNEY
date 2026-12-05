package com.riju.ci.engine;

public class PipelineStage {
    private String stageName;
    int retryLimit;
    protected long timeoutSeconds;
    public boolean skippable;

    protected PipelineStage(){

    }
    protected PipelineStage(String stageName, int retryLimit, long timeoutSeconds, boolean skippable){
        this.stageName = stageName;
        this.retryLimit = retryLimit;
        this.timeoutSeconds = timeoutSeconds;
        this.skippable = skippable;
    }
    public String getStageName(){
        return stageName;
    }
    protected void updateRetryLimit(int retries){
        if(retries < 0 || retries > 10) {
            throw new IllegalArgumentException("Retry limit must be between 0 and 10.");
        } 
        this.retryLimit = retries;
    }
    protected int currentRetryLimit(){
        return retryLimit;
    }
}
