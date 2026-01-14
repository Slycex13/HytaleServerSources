package io.netty.channel.epoll;

import io.netty.channel.IoEvent;

public interface EpollIoEvent extends IoEvent {
  EpollIoOps ops();
}


/* Location:              C:\Users\Theo Garcia\Desktop\hytale moding\FirstMod\libs\HytaleServer.jar!\io\netty\channel\epoll\EpollIoEvent.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */