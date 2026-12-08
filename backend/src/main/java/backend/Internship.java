package backend;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "internships")
public class Internship {

    @Id
    private String id;

    private String title;
    private String company;
    private String location;
    private String duration;
    private String stipend;
    private String description;
    private String skills;
    private String applyLink;

    public Internship() {
    }

    public Internship(String title, String company, String location,
                      String duration, String stipend, String description,
                      String skills, String applyLink) {
        this.title = title;
        this.company = company;
        this.location = location;
        this.duration = duration;
        this.stipend = stipend;
        this.description = description;
        this.skills = skills;
        this.applyLink = applyLink;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public String getStipend() { return stipend; }
    public void setStipend(String stipend) { this.stipend = stipend; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getApplyLink() { return applyLink; }
    public void setApplyLink(String applyLink) { this.applyLink = applyLink; }
}