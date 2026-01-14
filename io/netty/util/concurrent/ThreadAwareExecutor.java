package io.netty.util.concurrent;

import java.util.concurrent.Executor;

public interface ThreadAwareExecutor extends Executor {
  boolean isExecutorThread(Thread paramThread);
}


/* Location:              C:\Users\Theo Garcia\Desktop\hytale moding\FirstMod\libs\HytaleServer.jar!\io\nett\\util\concurrent\ThreadAwareExecutor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */