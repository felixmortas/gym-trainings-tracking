package com.facebook.react.internal;

import W4.a;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class SystraceSection implements AutoCloseable {
    public SystraceSection(String sectionName) {
        q.g(sectionName, "sectionName");
        a.c(0L, sectionName);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        a.i(0L);
    }
}
