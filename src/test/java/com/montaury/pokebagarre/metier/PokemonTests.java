package com.montaury.pokebagarre.metier;

import com.montaury.pokebagarre.metier.Pokemon;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

class PokemonTests {
    @Test
    void premier_serait_vainqueur_avec_meilleur_attaque() {
        // GIVEN
        Pokemon pokemon1 = new Pokemon("Toni", "",new Stats(150, 145));
        Pokemon pokemon2 = new Pokemon("Clément", "",new Stats(100, 2));

        // WHEN
        Boolean resultat = pokemon1.estVainqueurContre(pokemon2);

        // THEN
        assertThat(resultat).isEqualTo(true);
    }

    @Test
    void second_serait_vainqueur_avec_meilleur_attaque() {
        // GIVEN
        Pokemon pokemon1 = new Pokemon("Toni", "",new Stats(2, 145));
        Pokemon pokemon2 = new Pokemon("Clément", "",new Stats(100, 2));

        // WHEN
        Boolean resultat = pokemon2.estVainqueurContre(pokemon1);
        // THEN
        assertThat(resultat).isEqualTo(true);
    }

    @Test
    void premier_serait_vainqueur_avec_attaque_et_defense_egales() {
        // GIVEN
        Pokemon pokemon1 = new Pokemon("Toni", "",new Stats(100, 100));
        Pokemon pokemon2 = new Pokemon("Clément", "",new Stats(100, 100));

        // WHEN
        Boolean resultat = pokemon1.estVainqueurContre(pokemon2);
        // THEN
        assertThat(resultat).isEqualTo(true);
    }

    @Test
    void premier_serait_vainqueur_avec_attaque_egale_et_meilleur_defense() {
        // GIVEN
        Pokemon pokemon1 = new Pokemon("Toni", "",new Stats(100, 150));
        Pokemon pokemon2 = new Pokemon("Clément", "",new Stats(100, 100));

        // WHEN
        Boolean resultat = pokemon1.estVainqueurContre(pokemon2);
        // THEN
        assertThat(resultat).isEqualTo(true);
    }

    @Test
    void second_serait_vainqueur_avec_attaque_egale_et_meilleur_defense() {
        // GIVEN
        Pokemon pokemon1 = new Pokemon("Toni", "",new Stats(100, 100));
        Pokemon pokemon2 = new Pokemon("Clément", "",new Stats(100, 150));

        // WHEN
        Boolean resultat = pokemon2.estVainqueurContre(pokemon1);
        // THEN
        assertThat(resultat).isEqualTo(true);
    }
}

