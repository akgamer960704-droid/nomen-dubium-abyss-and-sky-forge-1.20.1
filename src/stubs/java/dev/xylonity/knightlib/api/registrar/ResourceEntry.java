package dev.xylonity.knightlib.api.registrar;

import java.util.function.Supplier;

public interface ResourceEntry<T> extends Supplier<T> {
    @Override
    T get();
}
