package co.unicauca.microkernel.report.pipeline;

import co.unicauca.microkernel.report.common.entities.Appointment;
import java.util.List;

public class UpperCaseStage implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {

        for (Appointment a : appointments) {
            a.setPaciente(a.getPaciente().toUpperCase());
            a.setDoctor(a.getDoctor().toUpperCase());
        }

        return input;
    }
}