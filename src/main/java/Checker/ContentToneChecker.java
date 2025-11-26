package Checker;

import Helper.EmailAnalysisHelper;

import java.util.List;

/**
 * Class for checking contents and tone of emails.
 *
 * @author limjimin-nus
 */
public class ContentToneChecker {

    // List of common urgent/pressuring phrases
    private static final String[] URGENCY_PHRASES = {
            "act now", "urgent", "immediately", "asap",
            "your account will be closed", "final warning",
            "verify now", "respond at once", "last chance"
    };

    // List of requests words/phrases for sensitive information
    private static final String[] SENSITIVE_REQUESTS = {
            "password", "account number", "bank details",
            "otp", "one-time password", "credit card",
            "legal documents", "ic number", "nric",
            "social security"
    };

    // Suspicious content indicators
    private static final String[] SUSPICIOUS_BEHAVIOR = {
            "download now", "click the link below", "open attachment",
            "confirm your identity", "reset your password"
    };

    // Basic indicators in grammar and phrasing
    private static final String[] WRITING_RED_FLAGS = {
            "dear customer", "kindly", "suspicious activity",
            "we noticed unusual", "your account is locked"
    };

    // File extensions that often carry malware
    private static final String[] HIGH_RISK_ATTACHMENTS = {
            ".exe", ".zip", ".scr"
    };


    public static EmailAnalysisHelper analyzeEmail(String emailContent, List<String> attachmentNames) {
        EmailAnalysisHelper result = new EmailAnalysisHelper();

        String lower = emailContent.toLowerCase();

        for (String phrase : URGENCY_PHRASES) {
            if (lower.contains(phrase)) result.urgencyFlags.add(phrase);
        }

        for (String phrase : SENSITIVE_REQUESTS) {
            if (lower.contains(phrase)) result.sensitiveInfoFlags.add(phrase);
        }

        for (String phrase : SUSPICIOUS_BEHAVIOR) {
            if (lower.contains(phrase)) result.behaviorFlags.add(phrase);
        }

        for (String phrase : WRITING_RED_FLAGS) {
            if (lower.contains(phrase)) result.writingFlags.add(phrase);
        }

        for (String fileName : attachmentNames) {
            for (String ext : HIGH_RISK_ATTACHMENTS) {
                if (fileName.toLowerCase().endsWith(ext)) {
                    result.attachmentFlags.add(fileName);
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        String emailText = """
            Dear Customer,
            Your account has been locked due to suspicious activity.
            Please act now and click the link below to verify your identity.
            """;

        List<String> attachments = List.of("invoice.pdf", "security_update.exe");

        EmailAnalysisHelper result = analyzeEmail(emailText, attachments);
        System.out.println(result);
    }
}
