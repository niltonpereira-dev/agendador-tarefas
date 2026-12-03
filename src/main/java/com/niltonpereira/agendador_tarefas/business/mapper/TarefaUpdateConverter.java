package com.niltonpereira.agendador_tarefas.business.mapper;


import com.niltonpereira.agendador_tarefas.business.dto.TarefasDTO;
import com.niltonpereira.agendador_tarefas.infrastructure.entity.TarefasEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TarefaUpdateConverter {

    // tarefaEntity e a principal -> caso tarefaDTO seja falso = ternario
    void updateTarefa(TarefasDTO tarefasDTO,@MappingTarget TarefasEntity tarefasEntity);
}
