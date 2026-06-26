package tec.tec22.service;


import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.read.listener.ReadListener;
import lombok.extern.slf4j.Slf4j;
import tec.tec22.entity.FeederReport;
import tec.tec22.repository.FeederReportRepository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static java.lang.Integer.parseInt;

@Slf4j
public class FeederReportExcelListener implements ReadListener<Map<Integer, String>> {

    private static final int BATCH_COUNT = 100;
    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd.MM.yy HH:mm:ss");

    private final List<FeederReport> cachedDataList = new ArrayList<>();
    private final FeederReportRepository repository;

    private FeederDataAccumulator currentFeeder;
    private int rowsInCurrentFeeder = 0;

    public FeederReportExcelListener(FeederReportRepository repository) {
        this.repository = repository;
    }



    @Override
    public void invoke(Map<Integer, String> data, AnalysisContext context) {
        int rowIndex = context.readRowHolder().getRowIndex();

        String sheetName = context.readSheetHolder().getSheetName();
        int sheetIndex = context.readSheetHolder().getSheetNo();

        //log.debug("Читаю лист: '{}' (индекс {})", sheetName, sheetIndex);

        // Если хочешь работать только с первым листом:
        if (!"Отчёт".equals(sheetName)) {
            log.warn("Пропускаю лист '{}': не первый лист", sheetName);
            return;
        }

        if (rowIndex<=6){
            return;
        }


        if (rowIndex >= 7) {
            FeederReport entity = new FeederReport();
            entity.setNameFeeder(data.get(0));
            entity.setNumFeeder(parseInt(data.get(1)));
            entity.setKoeff(parseInt(data.get(2)));
            entity.setTypeMetric(data.get(3));




            cachedDataList.add(entity);

            if (cachedDataList.size() >= BATCH_COUNT) {
                saveData();
            }
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext analysisContext) {
        // тут все строки прочитаны
    }


    public void saveData(){

    }

}
