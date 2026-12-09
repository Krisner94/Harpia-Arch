package io.github.krisner94.harpia.config;

/**
 * Representa um valor de configuração resolvido por um contexto de configuração.
 *
 * <p>Esta \u00e9 uma interface do framework Harpia, independente de qualquer
 * contêiner ou especificaç\u00e3o externa (MicroProfile Config, Spring Environment, etc.).</p>
 *
 * @param <V> tipo do valor
 */
public interface HarpiaConfigValue<V> {

    /**
     * Retorna o valor da configuração, ou {@code null} se n\u00e3o houver valor definido.
     *
     * @return o valor, ou {@code null}
     */
    V getValue();

    /**
     * Indica se o valor est\u00e1 presente.
     *
     * @return {@code true} se houver um valor, {@code false} caso contr\u00e1rio
     */
    boolean isPresent();
}
