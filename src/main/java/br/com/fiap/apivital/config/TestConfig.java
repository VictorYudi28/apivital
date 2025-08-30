package br.com.fiap.apivital.config;

import br.com.fiap.apivital.entity.Fruta;
import br.com.fiap.apivital.repository.FrutaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Arrays;
import java.util.List;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private FrutaRepository frutaRepository;

    @Override
    public void run(String... args) throws Exception {

        Fruta f1 = new Fruta(null, "Maçã", "52", "C", 0.15);
        Fruta f2 = new Fruta(null, "Banana", "89", "B6", 0.12);
        Fruta f3 = new Fruta(null, "Laranja", "47", "C", 0.20);
        Fruta f4 = new Fruta(null, "Morango", "33", "C", 0.05);
        Fruta f5 = new Fruta(null, "Abacaxi", "50", "C", 1.00);
        Fruta f6 = new Fruta(null, "Uva", "69", "K", 0.02);
        Fruta f7 = new Fruta(null, "Manga", "60", "A", 0.25);
        Fruta f8 = new Fruta(null, "Kiwi", "41", "C", 0.08);
        Fruta f9 = new Fruta(null, "Pera", "57", "C", 0.18);
        Fruta f10 = new Fruta(null, "Melancia", "30", "A", 2.50);
        Fruta f11 = new Fruta(null, "Ameixa", "46", "C", 0.07);
        Fruta f12 = new Fruta(null, "Caju", "43", "C", 0.15);
        Fruta f13 = new Fruta(null, "Carambola", "31", "C", 0.25);
        Fruta f14 = new Fruta(null, "Goiaba", "68", "C", 0.20);
        Fruta f15 = new Fruta(null, "Mamão", "43", "A", 0.30);
        Fruta f16 = new Fruta(null, "Maracujá", "97", "C", 0.18);
        Fruta f17 = new Fruta(null, "Pêssego", "39", "A", 0.12);
        Fruta f18 = new Fruta(null, "Framboesa", "52", "C", 0.04);
        Fruta f19 = new Fruta(null, "Mirtilo", "57", "C", 0.02);
        Fruta f20 = new Fruta(null, "Cereja", "50", "C", 0.01);

        List<Fruta> frutas = Arrays.asList(
                new Fruta(null, "Maçã", "52", "C", 0.15),
                new Fruta(null, "Banana", "89", "B6", 0.12),
                new Fruta(null, "Laranja", "47", "C", 0.20),
                new Fruta(null, "Morango", "33", "C", 0.05),
                new Fruta(null, "Abacaxi", "50", "C", 1.00),
                new Fruta(null, "Uva", "69", "K", 0.02),
                new Fruta(null, "Manga", "60", "A", 0.25),
                new Fruta(null, "Kiwi", "41", "C", 0.08),
                new Fruta(null, "Pera", "57", "C", 0.18),
                new Fruta(null, "Melancia", "30", "A", 2.50),
                new Fruta(null, "Ameixa", "46", "C", 0.07),
                new Fruta(null, "Caju", "43", "C", 0.15),
                new Fruta(null, "Carambola", "31", "C", 0.25),
                new Fruta(null, "Goiaba", "68", "C", 0.20),
                new Fruta(null, "Mamão", "43", "A", 0.30),
                new Fruta(null, "Maracujá", "97", "C", 0.18),
                new Fruta(null, "Pêssego", "39", "A", 0.12),
                new Fruta(null, "Framboesa", "52", "C", 0.04),
                new Fruta(null, "Mirtilo", "57", "C", 0.02),
                new Fruta(null, "Cereja", "50", "C", 0.01)
        );

        frutaRepository.saveAll(frutas);

    }
}
