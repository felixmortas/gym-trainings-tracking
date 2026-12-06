package com.onesignal.common.modeling;

import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public interface b extends com.onesignal.common.events.c {

    public static final class a {
        public static /* synthetic */ void a(b bVar, int i10, g gVar, String str, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: add");
            }
            if ((i11 & 4) != 0) {
                str = "NORMAL";
            }
            bVar.L(i10, gVar, str);
        }

        public static /* synthetic */ void b(b bVar, g gVar, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: add");
            }
            if ((i10 & 2) != 0) {
                str = "NORMAL";
            }
            bVar.g(gVar, str);
        }

        public static /* synthetic */ void c(b bVar, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clear");
            }
            if ((i10 & 1) != 0) {
                str = "NORMAL";
            }
            bVar.w(str);
        }

        public static /* synthetic */ g d(b bVar, JSONObject jSONObject, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: create");
            }
            if ((i10 & 1) != 0) {
                jSONObject = null;
            }
            return bVar.C(jSONObject);
        }

        public static /* synthetic */ void e(b bVar, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: remove");
            }
            if ((i10 & 2) != 0) {
                str2 = "NORMAL";
            }
            bVar.l(str, str2);
        }

        public static /* synthetic */ void f(b bVar, List list, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: replaceAll");
            }
            if ((i10 & 2) != 0) {
                str = "NORMAL";
            }
            bVar.p(list, str);
        }
    }

    g C(JSONObject jSONObject);

    void L(int i10, g gVar, String str);

    void g(g gVar, String str);

    void l(String str, String str2);

    void p(List list, String str);

    void w(String str);
}
