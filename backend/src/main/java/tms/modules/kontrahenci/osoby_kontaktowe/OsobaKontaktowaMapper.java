package tms.modules.kontrahenci.osoby_kontaktowe;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;
import tms.model.tables.OsobaKontaktowa;
import tms.modules.kontrahenci.osoby_kontaktowe.dto.OsobaKontaktowaRequest;
import tms.modules.kontrahenci.osoby_kontaktowe.dto.OsobaKontaktowaResponse;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)

public interface OsobaKontaktowaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fkKnt", ignore = true)
    @Mapping(target = "dataDodania", ignore = true)
    @Mapping(target = "dataOstatniejModyfikacji", ignore = true)
    OsobaKontaktowa toEntity(OsobaKontaktowaRequest request);

    OsobaKontaktowaResponse toResponse(OsobaKontaktowa entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fkKnt", ignore = true)
    @Mapping(target = "dataDodania", ignore = true)
    @Mapping(target = "dataOstatniejModyfikacji", ignore = true)
    void updateEntity(
            OsobaKontaktowaRequest request,
            @MappingTarget OsobaKontaktowa entity
    );;

}
