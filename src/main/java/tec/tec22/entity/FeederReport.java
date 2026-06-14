package tec.tec22.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "month_feeder_report")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class FeederReport {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    Long id;

    @Column(name="date_begin")
    LocalDate dateBegin;

    @Column(name="date_end")
    LocalDate dateEnd;

    @Column(name="name_feeder")
    String nameFeeder;

    @Column(name="num_feeder")
    Integer numFeeder;

    @Column(name="koeff")
    Integer koeff;

    @Column(name="type_metric")
    String typeMetric;

    @Column(name="result")
    Integer result;

    @Column(name="pok_feeder")
    Integer pokFeeder;


}
