package io.github.krisner94.harpia.config;

import java.util.Set;

/**
 * Fonte de configuraç\u00e3o gen\u00e9rica do framework Harpia.
 *
 * <p>Esta \u00e9 uma interface do framework Harpia, independente de qualquer
 * contêiner ou especificaç\u00e3o externa. Implementa\u00e7\u00f5es podem ser
 * registradas para resolver valores de configuraç\u00e3o a partir de provedores
 * externos (OCI Vault, OpenBao, AWS Secrets Manager, etc.).</p>
 */
public interface HarpiaConfigSource {

    /**
     * Nome l\u00f3gico desta fonte de configuraç\u00e3o.
     *
     * @return nome da fonte
     */
    String getName();

    /**
     * Ordem de preced\u00eancia da fonte. Valores menores t\u00eam maior prioridade.
     *
     * @return a ordem
     */
    int getOrdinal();

    /**
     * Retorna os nomes das propriedades conhecidas por esta fonte.
     *
     * @return conjunto de nomes de propriedades
     */
    Set<String> getPropertyNames();

    /**
     * Resolve o valor de uma propriedade pelo nome.
     *
     * @param propertyName nome da propriedade
     * @return o valor, ou {@code null} se n\u00e3o houver
     */
    String getValue(String propertyName);
}
