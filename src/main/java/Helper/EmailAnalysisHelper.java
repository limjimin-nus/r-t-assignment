package Helper;

import java.util.ArrayList;
import java.util.List;

public class EmailAnalysisHelper {
    public List<String> urgencyFlags = new ArrayList<>();
    public List<String> sensitiveInfoFlags = new ArrayList<>();
    public List<String> behaviorFlags = new ArrayList<>();
    public List<String> writingFlags = new ArrayList<>();
    public List<String> attachmentFlags = new ArrayList<>();

    public boolean isSuspicious() {
        return !urgencyFlags.isEmpty() ||
                !sensitiveInfoFlags.isEmpty() ||
                !behaviorFlags.isEmpty() ||
                !writingFlags.isEmpty() ||
                !attachmentFlags.isEmpty();
    }

    @Override
    public String toString() {
        return "EmailAnalysisResult{\n" +
                "Urgency Flags=" + urgencyFlags + ",\n" +
                "Sensitive Info Requests=" + sensitiveInfoFlags + ",\n" +
                "Suspicious Phrases=" + behaviorFlags + ",\n" +
                "Writing Red Flags=" + writingFlags + ",\n" +
                "Risky Attachments=" + attachmentFlags + ",\n" +
                "Is Suspicious=" + isSuspicious() +
                "\n}";
    }
}

