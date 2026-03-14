package com.experiment.autowiring.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Certification {
    @Value("${certification.name:AWS Certified Solutions Architect}")
    private String certificationName;

    @Value("${certification.issuingBody:Amazon Web Services}")
    private String issuingBody;

    @Value("${certification.level:Associate}")
    private String level;

    @Value("${certification.validityYears:3}")
    private int validityYears;

    @Value("${certification.score:92}")
    private double score;

    public Certification() {}

    public Certification(String certificationName, String issuingBody,
                         String level, int validityYears, double score) {
        this.certificationName = certificationName;
        this.issuingBody       = issuingBody;
        this.level             = level;
        this.validityYears     = validityYears;
        this.score             = score;
    }

    public String getSummary() {
        return String.format("%s  |  Issued by: %s  |  Level: %s  |  Valid: %d yrs  |  Score: %.1f%%",
                certificationName, issuingBody, level, validityYears, score);
    }

    public String getCertificationName() { return certificationName; }
    public void setCertificationName(String certificationName) { this.certificationName = certificationName; }

    public String getIssuingBody() { return issuingBody; }
    public void setIssuingBody(String issuingBody) { this.issuingBody = issuingBody; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public int getValidityYears() { return validityYears; }
    public void setValidityYears(int validityYears) { this.validityYears = validityYears; }

    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }

    @Override
    public String toString() {
        return "Certification{" +
               "certificationName='" + certificationName + '\'' +
               ", issuingBody='"     + issuingBody       + '\'' +
               ", level='"           + level             + '\'' +
               ", validityYears="    + validityYears     +
               ", score="            + score             +
               '}';
    }
}
