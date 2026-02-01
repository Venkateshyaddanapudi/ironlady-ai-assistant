package com.ironlady.aiassistant.service;

import org.springframework.stereotype.Service;

@Service
public class AIService {

    public String generateResponse(String input) {

        input = input.toLowerCase();

        // 1️⃣ PAY IT FORWARD SCHOLARSHIP (VERY SPECIFIC)
        if (input.contains("pay it forward")) {
            return "The Pay It Forward Scholarship is Iron Lady’s initiative to support learners who have strong potential but face financial constraints. Selected learners can join programs with reduced or deferred fees and are encouraged to support future learners once they grow in their careers.";
        }

        // 2️⃣ FINANCIAL SUPPORT / SCHOLARSHIPS
        if (containsAny(input, "financial", "support", "fee", "scholarship")) {
            return "Yes. Iron Lady provides financial support through structured scholarship programs. These initiatives are designed to make leadership and career acceleration programs accessible to deserving learners, regardless of financial background.";
        }

        // 3️⃣ LEADERSHIP GROWTH
        if (containsAny(input, "leadership", "leader", "confidence", "growth")) {
            return "Iron Lady focuses on developing leadership skills such as confidence, communication, decision-making, and professional presence. The programs are designed to help learners grow into industry-ready leaders through mentorship and structured guidance.";
        }

        // 4️⃣ CAREER HELP
        if (containsAny(input, "career", "job", "profession", "future")) {
            return "Iron Lady helps accelerate careers by combining leadership training, technical exposure, mentorship, and career guidance. Learners gain clarity, confidence, and skills required to grow professionally and take leadership roles.";
        }

        // 5️⃣ WHO SHOULD JOIN
        if (containsAny(input, "who", "join", "eligible", "should")) {
            return "Iron Lady is ideal for students, fresh graduates, early-career professionals, women restarting their careers, and anyone aiming for leadership and long-term career growth.";
        }

        // 6️⃣ ENROLLMENT
        if (containsAny(input, "enroll", "join program", "register", "apply")) {
            return "You can enroll by submitting your interest through Iron Lady’s platform. Once registered, the team reviews your profile and guides you through program selection, scholarships if applicable, and onboarding.";
        }

        // 7️⃣ FALLBACK
        return "I can help you with Iron Lady programs, scholarships, leadership growth, career guidance, or enrollment. Please feel free to ask 😊";
    }

    // Utility method
    private boolean containsAny(String input, String... keywords) {
        for (String keyword : keywords) {
            if (input.contains(keyword)) {
                return true;
            }
        }
        return false;
    }
}