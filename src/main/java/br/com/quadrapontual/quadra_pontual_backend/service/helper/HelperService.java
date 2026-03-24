package br.com.quadrapontual.quadra_pontual_backend.service.helper;

import java.sql.Time;
import java.time.Duration;
import java.time.LocalTime;

import org.springframework.stereotype.Service;

@Service
public class HelperService {

    public Double calculaDuracaoHoras (Time horaInicio, Time horaFim) {
        if (horaInicio == null || horaFim == null) return 0.0;

        LocalTime inicio = horaInicio.toLocalTime();
        LocalTime fim = horaFim.toLocalTime();

        Duration duration = Duration.between(inicio, fim);

        return duration.toMinutes() / 60.0;
    }

    public Double calculaValorReserva (Double valorHora, Double duracaoHoras) {
        if (valorHora == null || duracaoHoras == null) {
            return 0.0;
        }
        return valorHora * duracaoHoras;
    }

    public Double valorReserva ( Time horaInicio, Time horaFim, Double valorHora) {
        Double duracaoHoras = calculaDuracaoHoras(horaInicio, horaFim);
        
        return calculaValorReserva(valorHora, duracaoHoras);
    }
    
}
