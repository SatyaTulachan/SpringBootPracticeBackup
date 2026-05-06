package controller;

import model.Issue;
import util.FileUtil;
import util.FilePaths;

import java.util.ArrayList;
import java.util.List;

public class IssueController {

    public List<Issue> getAllIssues() {
        List<Issue> issues = new ArrayList<>();
        List<String> lines = FileUtil.readLines(FilePaths.ISSUES);

        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts.length < 7) continue;

            Issue issue = new Issue(
                    parts[0].trim(),
                    parts[1].trim(),
                    parts[2].trim(),
                    parts[3].trim(),
                    parts[4].trim(),
                    parts[5].trim()
            );
            issue.setStatus(parts[6].trim());
            issue.setAssignedSchedulerId(parts.length > 7 ? parts[7].trim() : "");
            issues.add(issue);
        }
        return issues;
    }

    public void updateIssue(Issue issue) {
        List<String> lines = FileUtil.readLines(FilePaths.ISSUES);
        List<String> updated = new ArrayList<>();
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts[0].trim().equals(issue.getIssueId())) {
                updated.add(issue.toFileString());
            } else {
                updated.add(line);
            }
        }
        FileUtil.writeLines(FilePaths.ISSUES, updated);
    }
}