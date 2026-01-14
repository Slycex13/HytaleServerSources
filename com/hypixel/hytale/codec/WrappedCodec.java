package com.hypixel.hytale.codec;

public interface WrappedCodec<T> {
  Codec<T> getChildCodec();
}


/* Location:              C:\Users\Theo Garcia\Desktop\hytale moding\FirstMod\libs\HytaleServer.jar!\com\hypixel\hytale\codec\WrappedCodec.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */