package com.onesignal.common.modeling;

/* JADX INFO: loaded from: classes2.dex */
public interface d extends com.onesignal.common.events.c {

    public static final class a {
        public static /* synthetic */ void a(d dVar, g gVar, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: replace");
            }
            if ((i10 & 2) != 0) {
                str = "NORMAL";
            }
            dVar.m(gVar, str);
        }
    }

    void m(g gVar, String str);
}
