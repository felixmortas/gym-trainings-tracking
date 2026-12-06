package com.onesignal.core.internal.backend.impl;

import M7.g;
import Rb.m;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import jc.e;
import jc.i;
import jc.o;
import jc.v;
import jc.y;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.w;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f23851a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final jc.b f23852b = o.b(null, a.f23853a, 1, null);

    static final class a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f23853a = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((e) obj);
            return H.f36859a;
        }

        public final void invoke(e Json) {
            q.g(Json, "$this$Json");
            Json.g(true);
            Json.h(false);
            Json.c(false);
            Json.i(false);
        }
    }

    private b() {
    }

    private final String a(String str) {
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append(Character.toLowerCase(str.charAt(i10)));
        }
        String string = sb2.toString();
        q.f(string, "toString(...)");
        return string;
    }

    private final v c(v vVar, String str, String str2) {
        for (String str3 : AbstractC2399p.n(str, str2)) {
            if (!q.b(str3, "features")) {
                i iVar = (i) vVar.get(str3);
                if (iVar instanceof v) {
                    return (v) iVar;
                }
            }
        }
        for (Map.Entry<String, i> entry : vVar.entrySet()) {
            String key = entry.getKey();
            i value = entry.getValue();
            if (!q.b(key, "features") && m.x(key, str, true) && (value instanceof v)) {
                return (v) value;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    private final g d(v vVar) {
        p293vb.q qVarA;
        String strB;
        String string;
        i iVar = (i) vVar.get("features");
        if (iVar == null) {
            return null;
        }
        jc.c cVar = iVar instanceof jc.c ? (jc.c) iVar : null;
        if (cVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (i iVar2 : cVar) {
            y yVar = iVar2 instanceof y ? (y) iVar2 : null;
            if (yVar == null) {
                qVarA = null;
            } else {
                if (!yVar.c()) {
                    yVar = null;
                }
                if (yVar == null || (strB = yVar.b()) == null || (string = m.U0(strB).toString()) == null) {
                    qVarA = null;
                } else {
                    if (string.length() <= 0) {
                        string = null;
                    }
                    if (string != null) {
                        qVarA = w.a(string, f23851a.a(string));
                    } else {
                        qVarA = null;
                    }
                }
            }
            if (qVarA != null) {
                arrayList.add(qVarA);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList<p293vb.q> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add((String) ((p293vb.q) obj).d())) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            if (cVar.isEmpty()) {
                return new g(AbstractC2399p.k(), null);
            }
            return null;
        }
        ArrayList arrayList3 = new ArrayList(AbstractC2399p.u(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add((String) ((p293vb.q) it.next()).d());
        }
        jc.w wVar = new jc.w();
        for (p293vb.q qVar : arrayList2) {
            String str = (String) qVar.a();
            String str2 = (String) qVar.b();
            v vVarC = f23851a.c(vVar, str, str2);
            if (vVarC != null) {
                wVar.b(str2, vVarC);
            }
        }
        v vVarA = wVar.a();
        return new g(arrayList3, vVarA.isEmpty() ? null : vVarA);
    }

    public final String b(v vVar) {
        if (vVar != null) {
            return f23852b.b(i.Companion.serializer(), vVar);
        }
        return null;
    }

    public final g e(String payload) {
        q.g(payload, "payload");
        try {
            i iVarH = f23852b.h(payload);
            v vVar = iVarH instanceof v ? (v) iVarH : null;
            if (vVar == null) {
                return null;
            }
            return d(vVar);
        } catch (Throwable unused) {
            return null;
        }
    }
}
