package br.com.escalator.qa;

import br.com.escalator.service.GeradorDeLicks;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Auditoria musical dos licks fixos: compasso, escala, efeitos e títulos. */
class LicksAuditoriaTest {

    private static final int[] CORDAS_ABERTAS = {4, 11, 7, 2, 9, 4}; // E B G D A E
    private static final Set<Integer> PENTA_AM = Set.of(9, 0, 2, 4, 7); // A C D E G

    @Test
    void todosOsCompassosFechamEmQuatroQuartos() {
        for (GeradorDeLicks.Lick lick : GeradorDeLicks.listar()) {
            List<GeradorDeLicks.CompassoDados> compassos = GeradorDeLicks.compassosDe(lick.id());
            for (GeradorDeLicks.CompassoDados compasso : compassos) {
                assertEquals(16.0, compasso.golpes().stream()
                        .mapToDouble(GeradorDeLicks.GolpeDados::unidades)
                        .sum(), 0.001, lick.id() + " - compasso " + compasso.numero());
            }
        }
    }

    @Test
    void titulosDaTabSaoSempreLickN() {
        for (GeradorDeLicks.Lick lick : GeradorDeLicks.listar()) {
            assertTrue(lick.titulo().matches("Lick (?:[1-9]|10)"), lick.id() + ": " + lick.titulo());
            assertTrue(lick.alphaTex().startsWith("\\title \"" + lick.titulo() + "\"\n"),
                    lick.id() + " - titulo do alphaTex");
        }
    }

    @Test
    void cadaLickFicaNoGrupoDaSuaEscala() {
        assertEquals(1, GeradorDeLicks.listarPorModo(GeradorDeLicks.MODO_MENOR_HARMONICA).size());
        assertEquals(3, GeradorDeLicks.listarPorModo(GeradorDeLicks.MODO_PENTA_M7).size());
        assertEquals(3, GeradorDeLicks.listarPorModo(GeradorDeLicks.MODO_ZAKK_WYLDE).size());
        assertEquals(10, GeradorDeLicks.listarPorModo(GeradorDeLicks.MODO_BLUES_HOT_LICKS).size());
        assertEquals(6, GeradorDeLicks.listarPorModo(GeradorDeLicks.MODO_HEAVY_80S).size());
        assertEquals(5, GeradorDeLicks.listarPorModo(GeradorDeLicks.MODO_ARPEJOS_EM).size());
        assertEquals(GeradorDeLicks.MODO_MENOR_HARMONICA,
                GeradorDeLicks.buscar(GeradorDeLicks.LICK_FRIGIO_DOMINANTE).modo());
        for (String id : List.of(GeradorDeLicks.LICK_PENTA_BLUESY,
                GeradorDeLicks.LICK_PENTA_ZW, GeradorDeLicks.LICK_PENTA_03)) {
            assertEquals(GeradorDeLicks.MODO_PENTA_M7, GeradorDeLicks.buscar(id).modo());
        }
        for (String id : List.of(GeradorDeLicks.LICK_ZW_1, GeradorDeLicks.LICK_ZW_2,
                GeradorDeLicks.LICK_ZW_3)) {
            assertEquals(GeradorDeLicks.MODO_ZAKK_WYLDE, GeradorDeLicks.buscar(id).modo());
            assertEquals("", GeradorDeLicks.buscar(id).referencia());
            assertEquals("Em/G", GeradorDeLicks.buscar(id).tonica());
            assertTrue(GeradorDeLicks.buscar(id).notasFormatadas().startsWith("[E,"),
                    id + " deve exibir a tonica E no braco");
        }
        for (String id : List.of(GeradorDeLicks.LICK_BHL_1, GeradorDeLicks.LICK_BHL_2,
                GeradorDeLicks.LICK_BHL_3, GeradorDeLicks.LICK_BHL_4,
                GeradorDeLicks.LICK_BHL_5, GeradorDeLicks.LICK_BHL_6,
                GeradorDeLicks.LICK_BHL_7, GeradorDeLicks.LICK_BHL_8,
                GeradorDeLicks.LICK_BHL_9, GeradorDeLicks.LICK_BHL_10)) {
            assertEquals(GeradorDeLicks.MODO_BLUES_HOT_LICKS, GeradorDeLicks.buscar(id).modo());
            assertEquals("", GeradorDeLicks.buscar(id).referencia());
            assertEquals("Em/G", GeradorDeLicks.buscar(id).tonica());
            assertTrue(GeradorDeLicks.buscar(id).notasFormatadas().startsWith("[E,"),
                    id + " deve exibir a tonica E no braco");
        }
        for (String id : List.of(GeradorDeLicks.LICK_H80_1, GeradorDeLicks.LICK_H80_2,
                GeradorDeLicks.LICK_H80_3, GeradorDeLicks.LICK_H80_4,
                GeradorDeLicks.LICK_H80_5, GeradorDeLicks.LICK_H80_6)) {
            assertEquals(GeradorDeLicks.MODO_HEAVY_80S, GeradorDeLicks.buscar(id).modo());
            assertEquals("", GeradorDeLicks.buscar(id).referencia());
            assertEquals("Em/G", GeradorDeLicks.buscar(id).tonica());
            assertTrue(GeradorDeLicks.buscar(id).notasFormatadas().startsWith("[E,"),
                    id + " deve exibir a tonica E no braco");
        }
        for (String id : List.of(GeradorDeLicks.LICK_ARPEJOS_EM_1, GeradorDeLicks.LICK_ARPEJOS_EM_2,
                GeradorDeLicks.LICK_ARPEJOS_EM_3, GeradorDeLicks.LICK_ARPEJOS_EM_4,
                GeradorDeLicks.LICK_ARPEJOS_EM_5)) {
            assertEquals(GeradorDeLicks.MODO_ARPEJOS_EM, GeradorDeLicks.buscar(id).modo());
            assertEquals("", GeradorDeLicks.buscar(id).referencia());
            assertEquals("Em/G", GeradorDeLicks.buscar(id).tonica());
            assertTrue(GeradorDeLicks.buscar(id).notasFormatadas().startsWith("[E,"),
                    id + " deve exibir a tonica E no braco");
        }
    }

    @Test
    void notasDaPentatonicaRespeitamAmComPassagemDocumentadaNoLick03() {
        for (String id : List.of(GeradorDeLicks.LICK_PENTA_BLUESY,
                GeradorDeLicks.LICK_PENTA_ZW, GeradorDeLicks.LICK_PENTA_03)) {
            GeradorDeLicks.Lick lick = GeradorDeLicks.buscar(id);
            assertNotNull(lick, id);
            int notas = 0;
            for (GeradorDeLicks.CompassoDados compasso : GeradorDeLicks.compassosDe(id)) {
                for (GeradorDeLicks.GolpeDados golpe : compasso.golpes()) {
                    for (GeradorDeLicks.NotaDados nota : golpe.notas()) {
                        int classe = (CORDAS_ABERTAS[nota.corda() - 1] + nota.traste()) % 12;
                        // O PDF traz G(8) = D# como passagem cromatica pontual no
                        // Lick 03 (X=257,2 da pagina 2), entre G(7) e G(5).
                        boolean passagemDocumentada = GeradorDeLicks.LICK_PENTA_03.equals(id)
                                && nota.corda() == 3 && nota.traste() == 8;
                        assertTrue(PENTA_AM.contains(classe) || passagemDocumentada,
                                () -> id + " tem nota fora da pentatonica: corda "
                                        + nota.corda() + " casa " + nota.traste());
                        notas++;
                    }
                }
            }
            assertTrue(notas > 0, id);
        }
    }

    @Test
    void notasDoGrupoZakkWyldeRespeitamAsExcecoesDocumentadas() {
        Map<String, Set<String>> excecoes = Map.of(
                GeradorDeLicks.LICK_ZW_1, Set.of("2:12", "3:15"),
                GeradorDeLicks.LICK_ZW_2, Set.of("2:12", "4:9"),
                GeradorDeLicks.LICK_ZW_3, Set.of("1:14"));

        for (Map.Entry<String, Set<String>> entry : excecoes.entrySet()) {
            String id = entry.getKey();
            int notas = 0;
            for (GeradorDeLicks.CompassoDados compasso : GeradorDeLicks.compassosDe(id)) {
                for (GeradorDeLicks.GolpeDados golpe : compasso.golpes()) {
                    for (GeradorDeLicks.NotaDados nota : golpe.notas()) {
                        int classe = (CORDAS_ABERTAS[nota.corda() - 1] + nota.traste()) % 12;
                        boolean documentada = entry.getValue()
                                .contains(nota.corda() + ":" + nota.traste());
                        assertTrue(PENTA_AM.contains(classe) || documentada,
                                () -> id + " tem nota fora da pentatonica sem excecao: corda "
                                        + nota.corda() + " casa " + nota.traste());
                        notas++;
                    }
                }
            }
            assertTrue(notas > 0, id);
        }
    }

    @Test
    void efeitosDoGrupoZakkWyldeSaoOsDoAscii() {
        GeradorDeLicks.Lick zw1 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_ZW_1);
        assertEquals(3, GeradorDeLicks.compassosDe(zw1.id()).size());
        assertEquals(4, contar(zw1.alphaTex(), "{ b (0 4) }"),
                "dois bends em B(15) e um bend em G(14)");
        assertEquals(4, contar(zw1.alphaTex(), "{ h }"));
        assertTrue(zw1.alphaTex().contains("15.2{ b (0 4) }"));
        assertTrue(zw1.alphaTex().contains("12.1 15.1"));
        assertTrue(zw1.alphaTex().contains(
                        ":16 { tu 3 } 12.1{ h } 15.1{ h } 12.1 :8 15.2 12.1 15.2{ b (0 4) }"),
                "as figuras do sistema 1: colcheias e tercina de semicolcheias em 12h15h12");
        assertTrue(zw1.alphaTex().contains(
                        ":8 { tu 3 } 12.1 15.2{ h } 12.2 14.3{ b (0 4) }"),
                "o sistema 2 inteiro é tocado em colcheias de tercina");
        assertTrue(zw1.alphaTex().contains(":4 14.3{ b (0 4) } :8 12.3 14.4 :2 12.3"),
                "o sistema 3 abre com bend em G(14) em semínima e fecha em eighth, eighth e half");
        List<GeradorDeLicks.CompassoDados> compassosZw1 = GeradorDeLicks.compassosDe(zw1.id());
        assertEquals(9, compassosZw1.get(0).golpes().size());
        assertEquals("3", compassosZw1.get(0).golpes().get(3).tuplet());
        assertEquals(2.0 / 3.0, compassosZw1.get(0).golpes().get(3).unidades(), 0.001);
        assertEquals(2.0, compassosZw1.get(0).golpes().get(8).unidades(), 0.001);
        assertEquals(12, compassosZw1.get(1).golpes().size());
        assertEquals("3", compassosZw1.get(1).tuplet());
        for (GeradorDeLicks.GolpeDados golpe : compassosZw1.get(1).golpes()) {
            assertEquals(4.0 / 3.0, golpe.unidades(), 0.001);
        }
        assertEquals(List.of(4.0, 2.0, 2.0, 8.0), compassosZw1.get(2).golpes().stream()
                .map(GeradorDeLicks.GolpeDados::unidades).toList());

        GeradorDeLicks.Lick zw2 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_ZW_2);
        List<GeradorDeLicks.CompassoDados> compassosZw2 = GeradorDeLicks.compassosDe(zw2.id());
        assertEquals(2, compassosZw2.size());
        assertEquals(16, compassosZw2.get(0).golpes().size());
        assertEquals(14, compassosZw2.get(1).golpes().size());
        assertEquals(1, contar(zw2.alphaTex(), "{ sl }"));
        assertTrue(zw2.alphaTex().contains("7.3{ sl } 9.3"));
        assertTrue(zw2.alphaTex().contains("7.4 5.4 7.5 5.5 :8 7.3{ sl } 9.3"),
                "o final do segundo compasso desce por D e A, não por B");

        GeradorDeLicks.Lick zw3 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_ZW_3);
        List<GeradorDeLicks.CompassoDados> compassosZw3 = GeradorDeLicks.compassosDe(zw3.id());
        assertEquals(2, compassosZw3.size());
        assertEquals(3, contar(zw3.alphaTex(), "{ h }"));
        assertEquals(1, contar(zw3.alphaTex(), "{ t h }"),
                "o destino da ligadura divide o bloco de propriedades com o pull-off");
        assertEquals(1, contar(zw3.alphaTex(), "{ sl }"));
        assertEquals(1, contar(zw3.alphaTex(), "{ t v }"),
                "a última D(14) soma o tempo da anterior e leva vibrato");
        assertEquals(1, contar(zw3.alphaTex(), "{ v }"),
                "o B(17) longo do primeiro compasso leva vibrato");
        assertFalse(zw3.alphaTex().contains("-17.1"),
                "o prefixo '-' vira casa negativa no alphaTex 1.8.4");
        assertFalse(zw3.alphaTex().contains("-14.4"),
                "o prefixo '-' vira casa negativa no alphaTex 1.8.4");
        assertFalse(zw3.alphaTex().contains("{t}{h}"),
                "o alphaTex 1.8.4 aceita um unico bloco de propriedades por nota (AT205)");
        assertTrue(zw3.alphaTex().contains(
                        ":4 17.1{ b (0 4 4 0) } { d } :16 17.1{ t h } 15.1 :4 17.2{ v }"),
                "bend release no 17 ligado, quarto pontuado, e vibrato no B(17)");
        assertTrue(zw3.alphaTex().contains("17.1{ t h }"),
                "o destino da ligadura usa t e divide o bloco com o pull-off");
        assertTrue(zw3.alphaTex().contains(":4 17.2{ v }"),
                "B(17) fica na região de oitava da segunda corda, não na primeira");
        assertFalse(zw3.alphaTex().contains("17.2{ b"),
                "o último compasso não tem bend: o 17 do compasso 2 é, na verdade, 15");
        assertTrue(zw3.alphaTex().contains("14.1 15.2 14.1 15.2 14.3{ sl } 12.3 14.4"),
                "o último compasso desce 14-15-14-15 antes do slide 14s12");
        assertTrue(zw3.alphaTex().contains(":4 14.4{ t v }"),
                "última D(14) soma tempo da anterior com ligadura e vibrato");
        assertEquals(List.of(0, 4, 4, 0),
                compassosZw3.get(0).golpes().get(0).notas().get(0).bendPontos(),
                "bend release sobe, sustenta no topo e volta ao valor de origem");
        assertTrue(compassosZw3.get(0).golpes().get(0).notas().get(0).tie());
        assertFalse(compassosZw3.get(0).golpes().get(0).notas().get(0).vibrato());
        assertTrue(compassosZw3.get(0).golpes().get(3).notas().get(0).vibrato(),
                "B(17) do primeiro compasso tem vibrato");
        assertEquals(2, compassosZw3.get(0).golpes().get(3).notas().get(0).corda());
        assertEquals(17, compassosZw3.get(0).golpes().get(3).notas().get(0).traste());
        for (int i = 4; i < 7; i++) {
            assertEquals("3", compassosZw3.get(0).golpes().get(i).tuplet());
            assertEquals(4.0 / 3.0, compassosZw3.get(0).golpes().get(i).unidades(), 0.001);
        }
        assertEquals(10, compassosZw3.get(1).golpes().size());
        for (int i = 0; i < 9; i++) {
            assertEquals("3", compassosZw3.get(1).golpes().get(i).tuplet());
            assertEquals(4.0 / 3.0, compassosZw3.get(1).golpes().get(i).unidades(), 0.001);
        }
        assertEquals(4.0 / 3.0, compassosZw3.get(1).golpes().get(8).unidades(), 0.001);
        assertEquals(4.0, compassosZw3.get(1).golpes().get(9).unidades(), 0.001);
        assertFalse(compassosZw3.get(1).golpes().get(9).parens());
        var penultimoBend = compassosZw3.get(1).golpes().get(3).notas().get(0);
        assertEquals(2, penultimoBend.corda());
        assertEquals(15, penultimoBend.traste(),
                "o último compasso não tem 17: a nota é B(15), sem bend");
        assertTrue(penultimoBend.bendPontos().isEmpty());
        var notaFinal = compassosZw3.get(1).golpes().get(9).notas().get(0);
        assertEquals(4, notaFinal.corda());
        assertEquals(14, notaFinal.traste());
        assertTrue(notaFinal.tieDestino());
        assertTrue(notaFinal.vibrato(), "vibrato na D(14) final, como no arquivo de referência");
    }

    @Test
    void bluesyTemQuatroGruposDeTercinaEBendFullFinalNaCasa8() {
        GeradorDeLicks.Lick bluesy = GeradorDeLicks.buscar(GeradorDeLicks.LICK_PENTA_BLUESY);
        List<GeradorDeLicks.CompassoDados> compassos = GeradorDeLicks.compassosDe(bluesy.id());
        assertEquals(2, compassos.size());

        GeradorDeLicks.CompassoDados primeiro = compassos.get(0);
        assertEquals("3", primeiro.tuplet());
        assertEquals(12, primeiro.golpes().size());
        for (GeradorDeLicks.GolpeDados golpe : primeiro.golpes()) {
            assertEquals(4.0 / 3.0, golpe.unidades(), 0.001);
            assertEquals(1, golpe.notas().size());
        }
        assertFalse(bluesy.alphaTex().contains(" r "), "Bluesy nao tem pausas");

        GeradorDeLicks.CompassoDados segundo = compassos.get(1);
        assertEquals(1, segundo.golpes().size());
        assertEquals(16.0, segundo.golpes().get(0).unidades(), 0.001);
        assertEquals(1, segundo.golpes().get(0).notas().size());
        GeradorDeLicks.NotaDados nota = segundo.golpes().get(0).notas().get(0);
        assertEquals(2, nota.corda());
        assertEquals(8, nota.traste());
        assertTrue(nota.bendFull());
        assertTrue(bluesy.alphaTex().contains(":8 { tu 3 }"));
        assertTrue(bluesy.alphaTex().contains(":1 8.2{ b (0 4) }"));
        assertEquals(5, contar(bluesy.alphaTex(), "{ b (0 4) }"));
        assertEquals("Frase bluesy, muito usada no rock clássico e heavy tradicional.",
                bluesy.referencia());
    }

    @Test
    void zwTemDoisCompassosDeTercinaSemPausasENotaLaNaQuartaCorda() {
        GeradorDeLicks.Lick zw = GeradorDeLicks.buscar(GeradorDeLicks.LICK_PENTA_ZW);
        List<GeradorDeLicks.CompassoDados> compassos = GeradorDeLicks.compassosDe(zw.id());
        assertEquals(3, compassos.size());
        assertEquals("3", compassos.get(0).tuplet());
        assertEquals("3", compassos.get(1).tuplet());
        assertNull(compassos.get(2).tuplet());
        assertEquals(12, compassos.get(0).golpes().size());
        assertEquals(12, compassos.get(1).golpes().size());
        assertEquals(1, compassos.get(2).golpes().size());
        GeradorDeLicks.NotaDados finalDa = compassos.get(2).golpes().get(0).notas().get(0);
        assertEquals(4, finalDa.corda());
        assertEquals(7, finalDa.traste()); // D7 = Lá
        assertEquals(16.0, compassos.get(2).golpes().get(0).unidades(), 0.001);
        assertFalse(zw.alphaTex().contains(" r "), "ZW nao tem pausas");
        assertTrue(zw.alphaTex().contains(":8 { tu 3 }"));
        assertEquals("Frase estilo ZW (Zakk Wylde) no primeiro shape da penta de Am.",
                zw.referencia());
    }

    @Test
    void lick03TemNotasEFeitosDoPdf() {
        GeradorDeLicks.Lick lick03 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_PENTA_03);
        List<GeradorDeLicks.CompassoDados> compassos = GeradorDeLicks.compassosDe(lick03.id());
        assertEquals(2, compassos.size());
        List<GeradorDeLicks.GolpeDados> golpes = compassos.get(0).golpes();
        assertEquals(14, golpes.size());
        assertEquals(2.0, golpes.get(0).unidades(), 0.001);
        assertEquals(3, golpes.get(0).notas().get(0).corda());
        assertEquals(7, golpes.get(0).notas().get(0).traste());
        assertTrue(golpes.get(0).notas().get(0).bendFull(), "bend full na primeira nota G(7)");
        for (int i = 1; i <= 12; i++) {
            assertEquals(1.0, golpes.get(i).unidades(), 0.001, "golpe " + i);
        }
        assertEquals(2.0, golpes.get(13).unidades(), 0.001);
        assertEquals(2, golpes.get(13).notas().size());
        assertEquals(1, compassos.get(1).golpes().size());
        assertEquals(16.0, compassos.get(1).golpes().get(0).unidades(), 0.001);
        assertEquals(4, compassos.get(1).golpes().get(0).notas().get(0).corda());
        assertEquals(7, compassos.get(1).golpes().get(0).notas().get(0).traste());

        assertTrue(golpes.get(3).notas().get(0).pullOff(), "pull-off em B(8)");
        assertTrue(golpes.get(7).notas().get(0).pullOff(), "pull-off em G(8)");
        assertTrue(golpes.get(8).notas().get(0).pullOff(), "pull-off em G(7)");
        assertFalse(golpes.get(4).notas().get(0).pullOff());
        assertFalse(golpes.get(9).notas().get(0).pullOff());

        String texto = lick03.alphaTex();
        assertTrue(texto.contains("7.3{ b (0 4) }"), "bend full na primeira nota G(7)");
        assertFalse(texto.contains("5.2{ b (0 4) }"), "nao ha bend em B(5)");
        assertTrue(texto.contains("8.2{ h } 5.2"), "pull-off B(8)->B(5)");
        assertTrue(texto.contains("8.3{ h } 7.3{ h } 5.3"), "pull-offs G(8)->G(7)->G(5)");
        assertTrue(texto.contains("8.3"), "passagem G(8) do PDF");
        assertFalse(texto.contains(" r "), "Lick 03 nao tem pausas");
        assertEquals("", lick03.referencia());
    }

    @Test
    void alphaTexDoLick03UsaAsDuracoesDoModelo() {
        GeradorDeLicks.Lick lick03 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_PENTA_03);
        String alphaTex = lick03.alphaTex();
        String primeiroCompasso = alphaTex.split("\\|")[0];

        // 1 colcheia (2 unidades) + 12 semicolcheias + acorde em colcheia.
        assertTrue(primeiroCompasso.contains(":8 7.3{ b (0 4) } :16 5.2"), primeiroCompasso);
        assertTrue(primeiroCompasso.contains("7.4 :8 (5.2 5.3 )"), primeiroCompasso);
        assertEquals(2, contar(primeiroCompasso, ":8 "));
        assertEquals(1, contar(primeiroCompasso, ":16 "));

        int inicioSemicolcheias = primeiroCompasso.indexOf(":16 ") + 4;
        int fimSemicolcheias = primeiroCompasso.indexOf(" :8 (");
        String notas = primeiroCompasso.substring(inicioSemicolcheias, fimSemicolcheias).trim();
        // As propriedades ficam dentro de um bloco ({ h }, { b (...) }); remove
        // o bloco antes de contar as notas para nao somar os espacos internos.
        String somenteNotas = notas.replaceAll("\\{[^}]*}", "").trim();
        assertEquals(12, somenteNotas.split("\\s+").length, notas);
        assertFalse(alphaTex.contains(" r "), "Lick 03 nao tem pausas");
    }

    @Test
    void tabsNaoContemMarcacaoDeBpm() {
        for (GeradorDeLicks.Lick lick : GeradorDeLicks.listar()) {
            for (String texto : List.of(lick.alphaTex(), lick.tablatura(), lick.referencia())) {
                assertFalse(texto.contains("{tempo"), lick.id());
                assertFalse(texto.contains("♩"), lick.id());
                assertFalse(texto.toLowerCase().contains("bpm"), lick.id());
            }
        }
    }

    @Test
    void alphaTexUsaUmUnicoBlocoDePropriedadesPorNota() {
        for (GeradorDeLicks.Lick lick : GeradorDeLicks.listar()) {
            assertFalse(lick.alphaTex().contains("}{"),
                    lick.id() + " - dois blocos seguidos falham com AT205 no alphaTab 1.8.4");
        }
    }

    @Test
    void referenciasNaoExibemRotuloTextosDoExemplo() {
        for (GeradorDeLicks.Lick lick : GeradorDeLicks.listar()) {
            assertFalse(lick.referencia().contains("Textos do exemplo"), lick.id());
        }
        assertFalse(GeradorDeLicks.buscar(GeradorDeLicks.LICK_PENTA_03)
                .referencia().contains("P.M."));
        assertFalse(GeradorDeLicks.buscar(GeradorDeLicks.LICK_PENTA_03)
                .referencia().contains("E-Gt"));
    }

    @Test
    void referenciasSaoDicasSemProveniencia() {
        assertEquals("", GeradorDeLicks.buscar(GeradorDeLicks.LICK_FRIGIO_DOMINANTE).referencia());
        assertEquals("", GeradorDeLicks.buscar(GeradorDeLicks.LICK_PENTA_03).referencia());
        List<String> termosDeProveniencia = List.of("fonte", "arquivo", "Guitar Pro", "faixa",
                "compasso", "PDF", "página");
        for (GeradorDeLicks.Lick lick : GeradorDeLicks.listar()) {
            String referencia = lick.referencia().toLowerCase();
            for (String termo : termosDeProveniencia) {
                assertFalse(referencia.contains(termo.toLowerCase()),
                        lick.id() + " nao deve registrar proveniencia: " + termo);
            }
        }
    }

    @Test
    void efeitosDoGrupoHeavy80sSaoOsDoPdf() {
        GeradorDeLicks.Lick h1 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_H80_1);
        assertEquals(2, GeradorDeLicks.compassosDe(h1.id()).size());
        assertTrue(h1.alphaTex().contains(":2 15.2{ b (0 4) v }"));
        assertTrue(h1.alphaTex().contains("17.1{ h } 12.1"));

        GeradorDeLicks.Lick h2 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_H80_2);
        assertEquals(3, GeradorDeLicks.compassosDe(h2.id()).size());
        assertTrue(h2.alphaTex().contains(":8 14.5 :2 12.3{ v }"));
        assertTrue(h2.alphaTex().contains(":1 14.4{ v }"));

        GeradorDeLicks.Lick h3 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_H80_3);
        assertEquals(2, GeradorDeLicks.compassosDe(h3.id()).size());
        assertTrue(h3.alphaTex().contains("16.2{ h } 13.2 15.3 13.2 17.2{ h } 14.2 16.3 14.2"));
        assertTrue(h3.alphaTex().contains(":4 17.1{ b (0 4) v }"));

        GeradorDeLicks.Lick h4 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_H80_4);
        assertEquals(4, GeradorDeLicks.compassosDe(h4.id()).size());
        assertEquals(4, contar(h4.alphaTex(), ":16 { tu 3 }"));
        assertTrue(h4.alphaTex().contains(":1 15.2{ b (0 4) v }"));

        GeradorDeLicks.Lick h5 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_H80_5);
        assertEquals(4, GeradorDeLicks.compassosDe(h5.id()).size());
        assertTrue(h5.alphaTex().contains("17.1{ h } 15.1{ h } 12.1"));
        assertTrue(h5.alphaTex().contains(":1 14.4{ v }"));

        GeradorDeLicks.Lick h6 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_H80_6);
        List<GeradorDeLicks.CompassoDados> compassosH6 = GeradorDeLicks.compassosDe(h6.id());
        assertEquals(5, compassosH6.size());
        assertTrue(compassosH6.get(0).golpes().get(0).notas().isEmpty(),
                "Lick 6 abre com pausa de mínima pontuada");
        assertTrue(compassosH6.get(0).golpes().get(0).ponto());
        assertTrue(h6.alphaTex().contains(":2 r { d } :8 17.2 15.1"));
        assertTrue(h6.alphaTex().contains(":8 10.2{ b (0 2 2 0) }"));
        assertTrue(h6.alphaTex().contains(":16 { tu 3 } 9.4{ h } 7.4 10.5"));
        assertTrue(h6.alphaTex().contains(":1 7.5{ v }"));
    }

    @Test
    void efeitosDoGrupoArpejosEmSaoOsDoPdf() {
        GeradorDeLicks.Lick a1 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_ARPEJOS_EM_1);
        assertEquals(2, GeradorDeLicks.compassosDe(a1.id()).size());
        assertTrue(a1.alphaTex().contains(":16 { tu 3 } 9.3 8.2 7.1 12.1{ h } 7.1 8.2"));
        assertTrue(a1.alphaTex().contains(":8 { tu 3 } 7.5 |\n:1 7.5{ t v }"));

        GeradorDeLicks.Lick a2 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_ARPEJOS_EM_2);
        assertEquals(1, GeradorDeLicks.compassosDe(a2.id()).size());
        assertTrue(a2.alphaTex().contains(":16 { tu 6 } 13.4 11.3{ h } 14.3 13.2 11.1 14.1"));
        assertTrue(a2.alphaTex().contains(":4 17.2{ v }"));

        GeradorDeLicks.Lick a3 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_ARPEJOS_EM_3);
        assertEquals(2, GeradorDeLicks.compassosDe(a3.id()).size());
        assertTrue(a3.alphaTex().contains("16.3{ sl } 12.3"));
        assertTrue(a3.alphaTex().contains(":16 { tu 6 } 14.3 15.3 14.3 12.3 14.4 12.4"));
        assertTrue(a3.alphaTex().contains(":4 9.3{ v }"));

        GeradorDeLicks.Lick a4 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_ARPEJOS_EM_4);
        assertEquals(2, GeradorDeLicks.compassosDe(a4.id()).size());
        assertTrue(a4.alphaTex().contains("10.2{ h } 8.2 9.3 11.2{ h } 8.2"));
        assertTrue(a4.alphaTex().contains(":8 { tu 3 } 9.4 8.4 7.4 :16 4.4 5.5 7.6 6.6 :2 7.6{ v }"));

        GeradorDeLicks.Lick a5 = GeradorDeLicks.buscar(GeradorDeLicks.LICK_ARPEJOS_EM_5);
        assertEquals(4, GeradorDeLicks.compassosDe(a5.id()).size());
        assertTrue(a5.alphaTex().contains(":32 12.2{ h } 13.2{ h } :16 12.2"));
        assertTrue(a5.alphaTex().contains("12.6 15.6 14.5 14.4 12.3 12.2 12.1 15.1 19.1"));
        assertTrue(a5.alphaTex().contains(":1 12.6{ v }"));
    }

    @Test
    void valoresDoDropdownSaoUnicosENaoColidemComPadroesExistentes() {
        List<String> valores = GeradorDeLicks.listar().stream()
                .map(GeradorDeLicks.Lick::padraoOpcao)
                .toList();
        assertEquals(28, valores.stream().distinct().count());

        Set<String> existentes = new HashSet<>();
        Arrays.stream(br.com.escalator.service.ModoMaior.values())
                .map(br.com.escalator.service.ModoMaior::padraoOpcao).forEach(existentes::add);
        Arrays.stream(br.com.escalator.service.PentatonicaM7.values())
                .map(br.com.escalator.service.PentatonicaM7::padraoOpcao).forEach(existentes::add);
        Arrays.stream(br.com.escalator.service.PentatonicaM6.values())
                .map(br.com.escalator.service.PentatonicaM6::padraoOpcao).forEach(existentes::add);
        Arrays.stream(br.com.escalator.service.ModoMenorHarmonica.values())
                .map(br.com.escalator.service.ModoMenorHarmonica::padraoOpcao).forEach(existentes::add);
        Arrays.stream(br.com.escalator.service.ModoMenorMelodica.values())
                .map(br.com.escalator.service.ModoMenorMelodica::padraoOpcao).forEach(existentes::add);

        assertTrue(existentes.stream().noneMatch(valores::contains),
                "Valores de licks colidem com padroes existentes");
    }

    private static int contar(String texto, String trecho) {
        int total = 0;
        int indice = 0;
        while ((indice = texto.indexOf(trecho, indice)) != -1) {
            total++;
            indice += trecho.length();
        }
        return total;
    }
}
