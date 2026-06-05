package com.sdn.switchnode;

import com.sdn.model.NetworkEvent;
import org.apache.pekko.actor.AbstractActor;
import org.apache.pekko.actor.ActorSelection;
import org.apache.pekko.actor.Cancellable;
import org.apache.pekko.actor.Props;

import java.time.Duration;

public class SwitchActor extends AbstractActor {

    private final String switchId;
    private Cancellable scheduledTask;

    private static final String CONTROLLER_PATH =
            "pekko://SDNSystem@controller:2551/user/sdn-controller";

    private static class Tick {}

    public SwitchActor(String switchId) {
        this.switchId = switchId;
    }

    public static Props props(String switchId) {
        return Props.create(SwitchActor.class, switchId);
    }

    @Override
    public void preStart() {
        scheduledTask = getContext().getSystem().scheduler().scheduleWithFixedDelay(
                Duration.ofSeconds(5),   // initialDelay
                Duration.ofSeconds(3),   // intervalo
                getSelf(),
                new Tick(),
                getContext().getDispatcher(),
                getSelf()
        );
        System.out.printf("[SWITCH-%s] Actor iniciado. Comenzará a enviar eventos en 5s...%n", switchId);
    }

    @Override
    public void postStop() {
        if (scheduledTask != null) {
            scheduledTask.cancel();
        }
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder()
                .match(Tick.class, t -> sendTelemetry())
                .build();
    }

    private void sendTelemetry() {
        ActorSelection controller = getContext().actorSelection(CONTROLLER_PATH);

        NetworkEvent event = new NetworkEvent(
                switchId,
                "LINK_UP",
                System.currentTimeMillis()
        );

        controller.tell(event, getSelf());

        System.out.printf("[SWITCH-%s] Evento enviado → tipo: %s | ts: %d%n",
                switchId, event.eventType(), event.timestamp());
    }
}
