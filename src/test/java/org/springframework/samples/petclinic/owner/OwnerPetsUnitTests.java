package org.springframework.samples.petclinic.owner;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class OwnerPetsUnitTests {

    @Test
    void newOwnerHasNoPets() {
        assertThat(new Owner().getPets()).isEmpty();
    }

    @Test
    void addPetToOwner() {
        Owner owner = new Owner();
        Pet pet = new Pet();
        pet.setName("Rex");

        owner.addPet(pet);

        assertThat(owner.getPets()).hasSize(1);
        assertThat(owner.getPet("Rex")).isSameAs(pet);
    }

    @Test
    void addPetIgnoresNullAndDuplicates() {
        Owner owner = new Owner();
        Pet pet = new Pet();
        pet.setName("Rex");

        owner.addPet(null);
        owner.addPet(pet);
        owner.addPet(pet);

        assertThat(owner.getPets()).hasSize(1);
    }

    @Test
    void findPetById() {
        Owner owner = new Owner();
        Pet pet = new Pet();
        pet.setId(7);
        pet.setName("Rex");
        owner.addPet(pet);

        assertThat(owner.getPet(7)).isSameAs(pet);
        assertThat(owner.getPet(8)).isNull();
    }

    @Test
    void findPetByNameIgnoresCaseAndUnknownNames() {
        Owner owner = new Owner();
        Pet pet = new Pet();
        pet.setName("Rex");
        owner.addPet(pet);

        assertThat(owner.getPet("rex")).isSameAs(pet);
        assertThat(owner.getPet("Medor")).isNull();
    }

    @Test
    void ownerGettersAndSetters() {
        Owner owner = new Owner();
        owner.setAddress("1 rue de Carthage");
        owner.setCity("Tunis");
        owner.setTelephone("0123456789");

        assertThat(owner.getAddress()).isEqualTo("1 rue de Carthage");
        assertThat(owner.getCity()).isEqualTo("Tunis");
        assertThat(owner.getTelephone()).isEqualTo("0123456789");
    }
}
