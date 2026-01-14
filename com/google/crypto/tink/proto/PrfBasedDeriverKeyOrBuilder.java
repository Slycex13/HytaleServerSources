package com.google.crypto.tink.proto;

import com.google.protobuf.MessageOrBuilder;

public interface PrfBasedDeriverKeyOrBuilder extends MessageOrBuilder {
  int getVersion();
  
  boolean hasPrfKey();
  
  KeyData getPrfKey();
  
  KeyDataOrBuilder getPrfKeyOrBuilder();
  
  boolean hasParams();
  
  PrfBasedDeriverParams getParams();
  
  PrfBasedDeriverParamsOrBuilder getParamsOrBuilder();
}


/* Location:              C:\Users\Theo Garcia\Desktop\hytale moding\FirstMod\libs\HytaleServer.jar!\com\google\crypto\tink\proto\PrfBasedDeriverKeyOrBuilder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */