package com.facebook.react.common;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class MapBuilder {

    public static final class Builder<K, V> {
        private Map mMap;
        private boolean mUnderConstruction;

        public Map<K, V> build() {
            if (!this.mUnderConstruction) {
                throw new IllegalStateException("Underlying map has already been built");
            }
            this.mUnderConstruction = false;
            return this.mMap;
        }

        public Builder<K, V> put(K k10, V v10) {
            if (!this.mUnderConstruction) {
                throw new IllegalStateException("Underlying map has already been built");
            }
            this.mMap.put(k10, v10);
            return this;
        }

        private Builder() {
            this.mMap = MapBuilder.newHashMap();
            this.mUnderConstruction = true;
        }
    }

    public static <K, V> Builder<K, V> builder() {
        return new Builder<>();
    }

    public static <K, V> HashMap<K, V> newHashMap() {
        return new HashMap<>();
    }

    public static <K, V> Map<K, V> of() {
        return newHashMap();
    }

    public static <K, V> Map<K, V> of(K k10, V v10) {
        Map<K, V> mapOf = of();
        mapOf.put(k10, v10);
        return mapOf;
    }

    public static <K, V> Map<K, V> of(K k10, V v10, K k11, V v11) {
        Map<K, V> mapOf = of();
        mapOf.put(k10, v10);
        mapOf.put(k11, v11);
        return mapOf;
    }

    public static <K, V> Map<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12) {
        Map<K, V> mapOf = of();
        mapOf.put(k10, v10);
        mapOf.put(k11, v11);
        mapOf.put(k12, v12);
        return mapOf;
    }

    public static <K, V> Map<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13) {
        Map<K, V> mapOf = of();
        mapOf.put(k10, v10);
        mapOf.put(k11, v11);
        mapOf.put(k12, v12);
        mapOf.put(k13, v13);
        return mapOf;
    }

    public static <K, V> Map<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        Map<K, V> mapOf = of();
        mapOf.put(k10, v10);
        mapOf.put(k11, v11);
        mapOf.put(k12, v12);
        mapOf.put(k13, v13);
        mapOf.put(k14, v14);
        return mapOf;
    }

    public static <K, V> Map<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15) {
        Map<K, V> mapOf = of();
        mapOf.put(k10, v10);
        mapOf.put(k11, v11);
        mapOf.put(k12, v12);
        mapOf.put(k13, v13);
        mapOf.put(k14, v14);
        mapOf.put(k15, v15);
        return mapOf;
    }

    public static <K, V> Map<K, V> of(K k10, V v10, K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16) {
        Map<K, V> mapOf = of();
        mapOf.put(k10, v10);
        mapOf.put(k11, v11);
        mapOf.put(k12, v12);
        mapOf.put(k13, v13);
        mapOf.put(k14, v14);
        mapOf.put(k15, v15);
        mapOf.put(k16, v16);
        return mapOf;
    }
}
