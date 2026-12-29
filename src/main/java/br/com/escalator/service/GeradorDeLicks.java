package br.com.escalator.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * Licks fixos exibidos no seletor de Padrão, agrupados pela escala de origem.
 *
 * <p>Os licks de pentatônica m7 vêm de {@code tabs-kb/pdf/Licks_Penta_Am_Rock.pdf}.
 * Os frets e efeitos foram lidos das posições X/Y da tablatura impressa (corda 1
 * no topo). O lick de Frígio Dominante vem do Guitar Pro original e pertence à
 * menor harmônica, não à pentatônica. Os três licks de Zakk Wylde vêm da
 * transcrição ASCII e formam um grupo separado, sem compartilhar o modo nem o
 * dropdown das escalas.</p>
 *
 * <p>Convenção (ver {@code tabs-kb/json/convencoes-licks.json}): o título na tab
 * é sempre {@code Lick N}; a escala já é identificada pelo grupo do dropdown.</p>
 */
public final class GeradorDeLicks {

    /** Identificadores legados (parâmetro antigo {@code lick}). */
    public static final String LICK_FRIGIO_DOMINANTE = "frigio-dominante";
    public static final String LICK_PENTA_BLUESY = "penta-m7-bluesy";
    public static final String LICK_PENTA_ZW = "penta-m7-zw";
    public static final String LICK_PENTA_03 = "penta-m7-03";
    public static final String LICK_ZW_1 = "zakk-wylde-1";
    public static final String LICK_ZW_2 = "zakk-wylde-2";
    public static final String LICK_ZW_3 = "zakk-wylde-3";
    public static final String LICK_BHL_1 = "blues-hot-lick-1";
    public static final String LICK_BHL_2 = "blues-hot-lick-2";
    public static final String LICK_BHL_3 = "blues-hot-lick-3";
    public static final String LICK_BHL_4 = "blues-hot-lick-4";
    public static final String LICK_BHL_5 = "blues-hot-lick-5";
    public static final String LICK_BHL_6 = "blues-hot-lick-6";
    public static final String LICK_BHL_7 = "blues-hot-lick-7";
    public static final String LICK_BHL_8 = "blues-hot-lick-8";
    public static final String LICK_BHL_9 = "blues-hot-lick-9";
    public static final String LICK_BHL_10 = "blues-hot-lick-10";
    public static final String LICK_H80_1 = "heavy-80s-lick-1";
    public static final String LICK_H80_2 = "heavy-80s-lick-2";
    public static final String LICK_H80_3 = "heavy-80s-lick-3";
    public static final String LICK_H80_4 = "heavy-80s-lick-4";
    public static final String LICK_H80_5 = "heavy-80s-lick-5";
    public static final String LICK_H80_6 = "heavy-80s-lick-6";
    public static final String LICK_ARPEJOS_EM_1 = "arpejos-em-lick-1";
    public static final String LICK_ARPEJOS_EM_2 = "arpejos-em-lick-2";
    public static final String LICK_ARPEJOS_EM_3 = "arpejos-em-lick-3";
    public static final String LICK_ARPEJOS_EM_4 = "arpejos-em-lick-4";
    public static final String LICK_ARPEJOS_EM_5 = "arpejos-em-lick-5";

    /** Valores do seletor Padrão (depois dos 41 padrões já existentes). */
    public static final String PADRAO_FRIGIO_DOMINANTE = "42";
    public static final String PADRAO_PENTA_BLUESY = "43";
    public static final String PADRAO_PENTA_ZW = "44";
    public static final String PADRAO_PENTA_03 = "45";
    public static final String PADRAO_ZW_1 = "46";
    public static final String PADRAO_ZW_2 = "47";
    public static final String PADRAO_ZW_3 = "48";
    public static final String PADRAO_BHL_1 = "49";
    public static final String PADRAO_BHL_2 = "50";
    public static final String PADRAO_BHL_3 = "51";
    public static final String PADRAO_BHL_4 = "52";
    public static final String PADRAO_BHL_5 = "53";
    public static final String PADRAO_BHL_6 = "54";
    public static final String PADRAO_BHL_7 = "55";
    public static final String PADRAO_BHL_8 = "56";
    public static final String PADRAO_BHL_9 = "57";
    public static final String PADRAO_BHL_10 = "58";
    public static final String PADRAO_H80_1 = "59";
    public static final String PADRAO_H80_2 = "60";
    public static final String PADRAO_H80_3 = "61";
    public static final String PADRAO_H80_4 = "62";
    public static final String PADRAO_H80_5 = "63";
    public static final String PADRAO_H80_6 = "64";
    public static final String PADRAO_ARPEJOS_EM_1 = "65";
    public static final String PADRAO_ARPEJOS_EM_2 = "66";
    public static final String PADRAO_ARPEJOS_EM_3 = "67";
    public static final String PADRAO_ARPEJOS_EM_4 = "68";
    public static final String PADRAO_ARPEJOS_EM_5 = "69";

    /** Modos de estudo que possuem licks (valor do seletor {@code modo}). */
    public static final String MODO_PENTA_M7 = "3";
    public static final String MODO_MENOR_HARMONICA = "5";
    /** Modo exclusivo do grupo Zakk Wylde: não é escala de estudo. */
    public static final String MODO_ZAKK_WYLDE = "14";
    /** Modo exclusivo do grupo Blues Hot Licks: não é escala de estudo. */
    public static final String MODO_BLUES_HOT_LICKS = "15";
    /** Modo exclusivo do grupo Heavy 80s: não é escala de estudo. */
    public static final String MODO_HEAVY_80S = "16";
    /** Modo exclusivo do grupo Arpejos em Em: não é escala de estudo. */
    public static final String MODO_ARPEJOS_EM = "17";

    private static final String TITULO_LICK_1 = "Lick 1";
    private static final String TITULO_LICK_2 = "Lick 2";
    private static final String TITULO_LICK_3 = "Lick 3";
    private static final String TITULO_LICK_4 = "Lick 4";
    private static final String TITULO_LICK_5 = "Lick 5";
    private static final String TITULO_LICK_6 = "Lick 6";
    private static final String TITULO_LICK_7 = "Lick 7";
    private static final String TITULO_LICK_8 = "Lick 8";
    private static final String TITULO_LICK_9 = "Lick 9";
    private static final String TITULO_LICK_10 = "Lick 10";
    private static final String NOTAS_FRIGIO_DOMINANTE = "[E, F, G#, A, B, C, D]";
    private static final String TUNING = "\\tuning (E4 B3 G3 D3 A2 E2) { hide }\n";
    /** GM 29: guitarra com overdrive leve, padrão usado por todos os licks. */
    private static final String INSTRUMENTO = "\\instrument 29\n";
    private static final String COMPASSO_4_4 = "4 4";

    // ---------------------------------------------------------------------
    // Menor harmônica - lick antigo do Guitar Pro (E Frígio Dominante)
    // ---------------------------------------------------------------------

    /** Primeiro compasso: 16 semicolcheias. */
    private static final List<NotaLick> COMPASSO_1 = List.of(
            new NotaLick(2, 13), new NotaLick(1, 17), new NotaLick(1, 16), new NotaLick(1, 17),
            new NotaLick(1, 13), new NotaLick(1, 17), new NotaLick(1, 16), new NotaLick(1, 17),
            new NotaLick(1, 16), new NotaLick(1, 17), new NotaLick(1, 13), new NotaLick(1, 17),
            new NotaLick(1, 12), new NotaLick(1, 17), new NotaLick(2, 15), new NotaLick(1, 17)
    );

    /** Segundo compasso: 4 semicolcheias, 12 sextinas e nota final com vibrato. */
    private static final List<NotaLick> COMPASSO_2 = List.of(
            new NotaLick(2, 13), new NotaLick(1, 17), new NotaLick(2, 12), new NotaLick(1, 17),
            new NotaLick(1, 16), new NotaLick(1, 17), new NotaLick(1, 16), new NotaLick(1, 13),
            new NotaLick(2, 17), new NotaLick(2, 15), new NotaLick(2, 13), new NotaLick(3, 16),
            new NotaLick(3, 14), new NotaLick(3, 13), new NotaLick(4, 14), new NotaLick(4, 12),
            new NotaLick(4, 14, true)
    );

    private static final int FIM_SEMICOLCHEIAS_COMPASSO_2 = 4;
    private static final int FIM_SEXTINAS_COMPASSO_2 = 16;

    // ---------------------------------------------------------------------
    // Pentatônica m7 em Am - frets e tempos lidos do PDF (corda 1 = topo)
    // ---------------------------------------------------------------------

    /**
     * 1) Bluesy: G(7) com bend full -> B(5) -> e(5), quatro grupos marcados com
     * "3" no PDF (colcheias de tercina, 12 notas fechando o compasso). O segundo
     * compasso é uma única nota B(8) presa por ligadura, com o bend full no
     * final (texto "full" no PDF), sem notas extras nem pausas.
     */
    private static final List<Compasso> COMPASSOS_BLUESY = List.of(
            new Compasso(1, ":8", "3", List.of(
                    t(bend(3, 7)), t(n(2, 5)), t(n(1, 5)),
                    t(bend(3, 7)), t(n(2, 5)), t(n(1, 5)),
                    t(bend(3, 7)), t(n(2, 5)), t(n(1, 5)),
                    t(bend(3, 7)), t(n(2, 5)), t(n(1, 5)))),
            new Compasso(2, ":1", null, List.of(g(16, bend(2, 8))))
    );

    /**
     * 2) Estilo ZW: dois compassos de tercinas (12 colcheias de tercina cada)
     * descendo pelas cordas, sem pausas. O terceiro compasso é a nota Lá na
     * quarta corda (D7) mantida por um compasso inteiro.
     */
    private static final List<Compasso> COMPASSOS_ZW = List.of(
            new Compasso(1, ":8", "3", List.of(
                    t(n(1, 8)), t(n(1, 5)), t(n(2, 8)), t(n(2, 5)),
                    t(n(3, 7)), t(n(3, 5)), t(n(2, 8)), t(n(2, 5)),
                    t(n(3, 7)), t(n(3, 5)), t(n(4, 7)), t(n(4, 5)))),
            new Compasso(2, ":8", "3", List.of(
                    t(n(3, 7)), t(n(3, 5)), t(n(4, 7)), t(n(4, 5)),
                    t(n(5, 7)), t(n(5, 5)), t(n(4, 7)), t(n(4, 5)),
                    t(n(5, 7)), t(n(5, 5)), t(n(6, 8)), t(n(6, 5)))),
            new Compasso(3, ":1", null, List.of(g(16, n(4, 7))))
    );

    /**
     * Lick 03: a primeira nota G(7) vale duas semicolcheias e recebe o bend
     * full. Há pull-off B(8)->B(5) e a cadeia G(8)->G(7)->G(5) na terceira
     * corda. O acorde B(5)+G(5) vale duas semicolcheias; não há pausas. O
     * último compasso é D(7) mantido. Nenhuma marcação de BPM é emitida.
     */
    private static final List<Compasso> COMPASSOS_LICK_03 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(2, bend(3, 7)), g(1, n(2, 5)), g(1, n(1, 5)),
                    g(1, pull(2, 8)), g(1, n(2, 5)), g(1, n(3, 7)),
                    g(1, n(2, 5)), g(1, pull(3, 8)), g(1, pull(3, 7)), g(1, n(3, 5)),
                    g(1, n(4, 7)), g(1, n(3, 7)), g(1, n(4, 7)),
                    g(2, n(2, 5), n(3, 5)))),
            new Compasso(2, ":1", null, List.of(g(16, n(4, 7))))
    );

    // ---------------------------------------------------------------------
    // Zakk Wylde - transcrição ASCII (3 licks em grupo separado)
    // ---------------------------------------------------------------------

    /**
     * Lick 1 (sistemas 1 a 3, um compasso por sistema). O sistema 1 começa com
     * bend em B(15) e termina com outro bend em B(15); a cadeia `12h15h12` da
     * primeira corda é uma tercina de semicolcheias. O sistema 2 traz o bend em
     * G(14) e as ligaduras em B(15) em 12 colcheias de tercina. O sistema 3 fecha
     * com o bend em G(14) em semínima, eighth, eighth e half.
     */
    private static final List<Compasso> COMPASSOS_ZW_1 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(4, bend(2, 15)), g(2, n(1, 12)), g(2, n(1, 15)),
                    t16(hammer(1, 12)), t16(pull(1, 15)), t16(n(1, 12)),
                    g(2, n(2, 15)), g(2, n(1, 12)), g(2, bend(2, 15)))),
            new Compasso(2, ":8", "3", List.of(
                    t(n(1, 12)), t(pull(2, 15)), t(n(2, 12)),
                    t(bend(3, 14)), t(n(2, 12)), t(n(1, 12)),
                    t(pull(2, 15)), t(n(2, 12)), t(n(3, 15)),
                    t(n(2, 15)), t(n(3, 15)), t(n(2, 12)))),
            new Compasso(3, ":4", null, List.of(
                    g(4, bend(3, 14)), g(2, n(3, 12)),
                    g(2, n(4, 14)), g(8, n(3, 12))))
    );

    /**
     * Lick 2 (sistemas 4 e 5; o sistema 6 está vazio na transcrição). O primeiro
     * compasso percorre 16 semicolcheias em ordem crescente de colunas. O segundo
     * desce pelas cordas 3, 4 e 2 e fecha com o slide e(7)->e(9).
     */
    private static final List<Compasso> COMPASSOS_ZW_2 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(1, n(2, 10)), g(1, n(2, 12)), g(1, n(1, 10)), g(1, n(1, 12)),
                    g(1, n(1, 15)), g(1, n(1, 12)), g(1, n(2, 15)), g(1, n(2, 12)),
                    g(1, n(3, 14)), g(1, n(3, 12)), g(1, n(2, 15)), g(1, n(2, 12)),
                    g(1, n(3, 14)), g(1, n(3, 12)), g(1, n(4, 14)), g(1, n(4, 12)))),
            new Compasso(2, ":16", null, List.of(
                    g(1, n(3, 12)), g(1, n(3, 9)), g(1, n(4, 12)), g(1, n(4, 9)),
                    g(1, n(3, 9)), g(1, n(3, 7)), g(1, n(4, 9)), g(1, n(4, 7)),
                    g(1, n(4, 7)), g(1, n(4, 5)), g(1, n(5, 7)), g(1, n(5, 5)),
                    g(2, slide(3, 7)), g(2, n(3, 9))))
    );

    /**
     * Lick 3 (sistemas 7+8 formam o primeiro compasso; sistema 9 é o segundo).
     * A nota e(17) traz o `L` do ASCII (origem) e vale um quarto pontuado (6
     * unidades); as duas seguintes são semicolcheias (1 unidade cada). A nota
     * ligada é escrita como `17.1{t}{h}` no alphaTex (destino da ligadura com
     * pull). A nota B(17) está na região de oitava do ASCII (segunda corda,
     * não primeira) e vale um quarto. O final do primeiro compasso é uma
     * tercina de colcheias. No compasso final: cadeia
     * e(14)->e(15)->e(14), bend release de B(17) e a ligadura D(14)->D(14),
     * com destino `14.4{t}` em quarto para somar o tempo da anterior; os nove
     * primeiros golpes são tercinas.
     */
    private static final List<Compasso> COMPASSOS_ZW_3 = List.of(
            new Compasso(1, ":8", null, List.of(
                    g(6, bendRelease(tie(1, 17))), g(1, destinoTie(pull(1, 17))), g(1, n(1, 15)),
                    g(4, vibrato(n(2, 17))),
                    t3(hammer(1, 15)), t3(n(1, 17)), t3(n(1, 15)))),
            new Compasso(2, ":8", null, List.of(
                    t3(hammer(1, 14)), t3(pull(1, 15)), t3(n(1, 14)),
                    t3(n(2, 15)), t3(n(1, 14)), t3(n(2, 15)),
                    t3(slide(3, 14)), t3(n(3, 12)), t3(tie(4, 14)),
                    g(4, destinoTie(vibrato(n(4, 14))))))
    );

    // ---------------------------------------------------------------------
    // Blues Hot Licks - dez licks em Em, lidos da tablatura e da partitura
    // ---------------------------------------------------------------------

    /**
     * Lick 1: a primeira nota é uma tercina de colcheias (G16, B14, B17); a
     * nota longa seguinte é E15 com bend de meio tom; o par E15-E16 é um
     * hammer-on de semicolcheias e fecha em B17. O segundo compasso usa bends
     * full (E17 e B15) e desce até G12. O terceiro compasso é D14 inteira.
     */
    private static final List<Compasso> COMPASSOS_BHL_1 = List.of(
            new Compasso(1, ":16", null, List.of(
                    t3(n(3, 16)), t3(n(2, 14)), t3(n(2, 17)),
                    g(6, bend(1, 15, 0, 2)),
                    g(1, hammer(1, 15)), g(1, n(1, 16)),
                    g(4, n(2, 17)))),
            new Compasso(2, ":16", null, List.of(
                    g(6, bend(1, 17)),
                    g(2, vibrato(n(1, 17))),
                    g(2, bend(2, 15)),
                    g(1, n(1, 12)), g(1, pull(2, 15)), g(1, n(2, 12)),
                    g(1, n(3, 14)), g(1, n(2, 12)), g(1, n(3, 12)))),
            new Compasso(3, ":16", null, List.of(
                    g(16, vibrato(n(4, 14)))))
    );

    /**
     * Lick 2: o primeiro compasso é inteiro em colcheias de tercina (doze
     * notas) e termina em G9 ligado; o segundo compasso sustenta esse G9.
     */
    private static final List<Compasso> COMPASSOS_BHL_2 = List.of(
            new Compasso(1, ":8", "3", List.of(
                    t(n(1, 10)), t(n(1, 12)), t(n(2, 12)), t(n(1, 10)),
                    t(n(2, 12)), t(n(2, 11)), t(n(2, 10)),
                    t(pull(3, 11)), t(n(3, 9)), t(n(4, 11)),
                    t(n(3, 9)), t(tie(3, 9)))),
            new Compasso(2, ":16", null, List.of(
                    g(16, destinoTie(vibrato(n(3, 9))))))
    );

    /**
     * Lick 3: quatro compassos. O primeiro desce por G/B/E e fecha em D12; o
     * segundo repete o motivo com bends full; o terceiro traz o acorde B12+G12
     * e uma sequência até E15; o quarto sustenta E12.
     */
    private static final List<Compasso> COMPASSOS_BHL_3 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(2, bend(3, 14)),
                    g(1, n(2, 12)), g(1, n(1, 12)),
                    g(1, pull(2, 15)), g(1, n(2, 12)),
                    g(1, n(3, 14)), g(1, hammer(3, 12)), g(1, n(3, 13)),
                    g(1, n(4, 14)),
                    g(6, n(4, 12)))),
            new Compasso(2, ":16", null, List.of(
                    g(4, bend(1, 15)),
                    g(2, n(1, 15)),
                    g(1, pull(1, 15)), g(1, n(1, 12)),
                    g(2, n(2, 15)),
                    g(1, pull(2, 15)), g(1, n(2, 12)),
                    g(4, n(3, 14)))),
            new Compasso(3, ":16", null, List.of(
                    g(4, n(2, 12), n(3, 12)),
                    g(2, hammer(3, 13)),
                    g(1, pull(4, 14)), g(1, n(4, 12)),
                    g(1, n(5, 14)), g(1, pull(4, 14)), g(1, n(4, 12)),
                    g(1, n(5, 14)), g(1, n(5, 13)), g(1, n(5, 12)),
                    g(2, n(6, 15)))),
            new Compasso(4, ":16", null, List.of(
                    g(16, vibrato(n(6, 12)))))
    );

    /**
     * Lick 4: dois compassos. O primeiro é um encadeamento de slides em
     * tercinas de colcheias que fecha em E17 com bend full; o segundo repete
     * o 17, faz 15-17 com hammer e sustenta E15.
     */
    private static final List<Compasso> COMPASSOS_BHL_4 = List.of(
            new Compasso(1, ":16", null, List.of(
                    t3(n(2, 10)), t3(n(1, 12)), t3(slide(2, 10)),
                    t3(n(2, 12)), t3(n(1, 14)), t3(slide(2, 12)),
                    t3(n(2, 15)), t3(n(1, 17)), t3(n(2, 15)),
                    g(4, bend(1, 17)))),
            new Compasso(2, ":16", null, List.of(
                    g(4, bend(1, 17)),
                    g(2, hammer(1, 15)), g(2, n(1, 17)),
                    g(2, n(2, 17)),
                    g(6, vibrato(n(1, 15)))))
    );

    /**
     * Lick 5: aberto em Em. O primeiro compasso mistura cordas soltas com o
     * bend de meio tom em G2 e o par hammer/pull 0-3-0; o segundo faz o
     * pull 2-0 na terceira corda e sustenta D2.
     */
    private static final List<Compasso> COMPASSOS_BHL_5 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(4, bend(3, 2, 0, 2)),
                    g(2, n(2, 0)), g(2, n(1, 0)),
                    g(2, n(1, 3)), g(2, n(1, 0)),
                    g(1, n(1, 3)), g(1, pull(1, 3)), g(1, n(1, 0)),
                    g(1, n(2, 3)))),
            new Compasso(2, ":16", null, List.of(
                    g(4, pull(3, 2)), g(4, n(3, 0)),
                    g(8, vibrato(n(4, 2)))))
    );

    /**
     * Lick 6: dois compassos. O primeiro alterna G, B e E e termina com bend
     * em E14; o segundo sobe E14-E17, faz o pull B17-B15 e sustenta E17 com
     * bend full e vibrato.
     */
    private static final List<Compasso> COMPASSOS_BHL_6 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(1, hammer(3, 12)), g(1, n(3, 13)),
                    g(1, n(2, 12)), g(1, n(1, 12)),
                    g(1, pull(1, 15)), g(1, n(1, 12)),
                    g(1, n(2, 15)), g(1, n(1, 12)),
                    g(2, bend(1, 14)),
                    g(6, n(1, 12)))),
            new Compasso(2, ":16", null, List.of(
                    g(2, n(1, 14)), g(2, n(1, 15)),
                    g(2, n(1, 16)), g(2, n(1, 17)),
                    g(1, pull(2, 17)), g(2, n(2, 15)),
                    g(1, n(3, 16)),
                    g(4, vibrato(bend(1, 17)))))
    );

    /**
     * Lick 7: o primeiro compasso é uma sequência de semicolcheias por três
     * cordas; o segundo liga G14, desce para G12, toca os acordes
     * B14+G14, B13+G13 e B12+G12 e sustenta D14.
     */
    private static final List<Compasso> COMPASSOS_BHL_7 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(1, n(1, 15)), g(1, n(1, 19)), g(1, n(1, 18)), g(1, n(1, 17)),
                    g(1, n(1, 15)), g(1, n(2, 17)), g(1, n(2, 16)), g(1, n(2, 15)),
                    g(1, n(3, 16)), g(1, n(3, 14)), g(1, n(2, 15)),
                    g(1, bend(3, 14)),
                    g(2, n(2, 12)), g(2, n(1, 12)))),
            new Compasso(2, ":16", null, List.of(
                    g(2, tie(3, 14)), g(1, destinoTie(pull(3, 14))), g(1, n(3, 12)),
                    g(2, n(4, 14)),
                    g(2, n(2, 14), n(3, 14)),
                    g(2, n(2, 13), n(3, 13)),
                    g(2, n(2, 12), n(3, 12)),
                    g(4, vibrato(n(4, 14)))))
    );

    /**
     * Lick 8: o primeiro compasso alterna B e E e termina em B17 ligado; o
     * segundo sustenta esse B17 com vibrato.
     */
    private static final List<Compasso> COMPASSOS_BHL_8 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(1, n(2, 17)), g(1, n(1, 19)), g(1, n(1, 18)), g(1, n(1, 17)),
                    g(1, pull(2, 20)), g(1, n(2, 17)),
                    g(1, n(3, 19)), g(1, n(2, 20)),
                    g(2, n(1, 17)),
                    g(6, tie(2, 17)))),
            new Compasso(2, ":16", null, List.of(
                    g(16, destinoTie(vibrato(n(2, 17))))))
    );

    /**
     * Lick 9: um único compasso. Hammer B12-B14, desce até G9 e fecha em G11
     * com bend full e vibrato.
     */
    private static final List<Compasso> COMPASSOS_BHL_9 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(1, hammer(2, 12)), g(1, n(2, 14)),
                    g(1, n(1, 15)), g(1, n(1, 12)),
                    g(1, n(1, 10)), g(1, n(2, 12)),
                    g(1, n(2, 11)), g(1, n(2, 10)),
                    g(1, pull(3, 11)), g(1, n(3, 9)),
                    g(2, n(2, 12)),
                    g(4, vibrato(bend(3, 11)))))
    );

    /**
     * Lick 10: dois compassos. O primeiro alterna bends em G11 com slides e
     * termina em G16; o segundo faz os hammer/pull B15-B17-B15 e E18-E19 e
     * sustenta E15 com vibrato.
     */
    private static final List<Compasso> COMPASSOS_BHL_10 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(2, bend(3, 11)), g(2, n(2, 12)),
                    g(1, bend(3, 11)), g(1, n(3, 9)), g(1, n(3, 9)),
                    g(1, slide(3, 11)), g(1, n(3, 13)),
                    g(1, n(2, 12)), g(1, n(3, 12)),
                    g(1, slide(3, 15)),
                    g(4, n(3, 16)))),
            new Compasso(2, ":16", null, List.of(
                    g(2, hammer(2, 15)), g(2, n(2, 17)),
                    g(2, pull(2, 17)),
                    g(2, hammer(1, 18)), g(2, n(1, 19)),
                    g(6, vibrato(n(1, 15)))))
    );

    /** Classes usadas no grupo Blues Hot Licks: Em com passagens cromáticas. */
    private static final String NOTAS_BLUES_HOT_LICKS = "[E, F#, G, A, A#, B, D]";

    // ---------------------------------------------------------------------
    // Heavy 80s - seis licks em Em, lidos da tablatura e da partitura
    // ---------------------------------------------------------------------

    /**
     * Lick 1: dois compassos. O primeiro alterna B15/E12 com pull-offs em E15,
     * E17 e B15 passando pela blue note G15; o segundo repete o motivo em B/G e
     * fecha em B15 com bend full e vibrato (mínima).
     */
    private static final List<Compasso> COMPASSOS_H80_1 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(1, n(2, 15)), g(1, n(1, 12)), g(1, pull(1, 15)), g(1, n(1, 12)),
                    g(1, pull(1, 17)), g(1, n(1, 12)), g(1, pull(1, 15)), g(1, n(1, 12)),
                    g(1, n(2, 15)), g(1, n(1, 12)), g(1, pull(2, 15)), g(1, n(2, 12)),
                    g(1, n(3, 15)), g(1, n(2, 12)), g(1, pull(2, 15)), g(1, n(2, 12)))),
            new Compasso(2, ":16", null, List.of(
                    g(1, n(3, 15)), g(1, n(2, 12)), g(1, pull(2, 15)), g(1, n(2, 12)),
                    g(1, pull(2, 15)), g(1, n(2, 12)), g(1, n(3, 15)), g(1, n(2, 12)),
                    g(8, vibrato(bend(2, 15)))))
    );

    /**
     * Lick 2: três compassos. Descida em semicolcheias com pull-offs pela
     * pentatônica de Em até A14 (colcheia), pausa de repouso em G12 (mínima com
     * vibrato) e fechamento em D14 (semibreve com vibrato).
     */
    private static final List<Compasso> COMPASSOS_H80_2 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(1, n(2, 15)), g(1, n(1, 12)), g(1, pull(1, 15)), g(1, n(1, 12)),
                    g(1, n(2, 15)), g(1, n(1, 12)), g(1, pull(2, 15)), g(1, n(2, 12)),
                    g(1, n(3, 14)), g(1, n(2, 12)), g(1, pull(2, 15)), g(1, n(2, 12)),
                    g(1, n(3, 14)), g(1, n(2, 12)), g(1, pull(3, 14)), g(1, n(3, 12)))),
            new Compasso(2, ":16", null, List.of(
                    g(1, pull(3, 14)), g(1, n(3, 12)), g(1, n(4, 14)), g(1, n(3, 12)),
                    g(1, pull(4, 14)), g(1, n(4, 12)), g(2, n(5, 14)),
                    g(8, vibrato(n(3, 12))))),
            new Compasso(3, ":16", null, List.of(
                    g(16, vibrato(n(4, 14)))))
    );

    /**
     * Lick 3: dois compassos. O primeiro desce por E17/15/14-12 e B15-12; o
     * segundo sobe cromaticamente o motivo (15-12-14, 16-13-15, 17-14-16) e
     * fecha em E17 com bend full e vibrato (semínima).
     */
    private static final List<Compasso> COMPASSOS_H80_3 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(1, n(2, 15)), g(1, n(1, 12)), g(1, pull(1, 17)), g(1, n(1, 12)),
                    g(1, pull(1, 15)), g(1, n(1, 12)), g(1, pull(1, 14)), g(1, n(1, 12)),
                    g(1, n(2, 15)), g(1, n(1, 12)), g(1, pull(2, 15)), g(1, n(2, 12)),
                    g(1, n(3, 14)), g(1, n(2, 12)), g(1, pull(2, 15)), g(1, n(2, 12)))),
            new Compasso(2, ":16", null, List.of(
                    g(1, pull(2, 15)), g(1, n(2, 12)), g(1, n(3, 14)), g(1, n(2, 12)),
                    g(1, pull(2, 16)), g(1, n(2, 13)), g(1, n(3, 15)), g(1, n(2, 13)),
                    g(1, pull(2, 17)), g(1, n(2, 14)), g(1, n(3, 16)), g(1, n(2, 14)),
                    g(4, vibrato(bend(1, 17)))))
    );

    /**
     * Lick 4: quatro compassos. O primeiro repete quatro vezes bend full em
     * colcheia seguido de tercina de semicolcheias; o segundo e o terceiro
     * descem e sobem em semicolcheias com hammer/pull; o quarto sustenta B15
     * com bend full e vibrato (semibreve).
     */
    private static final List<Compasso> COMPASSOS_H80_4 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(2, bend(2, 15)), t16(n(1, 12)), t16(pull(2, 15)), t16(n(2, 12)),
                    g(2, bend(3, 14)), t16(n(2, 12)), t16(pull(2, 15)), t16(n(2, 12)),
                    g(2, bend(3, 14)), t16(n(2, 12)), t16(pull(2, 15)), t16(n(2, 12)),
                    g(2, bend(3, 14)), t16(n(2, 12)), t16(pull(2, 15)), t16(n(2, 12)))),
            new Compasso(2, ":16", null, List.of(
                    g(1, pull(1, 15)), g(1, n(1, 12)), g(1, n(2, 15)), g(1, n(1, 12)),
                    g(1, pull(2, 15)), g(1, hammer(2, 12)), g(1, pull(2, 15)), g(1, n(2, 12)),
                    g(1, n(3, 14)), g(1, n(2, 12)), g(1, pull(3, 14)), g(1, n(3, 12)),
                    g(1, hammer(3, 14)), g(1, pull(3, 15)), g(1, pull(3, 14)), g(1, n(3, 12)))),
            new Compasso(3, ":16", null, List.of(
                    g(1, n(4, 14)), g(1, n(3, 12)), g(1, pull(4, 14)), g(1, n(4, 12)),
                    g(1, n(5, 14)), g(1, hammer(4, 12)), g(1, n(4, 14)), g(1, n(3, 12)),
                    g(1, pull(4, 14)), g(1, n(4, 12)), g(1, pull(3, 14)), g(1, n(3, 12)),
                    g(1, n(4, 14)), g(1, hammer(3, 12)), g(1, n(3, 14)), g(1, n(2, 12)))),
            new Compasso(4, ":16", null, List.of(
                    g(16, vibrato(bend(2, 15)))))
    );

    /**
     * Lick 5: quatro compassos. Padrão repetitivo em semicolcheias na casa 10
     * e depois na casa 12; descida em pull-offs duplos 17-15-12 e G15-14-12;
     * fecha em D14 (semibreve com vibrato).
     */
    private static final List<Compasso> COMPASSOS_H80_5 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(1, n(2, 12)), g(1, n(1, 10)), g(1, pull(1, 15)), g(1, n(1, 10)),
                    g(1, n(2, 12)), g(1, n(1, 10)), g(1, pull(1, 15)), g(1, n(1, 10)),
                    g(1, pull(1, 15)), g(1, n(1, 10)), g(1, n(2, 12)), g(1, n(1, 10)),
                    g(1, pull(1, 15)), g(1, n(1, 10)), g(1, pull(1, 15)), g(1, n(1, 10)))),
            new Compasso(2, ":16", null, List.of(
                    g(1, n(2, 15)), g(1, n(1, 12)), g(1, pull(1, 17)), g(1, n(1, 12)),
                    g(1, n(2, 15)), g(1, n(1, 12)), g(1, pull(1, 17)), g(1, n(1, 12)),
                    g(1, pull(1, 17)), g(1, n(1, 12)), g(1, n(2, 15)), g(1, n(1, 12)),
                    g(1, pull(1, 17)), g(1, n(1, 12)), g(1, pull(1, 17)), g(1, n(1, 12)))),
            new Compasso(3, ":16", null, List.of(
                    g(1, pull(1, 17)), g(1, pull(1, 15)), g(1, n(1, 12)), g(1, n(2, 15)),
                    g(1, n(1, 12)), g(1, pull(1, 17)), g(1, pull(1, 15)), g(1, n(1, 12)),
                    g(1, pull(1, 17)), g(1, pull(1, 15)), g(1, n(1, 12)), g(1, n(3, 15)),
                    g(1, n(2, 12)), g(1, pull(3, 15)), g(1, pull(3, 14)), g(1, n(3, 12)))),
            new Compasso(4, ":16", null, List.of(
                    g(16, vibrato(n(4, 14)))))
    );

    /**
     * Lick 6: cinco compassos. Abre em anacruse após pausa de mínima pontuada
     * (B17, E15); desce em semicolcheias por E e B até a casa 7, sustenta B10
     * e faz bend full; no quarto compasso traz bend-release de meio tom em B10,
     * ligaduras em G9-7 e tercina final D9-7-A10; fecha em A7 com vibrato.
     */
    private static final List<Compasso> COMPASSOS_H80_6 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(12),
                    g(2, n(2, 17)), g(2, n(1, 15)))),
            new Compasso(2, ":16", null, List.of(
                    g(1, n(1, 17)), g(1, n(1, 18)), g(1, n(1, 17)), g(1, n(1, 15)),
                    g(1, n(1, 17)), g(1, n(1, 15)), g(1, n(2, 17)), g(1, n(2, 15)),
                    g(1, n(1, 15)), g(1, n(1, 12)), g(1, n(2, 15)), g(1, n(2, 12)),
                    g(1, n(1, 12)), g(1, n(1, 10)), g(1, n(2, 12)), g(1, n(2, 10)))),
            new Compasso(3, ":16", null, List.of(
                    g(1, n(1, 10)), g(1, n(1, 7)), g(1, n(2, 10)), g(1, n(2, 8)),
                    g(8, n(2, 10)),
                    g(4, bend(2, 10)))),
            new Compasso(4, ":16", null, List.of(
                    g(2, bend(2, 10, 0, 2, 2, 0)), g(1, n(2, 8)), g(1, n(3, 9)),
                    g(1, pull(2, 10)), g(1, n(2, 8)), g(1, n(3, 9)), g(1, n(2, 8)),
                    g(1, pull(3, 9)), g(1, hammer(3, 7)), g(1, pull(3, 9)), g(1, n(3, 7)),
                    g(1, n(4, 9)), g(1, n(3, 7)), t16(pull(4, 9)), t16(n(4, 7)), t16(n(5, 10)))),
            new Compasso(5, ":16", null, List.of(
                    g(16, vibrato(n(5, 7)))))
    );

    /** Classes usadas no grupo Heavy 80s: Em com blue note e passagens cromáticas. */
    private static final String NOTAS_HEAVY_80S = "[E, F#, G, A, A#, B, C, D]";

    // ---------------------------------------------------------------------
    // Frases em Em usando arpejos - cinco licks lidos da tablatura e partitura
    // ---------------------------------------------------------------------

    /**
     * Lick 1: dois compassos. Sobe em Em pela 5ª/4ª/3ª/2ª cordas em
     * semicolcheias, encadeia quatro tercinas (com pull-off E12-E7) e liga A7
     * para o compasso 2 (semibreve com vibrato).
     */
    private static final List<Compasso> COMPASSOS_ARPEJOS_EM_1 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(1, n(5, 7)), g(1, n(5, 9)), g(1, n(5, 10)), g(1, n(4, 9)),
                    g(1, n(3, 9)), g(1, n(2, 7)), g(2, n(2, 8)),
                    t16(n(3, 9)), t16(n(2, 8)), t16(n(1, 7)),
                    t16(pull(1, 12)), t16(n(1, 7)), t16(n(2, 8)),
                    t16(n(3, 9)), t16(n(3, 7)), t16(n(4, 9)),
                    t16(n(5, 10)), t3(tie(5, 7)))),
            new Compasso(2, ":16", null, List.of(
                    g(16, destinoTie(vibrato(n(5, 7))))))
    );

    /**
     * Lick 2: um compasso. Três sextinas de semicolcheias combinando arpejo
     * diminuto em D# (D13, G11h14, B13, E11, E14) e arpejo de Em até E19-15;
     * fecha em B17 (semínima com vibrato).
     */
    private static final List<Compasso> COMPASSOS_ARPEJOS_EM_2 = List.of(
            new Compasso(1, ":16", null, List.of(
                    s6(n(4, 13)), s6(hammer(3, 11)), s6(n(3, 14)),
                    s6(n(2, 13)), s6(n(1, 11)), s6(n(1, 14)),
                    s6(pull(1, 15)), s6(n(1, 12)), s6(n(2, 12)),
                    s6(n(3, 12)), s6(n(2, 12)), s6(n(1, 12)),
                    s6(n(1, 15)), s6(pull(1, 19)), s6(n(1, 15)),
                    s6(n(2, 17)), s6(n(3, 16)), s6(n(2, 19)),
                    g(4, vibrato(n(2, 17)))))
    );

    /**
     * Lick 3: dois compassos. O primeiro desce em doze colcheias de tercina
     * sobre arpejo de Em com slide G16-G12; o segundo abre com sextina
     * cromática (G14-15-14-12, D14-12), desce em semicolcheias e fecha em G9
     * com vibrato.
     */
    private static final List<Compasso> COMPASSOS_ARPEJOS_EM_3 = List.of(
            new Compasso(1, ":8", "3", List.of(
                    t(n(1, 19)), t(n(1, 15)), t(n(2, 17)),
                    t(n(1, 15)), t(n(2, 17)), t(n(3, 16)),
                    t(n(2, 17)), t(n(3, 16)), t(n(4, 17)),
                    t(n(3, 17)), t(slide(3, 16)), t(n(3, 12)))),
            new Compasso(2, ":16", null, List.of(
                    s6(n(3, 14)), s6(n(3, 15)), s6(n(3, 14)),
                    s6(n(3, 12)), s6(n(4, 14)), s6(n(4, 12)),
                    g(1, n(2, 15)), g(1, n(2, 12)), g(1, n(3, 12)), g(1, n(4, 14)),
                    g(1, n(2, 12)), g(1, n(2, 8)), g(1, n(3, 9)), g(1, n(3, 8)),
                    g(4, vibrato(n(3, 9)))))
    );

    /**
     * Lick 4: dois compassos. O primeiro alterna G9 com pull-offs em B10-8 e
     * B11-8 e desce por Em até G7; o segundo faz tercina cromática D9-8-7,
     * desce em semicolcheias até E6 e resolve em E7 (mínima com vibrato).
     */
    private static final List<Compasso> COMPASSOS_ARPEJOS_EM_4 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(1, n(3, 9)), g(1, n(2, 8)), g(1, n(3, 9)), g(1, pull(2, 10)),
                    g(1, n(2, 8)), g(1, n(3, 9)), g(1, pull(2, 11)), g(1, n(2, 8)),
                    g(1, n(1, 10)), g(1, n(1, 7)), g(1, n(2, 8)), g(1, n(3, 9)),
                    g(1, n(2, 8)), g(1, n(2, 7)), g(1, n(3, 9)), g(1, n(3, 7)))),
            new Compasso(2, ":16", null, List.of(
                    t3(n(4, 9)), t3(n(4, 8)), t3(n(4, 7)),
                    g(1, n(4, 4)), g(1, n(5, 5)), g(1, n(6, 7)), g(1, n(6, 6)),
                    g(8, vibrato(n(6, 7)))))
    );

    /**
     * Lick 5: quatro compassos. Sobe pela 4ª/5ª/3ª/2ª cordas com mordente de
     * fusas B12h13p12, desce cromaticamente até E13, executa arpejo de Em em
     * três oitavas (E12 até E19 e volta) e fecha em E12 (semibreve com vibrato).
     */
    private static final List<Compasso> COMPASSOS_ARPEJOS_EM_5 = List.of(
            new Compasso(1, ":16", null, List.of(
                    g(1, n(4, 7)), g(1, n(4, 8)), g(1, n(4, 7)), g(1, n(4, 5)),
                    g(1, n(5, 7)), g(1, n(5, 5)), g(1, n(5, 7)), g(1, n(4, 5)),
                    g(1, n(4, 9)), g(1, n(4, 7)), g(1, n(4, 9)), g(1, n(4, 12)),
                    g(1, n(3, 9)), g(1, n(3, 12)),
                    g(0.5, hammer(2, 12)), g(0.5, pull(2, 13)), g(1, n(2, 12)))),
            new Compasso(2, ":16", null, List.of(
                    g(1, n(3, 15)), g(1, n(2, 12)), g(1, n(3, 15)), g(1, n(3, 14)),
                    g(1, n(3, 12)), g(1, n(4, 14)), g(1, n(4, 12)), g(1, n(3, 12)),
                    g(1, n(4, 14)), g(1, n(4, 12)), g(1, n(5, 14)), g(1, n(5, 13)),
                    g(1, n(5, 12)), g(1, n(6, 15)), g(1, n(6, 14)), g(1, n(6, 13)))),
            new Compasso(3, ":16", null, List.of(
                    g(1, n(6, 12)), g(1, n(6, 15)), g(1, n(5, 14)), g(1, n(4, 14)),
                    g(1, n(3, 12)), g(1, n(2, 12)), g(1, n(1, 12)), g(1, n(1, 15)),
                    g(1, n(1, 19)), g(1, n(1, 15)), g(1, n(2, 17)), g(1, n(3, 16)),
                    g(1, n(4, 17)), g(1, n(5, 19)), g(1, n(5, 14)), g(1, n(6, 15)))),
            new Compasso(4, ":16", null, List.of(
                    g(16, vibrato(n(6, 12)))))
    );

    /** Classes usadas no grupo Arpejos em Em: Em com passagens cromáticas e diminutas. */
    private static final String NOTAS_ARPEJOS_EM = "[E, F#, G, A, A#, B, C, D]";

    /** Classes tocadas nos três licks: pentatônica de Em mais A#, com tônica E. */
    private static final String NOTAS_ZAKK_WYLDE = "[E, F#, G, A, A#, B, D]";

    private static final Lick FRIGIO_DOMINANTE = new Lick(
            LICK_FRIGIO_DOMINANTE, PADRAO_FRIGIO_DOMINANTE, MODO_MENOR_HARMONICA,
            TITULO_LICK_1, NOTAS_FRIGIO_DOMINANTE,
            "Lick 1 - Menor Harmônica (Frígio Dominante)",
            construirTablatura(), construirAlphaTex(), "", "Em/G"
    );

    private static final Lick PENTA_BLUESY = new Lick(
            LICK_PENTA_BLUESY, PADRAO_PENTA_BLUESY, MODO_PENTA_M7,
            TITULO_LICK_1, "[A, C, D, E, G]",
            "Lick 1 - Pentatônica m7",
            construirTablaturaPenta(COMPASSOS_BLUESY),
            construirAlphaTexPenta(TITULO_LICK_1, COMPASSOS_BLUESY),
            "Frase bluesy, muito usada no rock clássico e heavy tradicional.", "Am/C"
    );

    private static final Lick PENTA_ZW = new Lick(
            LICK_PENTA_ZW, PADRAO_PENTA_ZW, MODO_PENTA_M7,
            TITULO_LICK_2, "[A, C, D, E, G]",
            "Lick 2 - Pentatônica m7",
            construirTablaturaPenta(COMPASSOS_ZW),
            construirAlphaTexPenta(TITULO_LICK_2, COMPASSOS_ZW),
            "Frase estilo ZW (Zakk Wylde) no primeiro shape da penta de Am.", "Am/C"
    );

    private static final Lick PENTA_03 = new Lick(
            LICK_PENTA_03, PADRAO_PENTA_03, MODO_PENTA_M7,
            TITULO_LICK_3, "[A, C, D, E, G]",
            "Lick 3 - Pentatônica m7",
            construirTablaturaPenta(COMPASSOS_LICK_03),
            construirAlphaTexPenta(TITULO_LICK_3, COMPASSOS_LICK_03),
            "", "Am/C"
    );

    private static final Lick ZW_1 = new Lick(
            LICK_ZW_1, PADRAO_ZW_1, MODO_ZAKK_WYLDE,
            TITULO_LICK_1, NOTAS_ZAKK_WYLDE,
            "Lick 1 - Zakk Wylde",
            construirTablaturaPenta(COMPASSOS_ZW_1),
            construirAlphaTexPenta(TITULO_LICK_1, COMPASSOS_ZW_1),
            "", "Em/G"
    );

    private static final Lick ZW_2 = new Lick(
            LICK_ZW_2, PADRAO_ZW_2, MODO_ZAKK_WYLDE,
            TITULO_LICK_2, NOTAS_ZAKK_WYLDE,
            "Lick 2 - Zakk Wylde",
            construirTablaturaPenta(COMPASSOS_ZW_2),
            construirAlphaTexPenta(TITULO_LICK_2, COMPASSOS_ZW_2),
            "", "Em/G"
    );

    private static final Lick ZW_3 = new Lick(
            LICK_ZW_3, PADRAO_ZW_3, MODO_ZAKK_WYLDE,
            TITULO_LICK_3, NOTAS_ZAKK_WYLDE,
            "Lick 3 - Zakk Wylde",
            construirTablaturaPenta(COMPASSOS_ZW_3),
            construirAlphaTexPenta(TITULO_LICK_3, COMPASSOS_ZW_3),
            "", "Em/G"
    );

    private static final Lick BHL_1 = new Lick(
            LICK_BHL_1, PADRAO_BHL_1, MODO_BLUES_HOT_LICKS,
            TITULO_LICK_1, NOTAS_BLUES_HOT_LICKS,
            "Lick 1 - Blues Hot Licks",
            construirTablaturaPenta(COMPASSOS_BHL_1),
            construirAlphaTexPenta(TITULO_LICK_1, COMPASSOS_BHL_1),
            "", "Em/G"
    );

    private static final Lick BHL_2 = new Lick(
            LICK_BHL_2, PADRAO_BHL_2, MODO_BLUES_HOT_LICKS,
            TITULO_LICK_2, NOTAS_BLUES_HOT_LICKS,
            "Lick 2 - Blues Hot Licks",
            construirTablaturaPenta(COMPASSOS_BHL_2),
            construirAlphaTexPenta(TITULO_LICK_2, COMPASSOS_BHL_2),
            "", "Em/G"
    );

    private static final Lick BHL_3 = new Lick(
            LICK_BHL_3, PADRAO_BHL_3, MODO_BLUES_HOT_LICKS,
            TITULO_LICK_3, NOTAS_BLUES_HOT_LICKS,
            "Lick 3 - Blues Hot Licks",
            construirTablaturaPenta(COMPASSOS_BHL_3),
            construirAlphaTexPenta(TITULO_LICK_3, COMPASSOS_BHL_3),
            "", "Em/G"
    );

    private static final Lick BHL_4 = new Lick(
            LICK_BHL_4, PADRAO_BHL_4, MODO_BLUES_HOT_LICKS,
            TITULO_LICK_4, NOTAS_BLUES_HOT_LICKS,
            "Lick 4 - Blues Hot Licks",
            construirTablaturaPenta(COMPASSOS_BHL_4),
            construirAlphaTexPenta(TITULO_LICK_4, COMPASSOS_BHL_4),
            "", "Em/G"
    );

    private static final Lick BHL_5 = new Lick(
            LICK_BHL_5, PADRAO_BHL_5, MODO_BLUES_HOT_LICKS,
            TITULO_LICK_5, NOTAS_BLUES_HOT_LICKS,
            "Lick 5 - Blues Hot Licks",
            construirTablaturaPenta(COMPASSOS_BHL_5),
            construirAlphaTexPenta(TITULO_LICK_5, COMPASSOS_BHL_5),
            "", "Em/G"
    );

    private static final Lick BHL_6 = new Lick(
            LICK_BHL_6, PADRAO_BHL_6, MODO_BLUES_HOT_LICKS,
            TITULO_LICK_6, NOTAS_BLUES_HOT_LICKS,
            "Lick 6 - Blues Hot Licks",
            construirTablaturaPenta(COMPASSOS_BHL_6),
            construirAlphaTexPenta(TITULO_LICK_6, COMPASSOS_BHL_6),
            "", "Em/G"
    );

    private static final Lick BHL_7 = new Lick(
            LICK_BHL_7, PADRAO_BHL_7, MODO_BLUES_HOT_LICKS,
            TITULO_LICK_7, NOTAS_BLUES_HOT_LICKS,
            "Lick 7 - Blues Hot Licks",
            construirTablaturaPenta(COMPASSOS_BHL_7),
            construirAlphaTexPenta(TITULO_LICK_7, COMPASSOS_BHL_7),
            "", "Em/G"
    );

    private static final Lick BHL_8 = new Lick(
            LICK_BHL_8, PADRAO_BHL_8, MODO_BLUES_HOT_LICKS,
            TITULO_LICK_8, NOTAS_BLUES_HOT_LICKS,
            "Lick 8 - Blues Hot Licks",
            construirTablaturaPenta(COMPASSOS_BHL_8),
            construirAlphaTexPenta(TITULO_LICK_8, COMPASSOS_BHL_8),
            "", "Em/G"
    );

    private static final Lick BHL_9 = new Lick(
            LICK_BHL_9, PADRAO_BHL_9, MODO_BLUES_HOT_LICKS,
            TITULO_LICK_9, NOTAS_BLUES_HOT_LICKS,
            "Lick 9 - Blues Hot Licks",
            construirTablaturaPenta(COMPASSOS_BHL_9),
            construirAlphaTexPenta(TITULO_LICK_9, COMPASSOS_BHL_9),
            "", "Em/G"
    );

    private static final Lick BHL_10 = new Lick(
            LICK_BHL_10, PADRAO_BHL_10, MODO_BLUES_HOT_LICKS,
            TITULO_LICK_10, NOTAS_BLUES_HOT_LICKS,
            "Lick 10 - Blues Hot Licks",
            construirTablaturaPenta(COMPASSOS_BHL_10),
            construirAlphaTexPenta(TITULO_LICK_10, COMPASSOS_BHL_10),
            "", "Em/G"
    );

    private static final Lick H80_1 = new Lick(
            LICK_H80_1, PADRAO_H80_1, MODO_HEAVY_80S,
            TITULO_LICK_1, NOTAS_HEAVY_80S,
            "Lick 1 - Heavy 80s",
            construirTablaturaPenta(COMPASSOS_H80_1),
            construirAlphaTexPenta(TITULO_LICK_1, COMPASSOS_H80_1),
            "", "Em/G"
    );

    private static final Lick H80_2 = new Lick(
            LICK_H80_2, PADRAO_H80_2, MODO_HEAVY_80S,
            TITULO_LICK_2, NOTAS_HEAVY_80S,
            "Lick 2 - Heavy 80s",
            construirTablaturaPenta(COMPASSOS_H80_2),
            construirAlphaTexPenta(TITULO_LICK_2, COMPASSOS_H80_2),
            "", "Em/G"
    );

    private static final Lick H80_3 = new Lick(
            LICK_H80_3, PADRAO_H80_3, MODO_HEAVY_80S,
            TITULO_LICK_3, NOTAS_HEAVY_80S,
            "Lick 3 - Heavy 80s",
            construirTablaturaPenta(COMPASSOS_H80_3),
            construirAlphaTexPenta(TITULO_LICK_3, COMPASSOS_H80_3),
            "", "Em/G"
    );

    private static final Lick H80_4 = new Lick(
            LICK_H80_4, PADRAO_H80_4, MODO_HEAVY_80S,
            TITULO_LICK_4, NOTAS_HEAVY_80S,
            "Lick 4 - Heavy 80s",
            construirTablaturaPenta(COMPASSOS_H80_4),
            construirAlphaTexPenta(TITULO_LICK_4, COMPASSOS_H80_4),
            "", "Em/G"
    );

    private static final Lick H80_5 = new Lick(
            LICK_H80_5, PADRAO_H80_5, MODO_HEAVY_80S,
            TITULO_LICK_5, NOTAS_HEAVY_80S,
            "Lick 5 - Heavy 80s",
            construirTablaturaPenta(COMPASSOS_H80_5),
            construirAlphaTexPenta(TITULO_LICK_5, COMPASSOS_H80_5),
            "", "Em/G"
    );

    private static final Lick H80_6 = new Lick(
            LICK_H80_6, PADRAO_H80_6, MODO_HEAVY_80S,
            TITULO_LICK_6, NOTAS_HEAVY_80S,
            "Lick 6 - Heavy 80s",
            construirTablaturaPenta(COMPASSOS_H80_6),
            construirAlphaTexPenta(TITULO_LICK_6, COMPASSOS_H80_6),
            "", "Em/G"
    );

    private static final Lick ARPEJOS_EM_1 = new Lick(
            LICK_ARPEJOS_EM_1, PADRAO_ARPEJOS_EM_1, MODO_ARPEJOS_EM,
            TITULO_LICK_1, NOTAS_ARPEJOS_EM,
            "Lick 1 - Arpejos (Em)",
            construirTablaturaPenta(COMPASSOS_ARPEJOS_EM_1),
            construirAlphaTexPenta(TITULO_LICK_1, COMPASSOS_ARPEJOS_EM_1),
            "", "Em/G"
    );

    private static final Lick ARPEJOS_EM_2 = new Lick(
            LICK_ARPEJOS_EM_2, PADRAO_ARPEJOS_EM_2, MODO_ARPEJOS_EM,
            TITULO_LICK_2, NOTAS_ARPEJOS_EM,
            "Lick 2 - Arpejos (Em)",
            construirTablaturaPenta(COMPASSOS_ARPEJOS_EM_2),
            construirAlphaTexPenta(TITULO_LICK_2, COMPASSOS_ARPEJOS_EM_2),
            "", "Em/G"
    );

    private static final Lick ARPEJOS_EM_3 = new Lick(
            LICK_ARPEJOS_EM_3, PADRAO_ARPEJOS_EM_3, MODO_ARPEJOS_EM,
            TITULO_LICK_3, NOTAS_ARPEJOS_EM,
            "Lick 3 - Arpejos (Em)",
            construirTablaturaPenta(COMPASSOS_ARPEJOS_EM_3),
            construirAlphaTexPenta(TITULO_LICK_3, COMPASSOS_ARPEJOS_EM_3),
            "", "Em/G"
    );

    private static final Lick ARPEJOS_EM_4 = new Lick(
            LICK_ARPEJOS_EM_4, PADRAO_ARPEJOS_EM_4, MODO_ARPEJOS_EM,
            TITULO_LICK_4, NOTAS_ARPEJOS_EM,
            "Lick 4 - Arpejos (Em)",
            construirTablaturaPenta(COMPASSOS_ARPEJOS_EM_4),
            construirAlphaTexPenta(TITULO_LICK_4, COMPASSOS_ARPEJOS_EM_4),
            "", "Em/G"
    );

    private static final Lick ARPEJOS_EM_5 = new Lick(
            LICK_ARPEJOS_EM_5, PADRAO_ARPEJOS_EM_5, MODO_ARPEJOS_EM,
            TITULO_LICK_5, NOTAS_ARPEJOS_EM,
            "Lick 5 - Arpejos (Em)",
            construirTablaturaPenta(COMPASSOS_ARPEJOS_EM_5),
            construirAlphaTexPenta(TITULO_LICK_5, COMPASSOS_ARPEJOS_EM_5),
            "", "Em/G"
    );

    private static final List<Lick> LICKS = List.of(
            FRIGIO_DOMINANTE, PENTA_BLUESY, PENTA_ZW, PENTA_03,
            ZW_1, ZW_2, ZW_3,
            BHL_1, BHL_2, BHL_3, BHL_4, BHL_5,
            BHL_6, BHL_7, BHL_8, BHL_9, BHL_10,
            H80_1, H80_2, H80_3, H80_4, H80_5, H80_6,
            ARPEJOS_EM_1, ARPEJOS_EM_2, ARPEJOS_EM_3, ARPEJOS_EM_4, ARPEJOS_EM_5
    );

    private static final Map<String, Lick> POR_ID = Map.ofEntries(
            Map.entry(LICK_FRIGIO_DOMINANTE, FRIGIO_DOMINANTE),
            Map.entry(LICK_PENTA_BLUESY, PENTA_BLUESY),
            Map.entry(LICK_PENTA_ZW, PENTA_ZW),
            Map.entry(LICK_PENTA_03, PENTA_03),
            Map.entry(LICK_ZW_1, ZW_1),
            Map.entry(LICK_ZW_2, ZW_2),
            Map.entry(LICK_ZW_3, ZW_3),
            Map.entry(LICK_BHL_1, BHL_1),
            Map.entry(LICK_BHL_2, BHL_2),
            Map.entry(LICK_BHL_3, BHL_3),
            Map.entry(LICK_BHL_4, BHL_4),
            Map.entry(LICK_BHL_5, BHL_5),
            Map.entry(LICK_BHL_6, BHL_6),
            Map.entry(LICK_BHL_7, BHL_7),
            Map.entry(LICK_BHL_8, BHL_8),
            Map.entry(LICK_BHL_9, BHL_9),
            Map.entry(LICK_BHL_10, BHL_10),
            Map.entry(LICK_H80_1, H80_1),
            Map.entry(LICK_H80_2, H80_2),
            Map.entry(LICK_H80_3, H80_3),
            Map.entry(LICK_H80_4, H80_4),
            Map.entry(LICK_H80_5, H80_5),
            Map.entry(LICK_H80_6, H80_6),
            Map.entry(LICK_ARPEJOS_EM_1, ARPEJOS_EM_1),
            Map.entry(LICK_ARPEJOS_EM_2, ARPEJOS_EM_2),
            Map.entry(LICK_ARPEJOS_EM_3, ARPEJOS_EM_3),
            Map.entry(LICK_ARPEJOS_EM_4, ARPEJOS_EM_4),
            Map.entry(LICK_ARPEJOS_EM_5, ARPEJOS_EM_5)
    );

    private static final Map<String, Lick> POR_PADRAO = Map.ofEntries(
            Map.entry(PADRAO_FRIGIO_DOMINANTE, FRIGIO_DOMINANTE),
            Map.entry(PADRAO_PENTA_BLUESY, PENTA_BLUESY),
            Map.entry(PADRAO_PENTA_ZW, PENTA_ZW),
            Map.entry(PADRAO_PENTA_03, PENTA_03),
            Map.entry(PADRAO_ZW_1, ZW_1),
            Map.entry(PADRAO_ZW_2, ZW_2),
            Map.entry(PADRAO_ZW_3, ZW_3),
            Map.entry(PADRAO_BHL_1, BHL_1),
            Map.entry(PADRAO_BHL_2, BHL_2),
            Map.entry(PADRAO_BHL_3, BHL_3),
            Map.entry(PADRAO_BHL_4, BHL_4),
            Map.entry(PADRAO_BHL_5, BHL_5),
            Map.entry(PADRAO_BHL_6, BHL_6),
            Map.entry(PADRAO_BHL_7, BHL_7),
            Map.entry(PADRAO_BHL_8, BHL_8),
            Map.entry(PADRAO_BHL_9, BHL_9),
            Map.entry(PADRAO_BHL_10, BHL_10),
            Map.entry(PADRAO_H80_1, H80_1),
            Map.entry(PADRAO_H80_2, H80_2),
            Map.entry(PADRAO_H80_3, H80_3),
            Map.entry(PADRAO_H80_4, H80_4),
            Map.entry(PADRAO_H80_5, H80_5),
            Map.entry(PADRAO_H80_6, H80_6),
            Map.entry(PADRAO_ARPEJOS_EM_1, ARPEJOS_EM_1),
            Map.entry(PADRAO_ARPEJOS_EM_2, ARPEJOS_EM_2),
            Map.entry(PADRAO_ARPEJOS_EM_3, ARPEJOS_EM_3),
            Map.entry(PADRAO_ARPEJOS_EM_4, ARPEJOS_EM_4),
            Map.entry(PADRAO_ARPEJOS_EM_5, ARPEJOS_EM_5)
    );

    private GeradorDeLicks() {
    }

    /** Busca pelo identificador legado usado antes dos licks entrarem em Padrão. */
    public static Lick buscar(String id) {
        return id == null ? null : POR_ID.get(id);
    }

    /** Busca pelo valor do seletor Padrão. */
    public static Lick porPadrao(String padraoOpcao) {
        return padraoOpcao == null ? null : POR_PADRAO.get(padraoOpcao);
    }

    /** Lista os licks na ordem desejada no dropdown. */
    public static List<Lick> listar() {
        return LICKS;
    }

    /** Lista apenas os licks do modo de estudo informado. */
    public static List<Lick> listarPorModo(String modo) {
        return LICKS.stream().filter(lick -> lick.modo().equals(modo)).toList();
    }

    /**
     * Nota exposta para auditoria/exportação (corda 1 = E4 no AlphaTab).
     *
     * @param tie        origem da ligadura no ASCII ({@code L}); não gera efeito no AlphaTex.
     * @param tieDestino destino da ligadura ({@code {t}} no alphaTex).
     * @param bendPontos valores do bend em quartos de tom, emitidos como {@code {b (v1 v2 ...)}};
     *                   o alphaTex distribui os offsets automaticamente (início, meio e fim),
     *                   então o release usa três valores (0, subida, volta). Vazio quando não há bend.
     */
    public record NotaDados(int corda, int traste, boolean bendFull, boolean vibrato,
                            boolean pullOff, boolean hammerOn, boolean slide,
                            boolean tie, boolean tieDestino, List<Integer> bendPontos) {
        public NotaDados(int corda, int traste, boolean bendFull, boolean vibrato,
                         boolean pullOff, boolean hammerOn, boolean slide,
                         boolean tie, boolean tieDestino) {
            this(corda, traste, bendFull, vibrato, pullOff, hammerOn, slide, tie, tieDestino,
                    bendFull ? List.of(0, 4) : List.of());
        }
    }

    /**
     * Golpe exposto para auditoria/exportação; unidades em semicolcheias.
     * {@code ponto} é derivado de {@code unidades == 6}: indica quarto pontuado
     * ({@code { d }} no alphaTex).
     */
    public record GolpeDados(double unidades, List<NotaDados> notas, String tuplet, boolean ponto, boolean parens) {
        public GolpeDados(double unidades, List<NotaDados> notas, String tuplet, boolean ponto) {
            this(unidades, notas, tuplet, ponto, false);
        }
    }

    /** Compasso exposto para auditoria/exportação; {@code tuplet} nulo quando não há. */
    public record CompassoDados(int numero, String duracao, String tuplet,
                                List<GolpeDados> golpes) {
    }

    /**
     * Estrutura musical de um lick, derivada das mesmas listas usadas para gerar
     * o AlphaTex. Serve de fonte única para auditoria e exportação JSON.
     */
    public static List<CompassoDados> compassosDe(String lickId) {
        if (LICK_FRIGIO_DOMINANTE.equals(lickId)) {
            List<GolpeDados> primeiro = COMPASSO_1.stream()
                    .map(nota -> golpeDe(nota, 1, null))
                    .toList();
            List<GolpeDados> segundo = new ArrayList<>();
            for (int i = 0; i < COMPASSO_2.size(); i++) {
                double unidades = i == COMPASSO_2.size() - 1 ? 4
                        : i >= FIM_SEMICOLCHEIAS_COMPASSO_2 && i < FIM_SEXTINAS_COMPASSO_2
                        ? 4.0 / 6.0 : 1;
                segundo.add(golpeDe(COMPASSO_2.get(i), unidades, null));
            }
            return List.of(new CompassoDados(1, ":16", null, primeiro),
                    new CompassoDados(2, ":4", "6:4", segundo));
        }

        List<Compasso> compassos = switch (lickId) {
            case LICK_PENTA_BLUESY -> COMPASSOS_BLUESY;
            case LICK_PENTA_ZW -> COMPASSOS_ZW;
            case LICK_PENTA_03 -> COMPASSOS_LICK_03;
            case LICK_ZW_1 -> COMPASSOS_ZW_1;
            case LICK_ZW_2 -> COMPASSOS_ZW_2;
            case LICK_ZW_3 -> COMPASSOS_ZW_3;
            case LICK_BHL_1 -> COMPASSOS_BHL_1;
            case LICK_BHL_2 -> COMPASSOS_BHL_2;
            case LICK_BHL_3 -> COMPASSOS_BHL_3;
            case LICK_BHL_4 -> COMPASSOS_BHL_4;
            case LICK_BHL_5 -> COMPASSOS_BHL_5;
            case LICK_BHL_6 -> COMPASSOS_BHL_6;
            case LICK_BHL_7 -> COMPASSOS_BHL_7;
            case LICK_BHL_8 -> COMPASSOS_BHL_8;
            case LICK_BHL_9 -> COMPASSOS_BHL_9;
            case LICK_BHL_10 -> COMPASSOS_BHL_10;
            case LICK_H80_1 -> COMPASSOS_H80_1;
            case LICK_H80_2 -> COMPASSOS_H80_2;
            case LICK_H80_3 -> COMPASSOS_H80_3;
            case LICK_H80_4 -> COMPASSOS_H80_4;
            case LICK_H80_5 -> COMPASSOS_H80_5;
            case LICK_H80_6 -> COMPASSOS_H80_6;
            case LICK_ARPEJOS_EM_1 -> COMPASSOS_ARPEJOS_EM_1;
            case LICK_ARPEJOS_EM_2 -> COMPASSOS_ARPEJOS_EM_2;
            case LICK_ARPEJOS_EM_3 -> COMPASSOS_ARPEJOS_EM_3;
            case LICK_ARPEJOS_EM_4 -> COMPASSOS_ARPEJOS_EM_4;
            case LICK_ARPEJOS_EM_5 -> COMPASSOS_ARPEJOS_EM_5;
            default -> throw new IllegalArgumentException("Lick desconhecido: " + lickId);
        };
        return compassos.stream()
                .map(c -> new CompassoDados(c.numero(), c.duracao(), c.tuplet(),
                        c.golpes().stream()
                                .map(g -> new GolpeDados(g.unidades(), g.notas().stream()
                                        .map(n -> new NotaDados(n.corda(), n.traste(),
                                                n.bendFull(), n.vibrato(), n.pullOff(),
                                                n.hammerOn(), n.slide(), n.tie(),
                                                n.tieDestino(), n.bendPontos()))
                                        .toList(), g.tuplet(), ehPontuada(g.unidades()), g.parens()))
                                .toList()))
                .toList();
    }

    private static GolpeDados golpeDe(NotaLick nota, double unidades, String tuplet) {
        return new GolpeDados(unidades,
                List.of(new NotaDados(nota.corda(), nota.traste(), false, nota.vibrato(),
                        false, false, false, false, false, List.of())), tuplet, ehPontuada(unidades));
    }

    /**
     * Lick pronto para exibição: escala, título simples, metadados, tablatura
     * ASCII, AlphaTex e o texto de referência preservado do exemplo original.
     */
    public record Lick(String id, String padraoOpcao, String modo, String titulo,
                       String notasFormatadas, String nomePadrao, String tablatura,
                       String alphaTex, String referencia, String tonica) {
    }

    private record NotaLick(int corda, int traste, boolean vibrato) {
        NotaLick(int corda, int traste) {
            this(corda, traste, false);
        }
    }

    /** Nota em um golpe; corda 1 = E4 no AlphaTab. */
    private record NotaEvento(int corda, int traste, boolean bendFull, boolean vibrato,
                              boolean pullOff, boolean hammerOn, boolean slide,
                              boolean tie, boolean tieDestino, List<Integer> bendPontos) {
        NotaEvento(int corda, int traste, boolean bendFull, boolean vibrato,
                   boolean pullOff, boolean hammerOn, boolean slide,
                   boolean tie, boolean tieDestino) {
            this(corda, traste, bendFull, vibrato, pullOff, hammerOn, slide, tie, tieDestino,
                    bendFull ? List.of(0, 4) : List.of());
        }
    }

    /** Golpe (uma ou mais notas simultâneas, ou pausa) com duração em semicolcheias. */
    private record Golpe(List<NotaEvento> notas, double unidades, String tuplet, boolean parens) {
        Golpe(List<NotaEvento> notas, double unidades, String tuplet) {
            this(notas, unidades, tuplet, false);
        }
    }

    /** Compasso com duração base, quiáltera opcional e golpes. */
    private record Compasso(int numero, String duracao, String tuplet, List<Golpe> golpes) {
    }

    private static NotaEvento n(int corda, int traste) {
        return new NotaEvento(corda, traste, false, false, false, false, false, false, false, List.of());
    }

    /** Bend "full" do PDF: dois semitons = 4 quartos de tom no alphaTex. */
    private static NotaEvento bend(int corda, int traste) {
        return new NotaEvento(corda, traste, true, false, false, false, false, false, false, List.of(0, 4));
    }

    /**
     * Bend com valores explícitos em quartos de tom, emitidos como {@code {b (v1 v2 ...)}}.
     * Os offsets são distribuídos automaticamente pelo alphaTex.
     * Ex.: {@code 0,4,30,4,60,0} representa bend até 2 semitons e release.
     */
    private static NotaEvento bend(int corda, int traste, int... pontos) {
        List<Integer> lista = new ArrayList<>(pontos.length);
        for (int p : pontos) {
            lista.add(p);
        }
        return new NotaEvento(corda, traste, false, false, false, false, false, false, false, List.copyOf(lista));
    }

    /**
     * Bend release do arquivo de referência: sobe 2 semitons (4 quartos de tom),
     * sustenta no topo e volta ao valor de origem. Os quatro pontos
     * ({@code {b (0 4 4 0)}}) distribuem o movimento em 0%, 33%, 66% e 100% da
     * nota, preservando o release dentro da duração original.
     */
    private static NotaEvento bendRelease(NotaEvento nota) {
        return new NotaEvento(nota.corda(), nota.traste(), nota.bendFull(), nota.vibrato(),
                nota.pullOff(), nota.hammerOn(), nota.slide(), nota.tie(), nota.tieDestino(),
                List.of(0, 4, 4, 0));
    }

    /** Vibrato na nota: {@code ~} no ASCII e {@code { v }} no alphaTex. */
    private static NotaEvento vibrato(NotaEvento nota) {
        return new NotaEvento(nota.corda(), nota.traste(), nota.bendFull(), true,
                nota.pullOff(), nota.hammerOn(), nota.slide(), nota.tie(), nota.tieDestino(),
                nota.bendPontos());
    }

    /**
     * Pull-off: o {@code {h}} vai na nota de casa maior; o AlphaTab deduz a
     * direção da ligadura pela casa da nota seguinte na mesma corda.
     */
    private static NotaEvento pull(int corda, int traste) {
        return new NotaEvento(corda, traste, false, false, true, false, false, false, false, List.of());
    }

    /** Hammer-on: mesma ligadura {@code {h}}, com a casa seguinte mais aguda. */
    private static NotaEvento hammer(int corda, int traste) {
        return new NotaEvento(corda, traste, false, false, false, true, false, false, false, List.of());
    }

    /** Slide legato ({@code {sl}}) até a próxima nota da mesma corda. */
    private static NotaEvento slide(int corda, int traste) {
        return new NotaEvento(corda, traste, false, false, false, false, true, false, false, List.of());
    }

    /** Origem da ligadura: {@code L} no ASCII; o alphaTex marca o destino. */
    private static NotaEvento tie(int corda, int traste) {
        return new NotaEvento(corda, traste, false, false, false, false, false, true, false, List.of());
    }

    /**
     * Destino da ligadura: o alphaTex 1.8.4 marca a nota ligada à anterior com
     * a propriedade {@code {t}} (isTieDestination), não na origem com {@code L}
     * no ASCII. O prefixo {@code -} não serve: {@code -14.4} vira casa negativa.
     */
    private static NotaEvento destinoTie(NotaEvento nota) {
        return new NotaEvento(nota.corda(), nota.traste(), nota.bendFull(), nota.vibrato(),
                nota.pullOff(), nota.hammerOn(), nota.slide(), nota.tie(), true, nota.bendPontos());
    }

    private static Golpe g(double unidades, NotaEvento... notas) {
        return new Golpe(List.of(notas), unidades, null);
    }

    /** Colcheia de tercina: 12 notas ocupam 16 semicolcheias (4/3 cada uma). */
    private static Golpe t(NotaEvento... notas) {
        return new Golpe(List.of(notas), 4.0 / 3.0, null);
    }

    /** Colcheia de tercina local, com quiáltera registrada no golpe. */
    private static Golpe t3(NotaEvento... notas) {
        return new Golpe(List.of(notas), 4.0 / 3.0, "3");
    }

    /** Semicolcheia de tercina: 3 notas ocupam 2 semicolcheias (2/3 cada uma). */
    private static Golpe t16(NotaEvento... notas) {
        return new Golpe(List.of(notas), 2.0 / 3.0, "3");
    }

    /** Semicolcheia de sextina: 6 notas ocupam 4 semicolcheias (4/6 cada uma). */
    private static Golpe s6(NotaEvento... notas) {
        return new Golpe(List.of(notas), 4.0 / 6.0, "6");
    }

    /** Marca nota/golpe entre parênteses na renderização AlphaTab. */
    private static NotaEvento parens(NotaEvento nota) {
        return nota;
    }

    private static Golpe parens(Golpe golpe) {
        return new Golpe(golpe.notas(), golpe.unidades(), golpe.tuplet(), true);
    }

    /** Cabeçalho AlphaTex compartilhado por todos os licks (afinação, timbre, 4/4). */
    private static StringBuilder cabecalhoAlphaTex(String titulo) {
        StringBuilder tex = new StringBuilder();
        tex.append("\\title \"").append(titulo).append("\"\n");
        tex.append(TUNING);
        tex.append(INSTRUMENTO);
        tex.append("\\ts ").append(COMPASSO_4_4).append('\n');
        tex.append("\\ks C\n");
        return tex;
    }

    private static String construirAlphaTex() {
        StringBuilder tex = cabecalhoAlphaTex(TITULO_LICK_1);

        tex.append(":16 ");
        adicionarNotas(tex, COMPASSO_1);
        tex.append("|\n");

        tex.append(":16 ");
        adicionarNotas(tex, COMPASSO_2.subList(0, FIM_SEMICOLCHEIAS_COMPASSO_2));

        tex.append(":16 { tu 6 } ");
        adicionarNotas(tex, COMPASSO_2.subList(FIM_SEMICOLCHEIAS_COMPASSO_2,
                FIM_SEXTINAS_COMPASSO_2));

        tex.append(":4 ");
        adicionarNota(tex, COMPASSO_2.get(FIM_SEXTINAS_COMPASSO_2));
        tex.append("|\n");
        return tex.toString();
    }

    private static void adicionarNotas(StringBuilder tex, List<NotaLick> notas) {
        for (NotaLick nota : notas) {
            adicionarNota(tex, nota);
        }
    }

    private static void adicionarNota(StringBuilder tex, NotaLick nota) {
        tex.append(nota.traste()).append('.').append(nota.corda());
        if (nota.vibrato()) {
            tex.append("{ v }");
        }
        tex.append(' ');
    }

    /**
     * Emite cada compasso usando as duracoes reais dos golpes: o compasso pode
     * trocar de ":8" para ":16", usar uma unica quiAltera (:8 tu 3) ou uma
     * quiáltera local (:16 tu 3) em apenas alguns golpes.
     */
    private static String construirAlphaTexPenta(String titulo, List<Compasso> compassos) {
        StringBuilder tex = cabecalhoAlphaTex(titulo);

        for (Compasso compasso : compassos) {
            Double duracaoAtual = null;
            String tupletAtual = compasso.tuplet();
            if (compasso.tuplet() != null) {
                // A quiáltera global cobre todos os golpes; misturar durações ou
                // razões diferentes deixaria o alphaTex silenciosamente errado.
                double base = compasso.golpes().get(0).unidades();
                validarTuplet(compasso.tuplet(), base);
                for (Golpe golpe : compasso.golpes()) {
                    validarTuplet(compasso.tuplet(), golpe.unidades());
                    if (!mesmaDuracao(base, golpe.unidades())
                            || (golpe.tuplet() != null && !compasso.tuplet().equals(golpe.tuplet()))) {
                        throw new IllegalArgumentException(
                                "Compasso " + compasso.numero() + " tem quiáltera global e golpes heterogêneos");
                    }
                }
                // Tercinas usam a duracao base do compasso para todos os golpes.
                tex.append(compasso.duracao()).append(' ');
                tex.append("{ tu ").append(compasso.tuplet()).append(" } ");
                duracaoAtual = base;
            }
            for (Golpe golpe : compasso.golpes()) {
                boolean duracaoTrocada = false;
                if (compasso.tuplet() == null) {
                    if (!mesmaDuracao(duracaoAtual, golpe.unidades())) {
                        tex.append(duracaoParaUnidades(golpe.unidades())).append(' ');
                        duracaoAtual = golpe.unidades();
                        tupletAtual = null;
                        duracaoTrocada = true;
                    }
                    if (golpe.tuplet() != null) {
                        validarTuplet(golpe.tuplet(), golpe.unidades());
                        if (!golpe.tuplet().equals(tupletAtual)) {
                            // `{ tu }` é propriedade de duração: precisa vir logo
                            // após o ':' do mesmo beat, senão cai em AT212.
                            if (!duracaoTrocada) {
                                throw new IllegalArgumentException(
                                        "Quiáltera local exige troca de duração no compasso " + compasso.numero());
                            }
                            tex.append("{ tu ").append(golpe.tuplet()).append(" } ");
                            tupletAtual = golpe.tuplet();
                        }
                    }
                }
                if (ehTercina(golpe.unidades()) && tupletAtual == null) {
                    throw new IllegalArgumentException(
                            "Golpe de tercina sem quiáltera ativa no compasso " + compasso.numero());
                }
                if (golpe.parens()) {
                    tex.append("{ par ( ");
                }
                if (golpe.notas().isEmpty()) {
                    tex.append("r ");
                } else if (golpe.notas().size() == 1) {
                    adicionarNotaEvento(tex, golpe.notas().get(0));
                    tex.append(' ');
                } else {
                    tex.append('(');
                    for (NotaEvento nota : golpe.notas()) {
                        adicionarNotaEvento(tex, nota);
                        tex.append(' ');
                    }
                    tex.append(") ");
                }
                if (golpe.parens()) {
                    tex.append(") } ");
                }
                if (ehPontuada(golpe.unidades())) {
                    // Propriedade de beat: `{ d }` = duração pontuada (6 = quarto, 12 = mínima).
                    tex.append("{ d } ");
                }
            }
            tex.append("|\n");
        }
        return tex.toString();
    }

    private static boolean mesmaDuracao(Double atual, double proxima) {
        return atual != null && Math.abs(atual - proxima) < 0.0001;
    }

    /** Durações pontuadas: 6 unidades (quarto pontuado) e 12 unidades (mínima pontuada). */
    private static boolean ehPontuada(double unidades) {
        return mesmaDuracao(unidades, 6.0) || mesmaDuracao(unidades, 12.0);
    }

    /** Unidades de uma colcheia (4/3) ou semicolcheia (2/3) de tercina 3:2. */
    private static boolean ehTercina(double unidades) {
        return Math.abs(unidades - 4.0 / 3.0) < 0.0001 || Math.abs(unidades - 2.0 / 3.0) < 0.0001;
    }

    /** Garante que a razão da quiáltera casa com as unidades do golpe. */
    private static void validarTuplet(String tuplet, double unidades) {
        if ("3".equals(tuplet)) {
            if (!ehTercina(unidades)) {
                throw new IllegalArgumentException("Tercina 3:2 exige 4/3 ou 2/3 unidades, recebido " + unidades);
            }
        } else if ("6".equals(tuplet) || "6:4".equals(tuplet)) {
            if (Math.abs(unidades - 4.0 / 6.0) >= 0.0001) {
                throw new IllegalArgumentException("Sextina 6:4 exige 4/6 unidades, recebido " + unidades);
            }
        } else {
            throw new IllegalArgumentException("Quiáltera não suportada no alphaTex: " + tuplet);
        }
    }

    /**
     * Converte unidades de semicolcheia na duracao correspondente do alphaTex.
     * Frações 4/3 e 2/3 só são válidas com quiáltera 3:2 ativa (validado em
     * {@link #construirAlphaTexPenta}); caso contrário virariam :8 e :16 comuns.
     */
    private static String duracaoParaUnidades(double unidades) {
        if (Math.abs(unidades - 16.0) < 0.0001) {
            return ":1";
        }
        if (Math.abs(unidades - 12.0) < 0.0001 || Math.abs(unidades - 8.0) < 0.0001) {
            // 12 unidades = mínima pontuada; o ponto vem de `ehPontuada`.
            return ":2";
        }
        if (Math.abs(unidades - 6.0) < 0.0001 || Math.abs(unidades - 4.0) < 0.0001) {
            // 6 unidades = quarto pontuado; o ponto vem de `Golpe.ponto()`.
            return ":4";
        }
        if (Math.abs(unidades - 2.0) < 0.0001 || Math.abs(unidades - 4.0 / 3.0) < 0.0001) {
            return ":8";
        }
        if (Math.abs(unidades - 1.0) < 0.0001
                || Math.abs(unidades - 2.0 / 3.0) < 0.0001
                || Math.abs(unidades - 4.0 / 6.0) < 0.0001) {
            return ":16";
        }
        if (Math.abs(unidades - 0.5) < 0.0001) {
            return ":32";
        }
        throw new IllegalArgumentException("Duracao nao suportada no alphaTex: " + unidades);
    }

    private static void adicionarNotaEvento(StringBuilder tex, NotaEvento nota) {
        // O alphaTex 1.8.4 aceita apenas um bloco de propriedades por nota. Dois
        // blocos seguidos (ex.: {t}{h}) fazem o segundo virar propriedade
        // desconhecida (AT205). Por isso todas as propriedades da mesma nota vão
        // num único bloco: { t h }, { b (0 4 0) }, { sl }, etc.
        tex.append(nota.traste()).append('.').append(nota.corda());
        List<String> propriedades = new ArrayList<>(4);
        if (nota.tieDestino()) {
            propriedades.add("t");
        }
        if (!nota.bendPontos().isEmpty()) {
            StringBuilder bend = new StringBuilder("b (");
            for (int i = 0; i < nota.bendPontos().size(); i++) {
                if (i > 0) {
                    bend.append(' ');
                }
                bend.append(nota.bendPontos().get(i));
            }
            propriedades.add(bend.append(')').toString());
        }
        if (nota.pullOff() || nota.hammerOn()) {
            propriedades.add("h");
        }
        if (nota.slide()) {
            propriedades.add("sl");
        }
        if (nota.vibrato()) {
            propriedades.add("v");
        }
        if (!propriedades.isEmpty()) {
            tex.append("{ ").append(String.join(" ", propriedades)).append(" }");
        }
    }

    private static String construirTablatura() {
        StringBuilder[] linhas = novaGrade();

        adicionarCompasso(linhas, COMPASSO_1, COMPASSO_1.size());
        adicionarSeparador(linhas);
        adicionarCompasso(linhas, COMPASSO_2, COMPASSO_2.size());
        adicionarSeparador(linhas);

        return finalizarGrade(linhas);
    }

    private static void adicionarCompasso(StringBuilder[] linhas, List<NotaLick> notas, int colunas) {
        for (int coluna = 0; coluna < colunas; coluna++) {
            NotaLick nota = coluna < notas.size() ? notas.get(coluna) : null;
            for (int corda = 1; corda <= linhas.length; corda++) {
                StringBuilder linha = linhas[corda - 1];
                if (nota != null && nota.corda() == corda) {
                    String valor = String.valueOf(nota.traste());
                    if (nota.vibrato()) {
                        valor += "~";
                    }
                    linha.append(String.format("%-3s", valor).replace(' ', '-'));
                } else {
                    linha.append("---");
                }
            }
        }
    }

    private static String construirTablaturaPenta(List<Compasso> compassos) {
        StringBuilder[] linhas = novaGrade();
        for (Compasso compasso : compassos) {
            for (Golpe golpe : compasso.golpes()) {
                for (int corda = 1; corda <= linhas.length; corda++) {
                    int cordaAtual = corda;
                    NotaEvento nota = golpe.notas().stream()
                            .filter(candidato -> candidato.corda() == cordaAtual)
                            .findFirst()
                            .orElse(null);
                    if (nota == null) {
                        linhas[cordaAtual - 1].append("---");
                    } else {
                        String valor = Integer.toString(nota.traste());
                        if (nota.bendFull() || !nota.bendPontos().isEmpty()) {
                            valor += "b";
                        }
                        if (nota.pullOff()) {
                            valor += "p";
                        }
                        if (nota.hammerOn()) {
                            valor += "h";
                        }
                        if (nota.slide()) {
                            valor += "s";
                        }
                        if (nota.tie()) {
                            valor += "L";
                        }
                        linhas[cordaAtual - 1].append(String.format("%-3s", valor).replace(' ', '-'));
                    }
                }
            }
            adicionarSeparador(linhas);
        }
        return finalizarGrade(linhas);
    }

    /** Cria as seis linhas da tablatura ASCII (corda 1 = e, corda 6 = E). */
    private static StringBuilder[] novaGrade() {
        String[] nomesCordas = {"e", "B", "G", "D", "A", "E"};
        StringBuilder[] linhas = new StringBuilder[nomesCordas.length];
        for (int i = 0; i < nomesCordas.length; i++) {
            linhas[i] = new StringBuilder(nomesCordas[i]).append(" |");
        }
        return linhas;
    }

    private static String finalizarGrade(StringBuilder[] linhas) {
        return String.join(System.lineSeparator(),
                Arrays.stream(linhas).map(StringBuilder::toString).toList());
    }

    private static void adicionarSeparador(StringBuilder[] linhas) {
        for (StringBuilder linha : linhas) {
            linha.append('|');
        }
    }
}
