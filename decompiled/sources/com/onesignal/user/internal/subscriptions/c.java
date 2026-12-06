package com.onesignal.user.internal.subscriptions;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f26162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p080f9.b f26163b;

    public c(List<? extends p080f9.e> collection, p080f9.b _fallbackPushSub) {
        q.g(collection, "collection");
        q.g(_fallbackPushSub, "_fallbackPushSub");
        this.f26162a = collection;
        this.f26163b = _fallbackPushSub;
    }

    public final List a() {
        return this.f26162a;
    }

    public final List b() {
        List list = this.f26162a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof p080f9.a) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final p080f9.b c() {
        List list = this.f26162a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof p080f9.b) {
                arrayList.add(obj);
            }
        }
        p080f9.b bVar = (p080f9.b) AbstractC2399p.e0(arrayList);
        return bVar == null ? this.f26163b : bVar;
    }

    public final List d() {
        List list = this.f26162a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof p080f9.d) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
