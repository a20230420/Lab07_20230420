package com.sdn.controller;

import com.sdn.model.NetworkEvent;
import org.apache.pekko.actor.AbstractActor;
import org.apache.pekko.actor.Props;

import java.util.HashMap;
import java.util.Map;

public class SDNControllerActor extends AbstractActor {

    private final Map<String, Integer> messageCount = new HashMap<>();

    public static Props props() {
        return Props.create(SDNControllerActor.class);
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder()
                .match(NetworkEvent.class, this::handleNetworkEvent)
                .build();
    }

    private void handleNetworkEvent(NetworkEvent event) {
        messageCount.merge(event.switchId(), 1, Integer::sum);
        int total = messageCount.get(event.switchId());

        System.out.printf(
                "[CONTROLLER] ✔ Mensaje #%d recibido%n" +
                "             Switch ID : %s%n" +
                "             Actor Path: %s%n" +
                "             Evento    : %s%n" +
                "             Timestamp : %d%n%n",
                total,
                event.switchId(),
                getSender().path(),
                event.eventType(),
                event.timestamp()
        );
    }
}
