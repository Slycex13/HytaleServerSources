package org.bson.codecs.pojo;

public interface IdGenerator<T> {
  T generate();
  
  Class<T> getType();
}


/* Location:              C:\Users\Theo Garcia\Desktop\hytale moding\FirstMod\libs\HytaleServer.jar!\org\bson\codecs\pojo\IdGenerator.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */