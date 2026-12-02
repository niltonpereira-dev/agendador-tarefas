package com.niltonpereira.agendador_tarefas.business.service;

import com.niltonpereira.agendador_tarefas.business.dto.TarefasDTO;
import com.niltonpereira.agendador_tarefas.business.mapper.TarefaConverter;
import com.niltonpereira.agendador_tarefas.infrastructure.entity.TarefasEntity;
import com.niltonpereira.agendador_tarefas.infrastructure.enums.StatusNotificacaoEnum;
import com.niltonpereira.agendador_tarefas.infrastructure.repository.TarefasRepository;
import com.niltonpereira.agendador_tarefas.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefaService {

    private final TarefasRepository tarefasRepository;
    private final TarefaConverter tarefaConverter;
    private final JwtUtil jwtUtil;

    public TarefasDTO gravarTarefa(String token, TarefasDTO tarefasDTO){

        String email = jwtUtil.extractUsername(token.substring(7));

        tarefasDTO.setDataCriacao(LocalDateTime.now());
        tarefasDTO.setStatusNotificacaoEnum(StatusNotificacaoEnum.PENDENTE);
        tarefasDTO.setEmailUsuario(email);

        TarefasEntity entity = tarefaConverter.paraTarefaEntity(tarefasDTO);

        //TarefasEntity tarefa = tarefasRepository.save(entity);
        //return tarefaConverter.paraTarefaDto(tarefa);

        return tarefaConverter.paraTarefaDto(tarefasRepository.save(entity));


    }

    public List<TarefasDTO> buscarTarefasAgendadasPorPeriodo(LocalDateTime dataInicial, LocalDateTime dataFinal){

        return tarefaConverter.paraListaTarefasDTO(tarefasRepository.findByDataEventoBetween(dataInicial, dataFinal));

    }

    public List<TarefasDTO> buscarTarefasPorEmail(String token){
        String email = jwtUtil.extractUsername(token.substring(7));

        List<TarefasEntity> listaTarefas = tarefasRepository.findByEmailUsuario(email);

        return tarefaConverter.paraListaTarefasDTO(listaTarefas);
    }

}
