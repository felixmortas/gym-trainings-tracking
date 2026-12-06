package com.facebook.react.devsupport.interfaces;

import Cb.a;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes.dex */
public enum ErrorType {
    JS("JS"),
    NATIVE("Native");

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    private final String displayName;

    ErrorType(String str) {
        this.displayName = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.displayName;
    }
}
