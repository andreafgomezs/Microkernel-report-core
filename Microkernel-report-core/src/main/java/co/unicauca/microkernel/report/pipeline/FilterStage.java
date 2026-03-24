package co.unicauca.microkernel.report.pipeline;

import co.unicauca.microkernel.report.common.entities.Appointment;
import java.util.List;
import java.util.stream.Collectors;

public class FilterStage implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {

        // ejemplo: dejar todas (puedes ajustar)
        List<Appointment> filtradas = appointments.stream()
                .filter(a -> a.getPaciente() != null)
                .collect(Collectors.toList());

        appointments.clear();
        appointments.addAll(filtradas);

        return input;
    }
}