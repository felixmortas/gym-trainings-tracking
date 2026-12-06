package com.facebook.react.common.mapbuffer;

import Ob.g;
import java.util.List;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes.dex */
public interface MapBuffer extends Iterable<Entry>, Kb.a {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final g KEY_RANGE = new g(0, 65535);

        private Companion() {
        }

        public final g getKEY_RANGE$ReactAndroid_release() {
            return KEY_RANGE;
        }
    }

    public enum DataType {
        BOOL,
        INT,
        DOUBLE,
        STRING,
        MAP,
        LONG;

        private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    public interface Entry {
        boolean getBooleanValue();

        double getDoubleValue();

        int getIntValue();

        int getKey();

        long getLongValue();

        MapBuffer getMapBufferValue();

        String getStringValue();

        DataType getType();
    }

    boolean contains(int i10);

    Entry entryAt(int i10);

    boolean getBoolean(int i10);

    int getCount();

    double getDouble(int i10);

    int getInt(int i10);

    int getKeyOffset(int i10);

    long getLong(int i10);

    MapBuffer getMapBuffer(int i10);

    List<MapBuffer> getMapBufferList(int i10);

    String getString(int i10);

    DataType getType(int i10);
}
