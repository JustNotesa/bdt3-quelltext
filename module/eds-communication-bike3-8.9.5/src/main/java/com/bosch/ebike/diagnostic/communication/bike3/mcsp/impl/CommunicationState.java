package com.bosch.ebike.diagnostic.communication.bike3.mcsp.impl;

import java.util.StringJoiner;

class CommunicationState {
   private final CommunicationState.Action nextAction;
   private final int readLength;

   CommunicationState(CommunicationState.Action nextAction) {
      this(nextAction, 0);
   }

   CommunicationState(CommunicationState.Action nextAction, int readLength) {
      this.nextAction = nextAction;
      this.readLength = readLength;
   }

   public CommunicationState.Action getNextAction() {
      return this.nextAction;
   }

   public int getReadLength() {
      return this.readLength;
   }

   @Override
   public String toString() {
      return new StringJoiner(", ", CommunicationState.class.getSimpleName() + "[", "]")
         .add("nextAction=" + this.nextAction)
         .add("readLength=" + this.readLength)
         .toString();
   }

   public enum Action {
      READ,
      WRITE,
      SLEEP,
      RECONNECT;
   }
}
