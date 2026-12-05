package com.riju.oop4.cluster.nodes;

import com.riju.oop4.cluster.core.BaseNode;

public class WorkerNode extends BaseNode {
    public WorkerNode(int nodeWeight) {
        super(nodeWeight);
    }
    public int inspectWeights(BaseNode baseRef, WorkerNode workerRef){
        int ownWeight = this.nodeWeight;
        int workerWeight =  workerRef.nodeWeight;
        //baseRef.nodeWeight; // Java blocks accessing a protected field via parent reference across packages
        return ownWeight + workerWeight;
    }
}
