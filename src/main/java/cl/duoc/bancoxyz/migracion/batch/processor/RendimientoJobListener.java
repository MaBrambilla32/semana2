package cl.duoc.bancoxyz.migracion.batch.processor;

import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.stereotype.Component;

@Component
public class RendimientoJobListener implements JobExecutionListener {

    private long inicio;

    @Override
    public void beforeJob(JobExecution jobExecution) {
        inicio = System.currentTimeMillis();

        System.out.println("======================================");
        System.out.println("INICIO DEL JOB");
        System.out.println("Job: "
                + jobExecution.getJobInstance().getJobName());
        System.out.println("======================================");
    }

    @Override
    public void afterJob(JobExecution jobExecution) {

        long fin = System.currentTimeMillis();
        long duracion = fin - inicio;

        System.out.println("======================================");
        System.out.println("📊 REPORTE DE RENDIMIENTO");
        System.out.println("Job: "
                + jobExecution.getJobInstance().getJobName());
        System.out.println("Estado: " + jobExecution.getStatus());
        System.out.println("Duración total: " + duracion + " ms");

        jobExecution.getStepExecutions().forEach(step -> {

            System.out.println("--------------------------------------");
            System.out.println("Step: " + step.getStepName());
            System.out.println("Registros leídos: "
                    + step.getReadCount());
            System.out.println("Registros escritos: "
                    + step.getWriteCount());
            System.out.println("Registros omitidos en lectura: "
                    + step.getReadSkipCount());
            System.out.println("Registros omitidos en procesamiento: "
                    + step.getProcessSkipCount());
            System.out.println("Registros omitidos en escritura: "
                    + step.getWriteSkipCount());
            System.out.println("Chunks ejecutados: "
                    + step.getCommitCount());
        });

        System.out.println("======================================");
    }
}