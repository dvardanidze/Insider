package jobFilteringTest;

import lombok.Data;

@Data
public class JobFilteringTestData {

    private final String qualityAssuranceURL;
    private final String location;
    private final String department;
    private final String expectedPosition;
    private final String expectedDepartment;
    private final String expectedLocation;
    private final String leverUrlPattern;

    public JobFilteringTestData(String qualityAssuranceURL, String location, String department,
                                String expectedPosition, String expectedDepartment, 
                                String expectedLocation, String leverUrlPattern) {
        this.qualityAssuranceURL = qualityAssuranceURL;
        this.location = location;
        this.department = department;
        this.expectedPosition = expectedPosition;
        this.expectedDepartment = expectedDepartment;
        this.expectedLocation = expectedLocation;
        this.leverUrlPattern = leverUrlPattern;
    }

    public static JobFilteringTestData qaJobsInIstanbul() {
        return new JobFilteringTestData(
                "https://useinsider.com/careers/quality-assurance/",
            "Istanbul, Turkiye",
            "Quality Assurance",
            "Quality Assurance",
            "Quality Assurance",
            "Istanbul, Turkiye",
            "jobs.lever.co"
        );
    }
}

