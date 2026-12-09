package io.github.krisner94.harpia.config;

import java.util.Set;

/**
 * Provedor de fontes de configuraç\u00e3o do framework Harpia.
 *
 * <p>Implementa\u00e7\u00f5es deste provedor s\u00e3o descobertas via
 * {@link java.util.ServiceLoader} e usadas para criar inst\u00e2ncias de
 * {@link HarpiaConfigSource} durante a inicializa\u00e7\u00e3o do Harpia.</p>
 */
public interface HarpiaConfigSourceProvider {

    /**
     * Retorna as fontes de configuraç\u00e3o disponíveis neste provedor.
     *
     * @param context contexto de configuraç\u00e3o para resolu\u00e7\u00e3o de valores
     * @return conjunto de fontes de configuraç\u00e3o (pode estar vazio)
     */
    Set<HarpiaConfigSource> getConfigSources(HarpiaConfigSourceContext context);
}
