package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Instructor;
import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.repository.InstructorRepository;
import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
import org.springframework.stereotype.Component;

@Component
public class DataHolder {

    private final InstructorRepository instructorRepository;
    private final WorkshopRepository workshopRepository;

    public DataHolder(InstructorRepository instructorRepository,
                      WorkshopRepository workshopRepository) {
        this.instructorRepository = instructorRepository;
        this.workshopRepository = workshopRepository;
    }

    @PostConstruct
    public void init() {
        if (instructorRepository.count() == 0) {
            Instructor ana = instructorRepository.save(
                    new Instructor("Ana", "Petrovska", "ana.petrovska@finki.ukim.mk", "Java & Spring"));
            Instructor marko = instructorRepository.save(
                    new Instructor("Marko", "Nikolov", "marko.nikolov@finki.ukim.mk", "DevOps"));
            Instructor elena = instructorRepository.save(
                    new Instructor("Elena", "Stojanova", "elena.stojanova@finki.ukim.mk", "Design & UX"));

            if (workshopRepository.count() == 0) {
                workshopRepository.save(new Workshop("Java Basics", "Programming", 1500.0, 20, ana));
                workshopRepository.save(new Workshop("Spring Boot Essentials", "Programming", 2500.0, 15, ana));
                workshopRepository.save(new Workshop("Intro to Docker", "DevOps", 2000.0, 10, marko));
                workshopRepository.save(new Workshop("Kubernetes in Practice", "DevOps", 3500.0, 8, marko));
                workshopRepository.save(new Workshop("UI/UX Design Fundamentals", "Design", 1800.0, 12, elena));
                workshopRepository.save(new Workshop("Figma for Beginners", "Design", 1200.0, 25, elena));
                workshopRepository.save(new Workshop("Machine Learning 101", "Data Science", 4000.0, 5, ana));
                workshopRepository.save(new Workshop("SQL and Databases", "Data", 1700.0, 18, ana));
                workshopRepository.save(new Workshop("Cyber Security Basics", "Security", 3000.0, 0, marko));
                workshopRepository.save(new Workshop("Agile and Scrum", "Management", 1000.0, 30, elena));
            }
        }
    }
}
