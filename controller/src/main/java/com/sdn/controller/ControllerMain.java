package com.sdn.controller;

import org.apache.pekko.actor.ActorRef;
import org.apache.pekko.actor.ActorSystem;

public class ControllerMain {

    public static void main(String[] args) {
        ActorSystem system = ActorSystem.create("SDNSystem");

        ActorRef controller = system.actorOf(SDNControllerActor.props(), "sdn-controller");

        System.out.println("=================================================");
        System.out.println("[CONTROLLER] SDN Controller iniciado.");
        System.out.println("[CONTROLLER] Escuchando en puerto 2551...");
        System.out.println("[CONTROLLER] Actor path: " + controller.path());
        System.out.println("=================================================");
    }
}
