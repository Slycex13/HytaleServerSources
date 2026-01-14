package io.sentry;

import java.util.Map;
import org.jetbrains.annotations.ApiStatus.Internal;
import org.jetbrains.annotations.Nullable;

@Internal
public interface JsonUnknown {
  @Nullable
  Map<String, Object> getUnknown();
  
  void setUnknown(@Nullable Map<String, Object> paramMap);
}


/* Location:              C:\Users\Theo Garcia\Desktop\hytale moding\FirstMod\libs\HytaleServer.jar!\io\sentry\JsonUnknown.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */