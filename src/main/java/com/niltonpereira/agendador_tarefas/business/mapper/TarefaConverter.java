package com.niltonpereira.agendador_tarefas.business.mapper;


import com.niltonpereira.agendador_tarefas.business.dto.TarefasDTO;
import com.niltonpereira.agendador_tarefas.infrastructure.entity.TarefasEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TarefaConverter {

    // convertendo dto -> entidade
    TarefasEntity paraTarefaEntity(TarefasDTO tarefasDTO);


    // convertendo entidade -> dto
    TarefasDTO paraTarefaDto(TarefasEntity tarefasEntity);

}
