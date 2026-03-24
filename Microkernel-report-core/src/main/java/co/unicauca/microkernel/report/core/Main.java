package co.unicauca.microkernel.report.core;

import co.unicauca.microkernel.report.common.entities.Appointment;
import co.unicauca.microkernel.report.pipeline.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== GENERADOR DE REPORTES ===");

        // Entrada de datos
        System.out.println("Nombre del paciente:");
        String paciente = scanner.nextLine();

        System.out.println("Nombre del doctor:");
        String doctor = scanner.nextLine();

        System.out.println("Fecha (ej: 2026-03-04):");
        String fecha = scanner.nextLine();

        // Menú
        System.out.println("\nSeleccione tipo de reporte:");
        System.out.println("1. Word");
        System.out.println("2. HTML");
        System.out.println("3. JSON");

        int opcion = scanner.nextInt();
        scanner.nextLine(); // limpiar buffer

        // Crear lista de citas
        List<Appointment> appointments = new ArrayList<>();
        appointments.add(new Appointment(paciente, doctor, fecha));

        // Selección del plugin
        String className = "";

        switch (opcion) {
            case 1:
                className = "co.unicauca.microkernel.report.plugins.word.WordReportPlugin";
                break;
            case 2:
                className = "co.unicauca.microkernel.report.plugins.html.HtmlReportPlugin";
                break;
            case 3:
                className = "co.unicauca.microkernel.report.plugins.json.JsonReportPlugin";
                break;
            default:
                System.out.println("Opción inválida");
                return;
        }

        // 🔥 CREAR PIPELINE COMPLETO
        ReportPipeline pipeline = new ReportPipeline();

        pipeline.addStage(new ValidationStage());
        pipeline.addStage(new FilterStage());
        pipeline.addStage(new SortStage());
        pipeline.addStage(new UpperCaseStage());
        pipeline.addStage(new TransformDateStage());
        pipeline.addStage(new PluginStage(className));

        // Ejecutar pipeline
        String resultado = pipeline.execute(appointments);

        // Mostrar resultado
        System.out.println("\n=== REPORTE GENERADO ===");
        System.out.println(resultado);
    }
}