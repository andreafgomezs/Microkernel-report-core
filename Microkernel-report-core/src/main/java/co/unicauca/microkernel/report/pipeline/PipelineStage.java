package co.unicauca.microkernel.report.pipeline;

import co.unicauca.microkernel.report.common.entities.Appointment;
import java.util.List;

public interface PipelineStage {

    String process(List<Appointment> appointments, String input);
}