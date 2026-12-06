package com.facebook.react.bridge;

import com.facebook.proguard.annotations.DoNotStrip;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public enum ReadableType {
    Null,
    Boolean,
    Number,
    String,
    Map,
    Array;

    private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(values());

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
