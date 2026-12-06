package com.ci.artifacts;
import java.util.List;
import java.util.ArrayList;

public class ArtifactLogInspector {
    public List<String> summarizeLines(List<String> rawLines) {
        List<String> summary = new ArrayList<>();
        if(rawLines == null || rawLines.isEmpty()) {
            return summary;
        }
        for(String line:rawLines) {
            if(line != null && !line.isBlank() ) {
                summary.add(line);
            } 
        }
        return summary;
    }
    public String formatReportHeader(String jobId) {
        String safeJobId = (jobId == null  || jobId.isBlank()) ? "Unknown JobId" : jobId.trim() ;
        StringBuilder header = new StringBuilder();
        header.append("=== BUILD ARTIFACT REPORT | JOB: ")
              .append(safeJobId)
              .append(" ===");     
        return header.toString();
    }

    
}
