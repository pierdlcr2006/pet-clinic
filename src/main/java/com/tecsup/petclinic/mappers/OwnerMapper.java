package com.tecsup.petclinic.mappers;

import com.tecsup.petclinic.dtos.OwnerDTO;
import com.tecsup.petclinic.entities.Owner;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class OwnerMapper {

    private final PetMapper petMapper;

    public Owner mapToEntity(OwnerDTO dto) {
        if (dto == null) return null;

        Owner owner = new Owner();
        owner.setId(dto.getId());
        owner.setFirstName(dto.getFirstName());
        owner.setLastName(dto.getLastName());
        owner.setAddress(dto.getAddress());
        owner.setCity(dto.getCity());
        owner.setTelephone(dto.getTelephone());

        return owner;
    }

    public OwnerDTO mapToDto(Owner entity) {
        if (entity == null) return null;

        OwnerDTO ownerDTO = new OwnerDTO();
        ownerDTO.setId(entity.getId());
        ownerDTO.setFirstName(entity.getFirstName());
        ownerDTO.setLastName(entity.getLastName());
        ownerDTO.setAddress(entity.getAddress());
        ownerDTO.setCity(entity.getCity());
        ownerDTO.setTelephone(entity.getTelephone());

        if (entity.getPets() != null) {
            ownerDTO.setPets(
                    entity.getPets()
                            .stream()
                            .map(petMapper::mapToDto)
                            .collect(Collectors.toList())
            );
        }

        return ownerDTO;
    }
}
