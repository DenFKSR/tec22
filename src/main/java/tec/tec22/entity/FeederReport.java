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
@Table(name = "feeder_report")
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
    Double numFeeder;

    @Column(name="koeff")
    Double koeff;

    @Column(name="type_metric")
    String typeMetric;

    @Column(name="pok_feeder_a_plus_begin")
    Double pokFeederAPlusBegin;

    @Column(name="pok_feeder_a_plus_end")
    Double pokFeederAPlusEnd;

    @Column(name="raschod_a_plus")
    Double raschodAPlus;

    @Column(name="pok_feeder_a_min_begin")
    Double pokFeederAMinBegin;

    @Column(name="pok_feeder_a_min_end")
    Double pokFeederAMinEnd;

    @Column(name="raschod_a_minus")
    Double raschodAMinus;
}
