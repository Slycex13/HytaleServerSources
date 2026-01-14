package com.google.common.flogger;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public interface LoggingScopeProvider {
  @NullableDecl
  LoggingScope getCurrentScope();
}


/* Location:              C:\Users\Theo Garcia\Desktop\hytale moding\FirstMod\libs\HytaleServer.jar!\com\google\common\flogger\LoggingScopeProvider.class
 * Java compiler version: 6 (50.0)
 * JD-Core Version:       1.1.3
 */