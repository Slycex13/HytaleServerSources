package io.netty.handler.codec.quic;

public interface QuicTransportParameters {
  long maxIdleTimeout();
  
  long maxUdpPayloadSize();
  
  long initialMaxData();
  
  long initialMaxStreamDataBidiLocal();
  
  long initialMaxStreamDataBidiRemote();
  
  long initialMaxStreamDataUni();
  
  long initialMaxStreamsBidi();
  
  long initialMaxStreamsUni();
  
  long ackDelayExponent();
  
  long maxAckDelay();
  
  boolean disableActiveMigration();
  
  long activeConnIdLimit();
  
  long maxDatagramFrameSize();
}


/* Location:              C:\Users\Theo Garcia\Desktop\hytale moding\FirstMod\libs\HytaleServer.jar!\io\netty\handler\codec\quic\QuicTransportParameters.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */