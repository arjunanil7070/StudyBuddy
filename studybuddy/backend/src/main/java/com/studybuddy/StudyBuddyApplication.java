package com.studybuddy;

import com.studybuddy.model.*;
import com.studybuddy.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class StudyBuddyApplication {
    public static void main(String[] args) { SpringApplication.run(StudyBuddyApplication.class, args); }

    @Bean
    CommandLineRunner seed(StudyGroupRepository groups, PostRepository posts, CommentRepository comments) {
        return args -> {
            if (groups.count() == 0) {
                StudyGroup math = groups.save(new StudyGroup("Maths Study Circle", "Mathematics", "Solve problems together, share notes and prepare for exams.", "12 members", "blue"));
                StudyGroup science = groups.save(new StudyGroup("Science Explorers", "Science", "Curious minds exploring physics, chemistry and biology.", "28 members", "green"));
                groups.save(new StudyGroup("English Corner", "Languages", "Practice writing, grammar and speaking with peers.", "19 members", "orange"));
                Post p = posts.save(new Post("A quick trick for quadratic equations", "I found that completing the square makes these problems much easier. What methods do you use? Share your steps so we can compare.", "Aarav", "Maths Study Circle", "Study tip", math.getId(), 8));
                comments.save(new Comment(p.getId(), "Maya", "The discriminant shortcut is useful too!"));
                posts.save(new Post("Anyone have good notes on photosynthesis?", "I'm revising the light-dependent reactions. Looking for clear notes or a diagram that explains the process.", "Ananya", "Science Explorers", "Question", science.getId(), 5));
                posts.save(new Post("Daily 20-minute English challenge", "Let's write one short paragraph every day and give each other kind feedback. Today's topic: a place you would love to visit.", "Rohan", "English Corner", "Challenge", null, 12));
            }
        };
    }
}
