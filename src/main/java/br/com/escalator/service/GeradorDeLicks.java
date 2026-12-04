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

    /** Valores do seletor Padrão (depois dos 41 padrões já existentes). */
    public static final String PADRAO_FRIGIO_DOMINANTE = "42";
    public static final String PADRAO_PENTA_BLUESY = "43";
    public static final String PADRAO_PENTA_ZW = "44";
    public static final String PADRAO_PENTA_03 = "45";
    public static final String PADRAO_ZW_1 = "46";
    public static final String PADRAO_ZW_2 = "47";
    public static final String PADRAO_ZW_3 = "48";

    /** Modos de estudo que possuem licks (valor do seletor {@code modo}). */
    public static final String MODO_PENTA_M7 = "3";
    public static final String MODO_MENOR_HARMONICA = "5";
    /** Modo exclusivo do grupo Zakk Wylde: não é escala de estudo. */
    public static final String MODO_ZAKK_WYLDE = "14";

    private static final String TITULO_LICK_1 = "Lick 1";
    private static final String TITULO_LICK_2 = "Lick 2";
    private static final String TITULO_LICK_3 = "Lick 3";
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

    /** Classes tocadas nos três licks: pentatônica de Em mais A#, com tônica E. */
    private static final String NOTAS_ZAKK_WYLDE = "[E, F#, G, A, A#, B, D]";

    private static final Lick FRIGIO_DOMINANTE = new Lick(
            LICK_FRIGIO_DOMINANTE, PADRAO_FRIGIO_DOMINANTE, MODO_MENOR_HARMONICA,
            TITULO_LICK_1, NOTAS_FRIGIO_DOMINANTE,
            "Lick 1 - Menor Harmônica (Frígio Dominante)",
            construirTablatura(), construirAlphaTex(), ""
    );

    private static final Lick PENTA_BLUESY = new Lick(
            LICK_PENTA_BLUESY, PADRAO_PENTA_BLUESY, MODO_PENTA_M7,
            TITULO_LICK_1, "[A, C, D, E, G]",
            "Lick 1 - Pentatônica m7",
            construirTablaturaPenta(COMPASSOS_BLUESY),
            construirAlphaTexPenta(TITULO_LICK_1, COMPASSOS_BLUESY),
            "Frase bluesy, muito usada no rock clássico e heavy tradicional."
    );

    private static final Lick PENTA_ZW = new Lick(
            LICK_PENTA_ZW, PADRAO_PENTA_ZW, MODO_PENTA_M7,
            TITULO_LICK_2, "[A, C, D, E, G]",
            "Lick 2 - Pentatônica m7",
            construirTablaturaPenta(COMPASSOS_ZW),
            construirAlphaTexPenta(TITULO_LICK_2, COMPASSOS_ZW),
            "Frase estilo ZW (Zakk Wylde) no primeiro shape da penta de Am."
    );

    private static final Lick PENTA_03 = new Lick(
            LICK_PENTA_03, PADRAO_PENTA_03, MODO_PENTA_M7,
            TITULO_LICK_3, "[A, C, D, E, G]",
            "Lick 3 - Pentatônica m7",
            construirTablaturaPenta(COMPASSOS_LICK_03),
            construirAlphaTexPenta(TITULO_LICK_3, COMPASSOS_LICK_03),
            ""
    );

    private static final Lick ZW_1 = new Lick(
            LICK_ZW_1, PADRAO_ZW_1, MODO_ZAKK_WYLDE,
            TITULO_LICK_1, NOTAS_ZAKK_WYLDE,
            "Lick 1 - Zakk Wylde",
            construirTablaturaPenta(COMPASSOS_ZW_1),
            construirAlphaTexPenta(TITULO_LICK_1, COMPASSOS_ZW_1),
            ""
    );

    private static final Lick ZW_2 = new Lick(
            LICK_ZW_2, PADRAO_ZW_2, MODO_ZAKK_WYLDE,
            TITULO_LICK_2, NOTAS_ZAKK_WYLDE,
            "Lick 2 - Zakk Wylde",
            construirTablaturaPenta(COMPASSOS_ZW_2),
            construirAlphaTexPenta(TITULO_LICK_2, COMPASSOS_ZW_2),
            ""
    );

    private static final Lick ZW_3 = new Lick(
            LICK_ZW_3, PADRAO_ZW_3, MODO_ZAKK_WYLDE,
            TITULO_LICK_3, NOTAS_ZAKK_WYLDE,
            "Lick 3 - Zakk Wylde",
            construirTablaturaPenta(COMPASSOS_ZW_3),
            construirAlphaTexPenta(TITULO_LICK_3, COMPASSOS_ZW_3),
            ""
    );

    private static final List<Lick> LICKS = List.of(
            FRIGIO_DOMINANTE, PENTA_BLUESY, PENTA_ZW, PENTA_03,
            ZW_1, ZW_2, ZW_3
    );

    private static final Map<String, Lick> POR_ID = Map.of(
            LICK_FRIGIO_DOMINANTE, FRIGIO_DOMINANTE,
            LICK_PENTA_BLUESY, PENTA_BLUESY,
            LICK_PENTA_ZW, PENTA_ZW,
            LICK_PENTA_03, PENTA_03,
            LICK_ZW_1, ZW_1,
            LICK_ZW_2, ZW_2,
            LICK_ZW_3, ZW_3
    );

    private static final Map<String, Lick> POR_PADRAO = Map.of(
            PADRAO_FRIGIO_DOMINANTE, FRIGIO_DOMINANTE,
            PADRAO_PENTA_BLUESY, PENTA_BLUESY,
            PADRAO_PENTA_ZW, PENTA_ZW,
            PADRAO_PENTA_03, PENTA_03,
            PADRAO_ZW_1, ZW_1,
            PADRAO_ZW_2, ZW_2,
            PADRAO_ZW_3, ZW_3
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
                                        .toList(), g.tuplet(), mesmaDuracao(g.unidades(), 6.0), g.parens()))
                                .toList()))
                .toList();
    }

    private static GolpeDados golpeDe(NotaLick nota, double unidades, String tuplet) {
        return new GolpeDados(unidades,
                List.of(new NotaDados(nota.corda(), nota.traste(), false, nota.vibrato(),
                        false, false, false, false, false, List.of())), tuplet, mesmaDuracao(unidades, 6.0));
    }

    /**
     * Lick pronto para exibição: escala, título simples, metadados, tablatura
     * ASCII, AlphaTex e o texto de referência preservado do exemplo original.
     */
    public record Lick(String id, String padraoOpcao, String modo, String titulo,
                       String notasFormatadas, String nomePadrao, String tablatura,
                       String alphaTex, String referencia) {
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
                if (mesmaDuracao(golpe.unidades(), 6.0)) {
                    // Propriedade de beat: `17.1 { d }` = quarto pontuado (6 unidades).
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
        if (Math.abs(unidades - 8.0) < 0.0001) {
            return ":2";
        }
        if (Math.abs(unidades - 6.0) < 0.0001 || Math.abs(unidades - 4.0) < 0.0001) {
            // 6 unidades = quarto pontuado; o ponto vem de `Golpe.ponto()`.
            return ":4";
        }
        if (Math.abs(unidades - 2.0) < 0.0001 || Math.abs(unidades - 4.0 / 3.0) < 0.0001) {
            return ":8";
        }
        if (Math.abs(unidades - 1.0) < 0.0001 || Math.abs(unidades - 2.0 / 3.0) < 0.0001) {
            return ":16";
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
                        if (nota.bendFull()) {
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
