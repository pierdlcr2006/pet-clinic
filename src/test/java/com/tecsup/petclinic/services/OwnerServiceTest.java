package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.OwnerDTO;
import com.tecsup.petclinic.entities.Owner;
import com.tecsup.petclinic.exceptions.OwnerNotFoundException;
import com.tecsup.petclinic.mappers.OwnerMapper;
import com.tecsup.petclinic.mappers.PetMapper;
import com.tecsup.petclinic.repositories.OwnerRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
@Slf4j
class OwnerServiceTest {

    @Mock
    private OwnerRepository ownerRepository;

    @Spy
    private OwnerMapper ownerMapper = new OwnerMapper(new PetMapper());

    @InjectMocks
    private OwnerServiceImpl ownerService;

    @Test
    void testCreateOwner() {
        OwnerDTO input = OwnerDTO.builder()
                .firstName("John")
                .lastName("Doe")
                .address("742 Evergreen Terrace")
                .city("Springfield")
                .telephone("123456789")
                .build();

        Owner saved = new Owner(1, "John", "Doe", "742 Evergreen Terrace", "Springfield", "123456789", new ArrayList<>());

        Mockito.when(ownerRepository.save(Mockito.any(Owner.class))).thenReturn(saved);

        OwnerDTO result = ownerService.create(input);

        assertNotNull(result.getId());
        assertEquals(saved.getFirstName(), result.getFirstName());
        assertEquals(saved.getCity(), result.getCity());
        Mockito.verify(ownerRepository).save(Mockito.any(Owner.class));
    }

    @Test
    void testUpdateOwner() {
        OwnerDTO input = OwnerDTO.builder()
                .id(5)
                .firstName("Alice")
                .lastName("Wonderland")
                .address("Down The Rabbit Hole")
                .city("Wonder City")
                .telephone("555555555")
                .build();

        Owner updated = new Owner(5, "Alice", "Wonderland", "Down The Rabbit Hole", "Wonder City", "555555555", new ArrayList<>());

        Mockito.when(ownerRepository.save(Mockito.any(Owner.class))).thenReturn(updated);

        OwnerDTO result = ownerService.update(input);

        assertEquals(updated.getId(), result.getId());
        assertEquals(updated.getFirstName(), result.getFirstName());
        Mockito.verify(ownerRepository).save(Mockito.any(Owner.class));
    }

    @Test
    void testFindOwnerById() {
        Owner existing = new Owner(10, "Bruce", "Wayne", "1007 Mountain Drive", "Gotham", "999999999", new ArrayList<>());

        Mockito.when(ownerRepository.findById(10)).thenReturn(Optional.of(existing));

        OwnerDTO result;
        try {
            result = ownerService.findById(10);
        } catch (OwnerNotFoundException e) {
            fail("Owner should be found: " + e.getMessage());
            return;
        }

        assertEquals(existing.getLastName(), result.getLastName());
        assertEquals(existing.getCity(), result.getCity());
        Mockito.verify(ownerRepository).findById(10);
    }

    @Test
    void testFindOwnersByLastName() {
        Owner ownerOne = new Owner(21, "Clark", "Kent", "344 Clinton Street", "Metropolis", "111111111", new ArrayList<>());
        Owner ownerTwo = new Owner(22, "Jonathan", "Kent", "Rural Route 3", "Smallville", "222222222", new ArrayList<>());
        List<Owner> owners = List.of(ownerOne, ownerTwo);

        Mockito.when(ownerRepository.findByLastName("Kent")).thenReturn(owners);

        List<OwnerDTO> results = ownerService.findByLastName("Kent");

        assertEquals(owners.size(), results.size());
        assertTrue(results.stream().allMatch(dto -> "Kent".equals(dto.getLastName())));
        Mockito.verify(ownerRepository).findByLastName("Kent");
    }

    @Test
    void testDeleteOwner() {
        Owner existing = new Owner(30, "Diana", "Prince", "Themyscira", "Themyscira", "333333333", new ArrayList<>());

        Mockito.when(ownerRepository.findById(30)).thenReturn(Optional.of(existing));

        assertDoesNotThrow(() -> ownerService.delete(30));

        Mockito.verify(ownerRepository).findById(30);
        Mockito.verify(ownerRepository).delete(Mockito.argThat(owner -> owner.getId().equals(existing.getId())));
    }

    @Test
    void testFindOwnerByIdNotFound() {
        Mockito.when(ownerRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(OwnerNotFoundException.class, () -> ownerService.findById(99));

        Mockito.verify(ownerRepository).findById(99);
    }
}
