package com.niltonpereira.agendador_tarefas.business.mapper;


import com.niltonpereira.agendador_tarefas.business.dto.TarefasDTO;
import com.niltonpereira.agendador_tarefas.infrastructure.entity.TarefasEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TarefaConverter {

    // convertendo dto -> entidade
    TarefasEntity paraTarefaEntity(TarefasDTO tarefasDTO);


    // convertendo entidade -> dto
    TarefasDTO paraTarefaDto(TarefasEntity tarefasEntity);

    // convertendo dto -> entidade
    List<TarefasEntity> paraListaTarefasEntity(List<TarefasDTO> tarefasDTOS);

    // convertendo entidade -> dto
    List<TarefasDTO> paraListaTarefasDTO(List<TarefasEntity> tarefasEntitiesity);

}
