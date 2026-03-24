package co.unicauca.microkernel.report.pipeline;

import co.unicauca.microkernel.report.common.entities.Appointment;
import java.util.List;

public class TransformDateStage implements PipelineStage {

    @Override
    public String process(List<Appointment> appointments, String input) {

        for (Appointment a : appointments) {

            String fecha = a.getFecha();

            // ejemplo simple (puedes mejorar formato real)
            String nuevaFecha = fecha + " (formato cambiado)";

            a.setFecha(nuevaFecha);
        }

        return input;
    }
}