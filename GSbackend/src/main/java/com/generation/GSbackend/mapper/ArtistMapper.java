package com.generation.GSbackend.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import com.generation.GSbackend.dto.ArtistDTO;
import com.generation.GSbackend.model.Artist;


@Mapper(componentModel = "spring")
public interface ArtistMapper {

    ArtistDTO toDTO(Artist artist);

    Artist toEntity(ArtistDTO dto);

    List<ArtistDTO> toDTO(List<Artist> artists);

    List<Artist> toEntity(List<ArtistDTO> dtos);
}
