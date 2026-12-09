package io.github.krisner94.harpia.config;

/**
 * Contexto para obten\u00e7\u00e3o de valores de configuraç\u00e3o durante a resolu\u00e7\u00e3o
 * de uma {@link HarpiaConfigSource}.
 *
 * <p>Esta \u00e9 uma interface do framework Harpia, independente de qualquer
 * contêiner ou especificaç\u00e3o externa.</p>
 */
public interface HarpiaConfigSourceContext {

    /**
     * Retorna o valor de uma propriedade de configuraç\u00e3o pelo nome.
     *
     * @param name nome da propriedade
     * @return o valor, ou {@code null} se n\u00e3o houver
     */
    String getValue(String name);

    /**
     * Retorna os perfis ativos do contexto de configuraç\u00e3o.
     *
     * @return conjunto de perfis ativos
     */
    java.util.Set<String> getProfiles();
}
