package io.sentry;

import org.jetbrains.annotations.ApiStatus.Internal;
import org.jetbrains.annotations.NotNull;

@Internal
public interface IPerformanceSnapshotCollector extends IPerformanceCollector {
  void setup();
  
  void collect(@NotNull PerformanceCollectionData paramPerformanceCollectionData);
}


/* Location:              C:\Users\Theo Garcia\Desktop\hytale moding\FirstMod\libs\HytaleServer.jar!\io\sentry\IPerformanceSnapshotCollector.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */