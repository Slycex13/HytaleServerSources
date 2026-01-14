package org.bouncycastle.crypto.threshold;

import java.io.IOException;

public interface SplitSecret {
  SecretShare[] getSecretShares();
  
  byte[] getSecret() throws IOException;
}


/* Location:              C:\Users\Theo Garcia\Desktop\hytale moding\FirstMod\libs\HytaleServer.jar!\org\bouncycastle\crypto\threshold\SplitSecret.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */