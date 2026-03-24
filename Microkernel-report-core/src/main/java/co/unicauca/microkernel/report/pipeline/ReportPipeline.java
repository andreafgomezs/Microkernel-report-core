package co.unicauca.microkernel.report.pipeline;

import co.unicauca.microkernel.report.common.entities.Appointment;
import java.util.ArrayList;
import java.util.List;

public class ReportPipeline {

    private List<PipelineStage> stages = new ArrayList<>();

    public void addStage(PipelineStage stage) {
        stages.add(stage);
    }

    public String execute(List<Appointment> appointments) {

        String result = "";

        for (PipelineStage stage : stages) {
            result = stage.process(appointments, result);
        }

        return result;
    }
}