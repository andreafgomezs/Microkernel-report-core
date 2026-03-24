package co.unicauca.microkernel.report.pipeline;

import co.unicauca.microkernel.report.common.entities.Appointment;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortStage implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {

        Collections.sort(appointments, Comparator.comparing(Appointment::getFecha));

        return input;
    }
}