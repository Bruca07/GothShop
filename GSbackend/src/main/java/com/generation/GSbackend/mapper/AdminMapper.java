package com.generation.GSbackend.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.generation.GSbackend.dto.AdminDTO;

import com.generation.GSbackend.model.Admin;


@Mapper(componentModel = "spring")
public interface AdminMapper {

    AdminDTO toDTO(Admin admin);
    List<AdminDTO> toDTO(List<Admin> admins);

    
    Admin toEntity(AdminDTO dto);
    List<Admin> toEntities(List<AdminDTO> dtos);

   


}
