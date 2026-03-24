package co.unicauca.microkernel.report.pipeline;

import co.unicauca.microkernel.report.common.entities.Appointment;
import java.util.List;

public class ValidationStage implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {

        if (appointments == null || appointments.isEmpty()) {
            return "Error: no hay citas para generar el reporte";
        }

        return input;
    }
}