package io.netty.util;

public interface Constant<T extends Constant<T>> extends Comparable<T> {
  int id();
  
  String name();
}


/* Location:              C:\Users\Theo Garcia\Desktop\hytale moding\FirstMod\libs\HytaleServer.jar!\io\nett\\util\Constant.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */