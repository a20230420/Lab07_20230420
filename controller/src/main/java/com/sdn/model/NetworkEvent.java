package com.sdn.model;

/**
 * Mensaje de cada switch al controlador.
 */
public record NetworkEvent(
        String switchId,
        String eventType,
        long timestamp
) implements SdnMessage {}
