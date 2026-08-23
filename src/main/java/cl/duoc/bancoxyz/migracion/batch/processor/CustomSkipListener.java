package cl.duoc.bancoxyz.migracion.batch.processor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.SkipListener;
import org.springframework.stereotype.Component;

@Component
public class CustomSkipListener implements SkipListener<Object, Object> {

    private static final Logger log = LoggerFactory.getLogger(CustomSkipListener.class);

    @Override
    public void onSkipInRead(Throwable t) {
        log.warn("[{}] Error en lectura - Línea omitida: {}", Thread.currentThread().getName(), t.getMessage());
    }

    @Override
    public void onSkipInProcess(Object item, Throwable t) {
        log.warn("[{}] Error en procesamiento - Registro descartado: {} | Causa: {}", 
                Thread.currentThread().getName(), item, t.getMessage());
    }

    @Override
    public void onSkipInWrite(Object item, Throwable t) {
        log.error("[{}] Error al persistir - No se guardó: {}", Thread.currentThread().getName(), item);
    }
}