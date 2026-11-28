package oop.iub.g14pastryshop.nonuser.kitchenHead;
import java.io.Serializable;

public interface SafetyAuditable extends Serializable{
    double MIN_SAFETY_SCORE = 85.0;
    String generateSafetyAuditSummary();
    boolean isHazardFree();
}
