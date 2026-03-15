package com.skill.exchange.config;

import com.skill.exchange.entity.Skill;
import com.skill.exchange.mapper.SkillMapper;
import java.util.Arrays;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SkillSeeder implements CommandLineRunner {
    private final SkillMapper skillMapper;

    public SkillSeeder(SkillMapper skillMapper) {
        this.skillMapper = skillMapper;
    }

    @Override
    public void run(String... args) {
        Long count = skillMapper.selectCount(null);
        if (count != null && count > 0) {
            return;
        }
        List<Skill> seeds = Arrays.asList(
            create("Java", "Programming"),
            create("Spring Boot", "Programming"),
            create("Vue.js", "Frontend"),
            create("React", "Frontend"),
            create("PostgreSQL", "Database"),
            create("Redis", "Database"),
            create("Data Analysis", "Analytics"),
            create("Product Management", "Product"),
            create("UI/UX", "Design"),
            create("Public Speaking", "Communication")
        );
        for (Skill skill : seeds) {
            skillMapper.insert(skill);
        }
    }

    private Skill create(String name, String category) {
        Skill skill = new Skill();
        skill.setName(name);
        skill.setCategory(category);
        return skill;
    }
}