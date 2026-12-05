package com.riju.ci.runner;

import com.riju.ci.engine.PipelineStage;

public class BuildJob extends PipelineStage {
    public void configureRetry(int retries){
        if(retries >= 0 && retries <= 10){
            this.timeoutSeconds = retries;
        }

    }
    public long effectiveTimeout(){
        return this.timeoutSeconds;

    }
}
