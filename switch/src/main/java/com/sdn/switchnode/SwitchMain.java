package com.sdn.switchnode;

import org.apache.pekko.actor.ActorRef;
import org.apache.pekko.actor.ActorSystem;

public class SwitchMain {

    public static void main(String[] args) {
        String switchId = System.getenv().getOrDefault("SWITCH_ID", "unknown-switch");

        ActorSystem system = ActorSystem.create("SDNSystem");

        ActorRef switchActor = system.actorOf(SwitchActor.props(switchId), "switch-" + switchId);

        System.out.println("=================================================");
        System.out.printf("[SWITCH-%s] Nodo iniciado.%n", switchId);
        System.out.printf("[SWITCH-%s] Actor path: %s%n", switchId, switchActor.path());
        System.out.println("=================================================");
    }
}
