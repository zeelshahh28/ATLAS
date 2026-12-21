package com.atlas.simulation;

import com.atlas.model.Bank;
import com.atlas.model.Exposure;
import com.atlas.model.DefaultEvent;
import com.atlas.model.SimulationResult;
import com.atlas.network.BankingNetwork;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class ContagionSimulator {

    public SimulationResult simulate(BankingNetwork network, Bank initialDefault) {

        Queue<DefaultEvent> defaultQueue = new ArrayDeque<>();
        List<Bank> defaultedBanks = new ArrayList<>();
        List<DefaultEvent> defaultEvents = new ArrayList<>();

        initialDefault.updateCapital(0);

        DefaultEvent initialEvent =
                new DefaultEvent(initialDefault, 0, initialDefault.getCapital());

        defaultQueue.add(initialEvent);
        defaultedBanks.add(initialDefault);
        defaultEvents.add(initialEvent);

        while (!defaultQueue.isEmpty()) {

            DefaultEvent currentEvent = defaultQueue.poll();
            Bank defaultedBank = currentEvent.getBank();

            for (Exposure exposure : network.getExposures()) {

                if (exposure.getDebtor() == defaultedBank) {

                    Bank creditor = exposure.getCreditor();

                    if (!creditor.isDefaulted()) {

                        double loss = exposure.calculateLoss();

                        creditor.updateCapital(
                                creditor.getCapital() - loss
                        );

                        if (creditor.isDefaulted()) {

                            DefaultEvent newEvent = new DefaultEvent(
                                    creditor,
                                    currentEvent.getRound() + 1,
                                    creditor.getCapital()
                            );

                            defaultQueue.add(newEvent);
                            defaultedBanks.add(creditor);
                            defaultEvents.add(newEvent);
                        }
                    }
                }
            }
        }

        return new SimulationResult(defaultedBanks, defaultEvents);
    }
}
