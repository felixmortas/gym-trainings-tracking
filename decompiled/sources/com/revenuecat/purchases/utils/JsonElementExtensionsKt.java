package com.revenuecat.purchases.utils;

import Ob.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import jc.i;
import jc.j;
import jc.v;
import jc.y;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class JsonElementExtensionsKt {
    public static final Map<String, Object> asMap(i iVar) {
        q.g(iVar, "<this>");
        if (!(iVar instanceof v)) {
            return null;
        }
        Set<Map.Entry<String, i>> setEntrySet = j.n(iVar).entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(k.d(L.e(AbstractC2399p.u(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            p293vb.q qVarA = w.a(entry.getKey(), getExtractedContent((i) entry.getValue()));
            linkedHashMap.put(qVarA.c(), qVarA.d());
        }
        return linkedHashMap;
    }

    private static final Object getExtractedContent(i iVar) {
        if (iVar instanceof y) {
            y yVarO = j.o(iVar);
            if (yVarO.c()) {
                return yVarO.b();
            }
            Object objE = j.e(yVarO);
            return (objE == null && (objE = j.l(yVarO)) == null && (objE = j.r(yVarO)) == null && (objE = j.j(yVarO)) == null && (objE = j.h(yVarO)) == null) ? j.f(yVarO) : objE;
        }
        if (iVar instanceof jc.c) {
            jc.c cVarM = j.m(iVar);
            ArrayList arrayList = new ArrayList(AbstractC2399p.u(cVarM, 10));
            Iterator<i> it = cVarM.iterator();
            while (it.hasNext()) {
                arrayList.add(getExtractedContent(it.next()));
            }
            return arrayList;
        }
        if (!(iVar instanceof v)) {
            return null;
        }
        Set<Map.Entry<String, i>> setEntrySet = j.n(iVar).entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(k.d(L.e(AbstractC2399p.u(setEntrySet, 10)), 16));
        Iterator<T> it2 = setEntrySet.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            p293vb.q qVarA = w.a(entry.getKey(), getExtractedContent((i) entry.getValue()));
            linkedHashMap.put(qVarA.c(), qVarA.d());
        }
        return linkedHashMap;
    }
}
