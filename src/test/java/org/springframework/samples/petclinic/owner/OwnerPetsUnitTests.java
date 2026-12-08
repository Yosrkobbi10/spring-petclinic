package org.springframework.samples.petclinic.owner;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class OwnerPetsUnitTests {

    @Test
    void addPetToOwner() {
        Owner owner = new Owner();
        Pet pet = new Pet();
        pet.setName("Rex");

        owner.addPet(pet);

        assertThat(owner.getPets()).hasSize(1);
        assertThat(owner.getPet("Rex")).isNotNull();
    }

    @Test
    void newOwnerHasNoPets() {
        assertThat(new Owner().getPets()).isEmpty();
    }
}
