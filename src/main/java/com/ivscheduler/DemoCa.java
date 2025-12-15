package com.ivscheduler;

import com.ivscheduler.model.FeedbackResponse2;
import com.ivscheduler.test.entity.Department;

import java.util.*;

public class DemoCa {
    public static void main(String[] arg){
        List<FeedbackResponse2> feedbackResponse2s = new ArrayList<>();

        feedbackResponse2s.add( new FeedbackResponse2(1,"re",2));
        feedbackResponse2s.add(new FeedbackResponse2(2,"re",10));
                feedbackResponse2s.add(new FeedbackResponse2(3,"re",1));


        Optional<FeedbackResponse2> re = feedbackResponse2s.stream().sorted(Comparator.comparingInt(FeedbackResponse2::prodectId).reversed()).findFirst();

        System.out.println(re.get());
        feedbackResponse2s.add( new FeedbackResponse2(1,"re",2));
        System.out.println(feedbackResponse2s.get(0).prodectId());
    }
}
