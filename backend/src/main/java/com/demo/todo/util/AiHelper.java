package com.demo.todo.util;
import com.demo.todo.entity.Todo;
import org.springframework.stereotype.Component;
import java.util.Arrays;
import java.util.List;
@Component
public class AiHelper {
    private static final List<String> WORK_KEYWORDS = Arrays.asList("项目", "任务", "会议", "报告", "邮件", "客户", "面试");
    private static final List<String> STUDY_KEYWORDS = Arrays.asList("学习", "课程", "作业", "考试", "复习", "阅读", "论文");
    private static final List<String> LIFE_KEYWORDS = Arrays.asList("购物", "买菜", "做饭", "打扫", "运动", "健身", "朋友", "电影");
    private static final List<String> HIGH_KEYWORDS = Arrays.asList("紧急", "立刻", "马上", "截止", "重要", "必须", "ddl");
    private static final List<String> MID_KEYWORDS = Arrays.asList("今天", "明日", "本周", "需要", "计划");
    public String suggestCategory(String title, String description) {
        String text = (title + " " + description);
        int workCnt = countMatches(text, WORK_KEYWORDS);
        int studyCnt = countMatches(text, STUDY_KEYWORDS);
        int lifeCnt = countMatches(text, LIFE_KEYWORDS);
        if (workCnt >= studyCnt && workCnt >= lifeCnt) return "WORK";
        if (studyCnt >= lifeCnt) return "STUDY";
        if (lifeCnt > 0) return "LIFE";
        return "OTHER";
    }
    public String suggestPriority(String title, String description) {
        String text = (title + " " + description);
        int highCnt = countMatches(text, HIGH_KEYWORDS);
        int midCnt = countMatches(text, MID_KEYWORDS);
        if (highCnt > 0) return "HIGH";
        if (midCnt > 0) return "MID";
        return "LOW";
    }
    private int countMatches(String text, List<String> keywords) {
        int count = 0;
        for (String kw : keywords) {
            if (text.contains(kw)) count++;
        }
        return count;
    }
    public void enhanceTodo(Todo todo) {
        if (todo.getCategory() == null || todo.getCategory().isEmpty()) {
            todo.setCategory(suggestCategory(todo.getTitle(), todo.getDescription()));
        }
        if (todo.getPriority() == null || todo.getPriority().isEmpty()) {
            todo.setPriority(suggestPriority(todo.getTitle(), todo.getDescription()));
        }
    }
}