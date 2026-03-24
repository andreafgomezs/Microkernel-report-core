package co.unicauca.microkernel.report.pipeline;

import co.unicauca.microkernel.report.common.entities.Appointment;
import co.unicauca.microkernel.report.common.interfaces.IReportPlugin;

import java.util.List;

public class PluginStage implements PipelineStage {

    private String className;

    public PluginStage(String className) {
        this.className = className;
    }

    @Override
    public String process(List<Appointment> appointments, String input) {

        try {

            IReportPlugin plugin = (IReportPlugin)
                    Class.forName(className)
                            .getDeclaredConstructor()
                            .newInstance();

            return plugin.generateReport(appointments.get(0));

        } catch (Exception e) {
            e.printStackTrace();
            return "Error al generar el reporte";
        }
    }
}