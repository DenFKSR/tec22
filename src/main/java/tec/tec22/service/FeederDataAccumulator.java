package tec.tec22.service;

import jakarta.persistence.Column;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import tec.tec22.entity.FeederReport;

import java.time.LocalDate;

@Data
public class FeederDataAccumulator {

    private LocalDate dateBegin;

    private LocalDate dateEnd;

    private String nameFeeder;

    private Double numFeeder;

    private Double koeff;

    private String typeMetric;

    private Double pokFeederAPlusBegin;

    private Double pokFeederAPlusEnd;

    private Double raschodAPlus;

    private Double pokFeederAMinBegin;

    private Double pokFeederAMinEnd;

    private Double raschodAMinus;


    public void addMeasurement(
            LocalDate dateBegin,
            LocalDate dateEnd,
            String typeMetric,
            Double value1,
            Double value2) {
        if (typeMetric.equals("A(+)")) {
            this.dateBegin=dateBegin;
            this.dateEnd=dateEnd;
            this.pokFeederAPlusBegin=value1;
            this.pokFeederAPlusEnd=value2;
        } else if ( typeMetric.equals("A(-)")) {
            this.pokFeederAMinBegin=value1;
            this.pokFeederAMinEnd=value2;
        }
    }


    public FeederReport toEntity() {
        FeederReport entity = new FeederReport();
        entity.setNameFeeder(nameFeeder);
return entity;

    }

}
