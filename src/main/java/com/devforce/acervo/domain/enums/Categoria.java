package com.devforce.acervo.domain.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Categoria {

    BIBLIA("Bíblia e Escritura"),
    TEOLOGIA_BIBLICA("Teologia Bíblica"),
    TEOLOGIA_SISTEMATICA("Teologia Sistemática"),
    EVANGELISMO_DISCIPULADO("Evangelismo e Discipulado"),
    DEVOCIONAL("Devocional e Vida Cristã"),
    HISTORIA_CRISTIANISMO("História do Cristianismo"),
    BIOGRAFIA("Biografias e Testemunhos"),
    LITURGIA_HINARIO("Liturgia, Hinários e Partituras"),
    INFANTOJUVENIL("Infantil e Juvenil"),
    COMENTARIO_BIBLICO("Comentários e Estudos Bíblicos"),
    PERIODICO("Periódicos, Revistas e Boletins"),
    DOCUMENTO_HISTORICO("Documentos Históricos e Atas"),
    MIDIA("Áudio, Vídeo e Multimídia"),
    COSMOVISAO("Cosmovisão Cristã"),
    GEOGRAFIA_ARQUEOLOGIA("Geografia e Arqueologia"),
    HOMILETICA("Homilética e Oratória"),
    APOLOGETICA("Apologética e Religiões"),
    ETICA_CRISTA("Ética Cristã"),
    ACONSELHAMENTO("Aconselhamento Cristão"),
    LIDERANCA("Liderança"),
    EDUCACAO_CRISTA("Educação Cristã"),
    FILOSOFIA_SOCIOLOGIA("Filosofia e Sociologia"),
    LINGUAS("Grego, Hebraico e outros idiomas"),
    HERMENEUTICA("Hermenêutica e Interpretação Bíblica"),
    OUTROS("Outros");

    private final String descricao;
}