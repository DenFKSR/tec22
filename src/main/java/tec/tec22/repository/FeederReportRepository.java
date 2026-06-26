package tec.tec22.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tec.tec22.entity.FeederReport;

public interface FeederReportRepository extends JpaRepository<FeederReport, Long> {
}
