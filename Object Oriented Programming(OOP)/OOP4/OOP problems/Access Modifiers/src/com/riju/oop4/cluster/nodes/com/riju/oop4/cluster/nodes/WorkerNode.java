package com.riju.oop4.cluster.nodes;

import com.riju.oop4.cluster.core.BaseNode;

public class WorkerNode extends BaseNode {
    public int inspectWeights(BaseNode baseRef, WorkerNode workerRef){
        //return this.nodeWeight; correct
        return workerRef.nodeWeight;
        //baseRef.nodeWeight; // Java blocks accessing a protected field via parent reference across packages
    }
}
