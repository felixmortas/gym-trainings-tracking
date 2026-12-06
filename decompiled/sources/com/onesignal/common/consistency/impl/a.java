package com.onesignal.common.consistency.impl;

import H7.c;
import Tb.AbstractC0961x;
import Tb.InterfaceC0957v;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.jvm.internal.d;
import p293vb.H;
import p293vb.q;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p041cc.a f23649a = p041cc.c.b(false, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f23650b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f23651c = new ArrayList();

    /* JADX INFO: renamed from: com.onesignal.common.consistency.impl.a$a, reason: collision with other inner class name */
    static final class C0393a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f23653b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f23654c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f23655d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f23657f;

        C0393a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f23655d = obj;
            this.f23657f |= androidx.customview.widget.a.INVALID_ID;
            return a.this.a(null, this);
        }
    }

    static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f23659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f23660c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f23661d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f23662e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f23663f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f23665h;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f23663f = obj;
            this.f23665h |= androidx.customview.widget.a.INVALID_ID;
            return a.this.c(null, null, null, this);
        }
    }

    private final void d() {
        ArrayList arrayList = new ArrayList();
        for (q qVar : this.f23651c) {
            H7.a aVar = (H7.a) qVar.a();
            InterfaceC0957v interfaceC0957v = (InterfaceC0957v) qVar.b();
            if (aVar.b(this.f23650b)) {
                F7.b bVarA = aVar.a(this.f23650b);
                if (!interfaceC0957v.isCompleted()) {
                    interfaceC0957v.b0(bVarA);
                }
                arrayList.add(new q(aVar, interfaceC0957v));
            }
        }
        this.f23651c.removeAll(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // H7.c
    public Object a(H7.a aVar, Ab.d dVar) {
        C0393a c0393a;
        p041cc.a aVar2;
        a aVar3;
        if (dVar instanceof C0393a) {
            c0393a = (C0393a) dVar;
            int i10 = c0393a.f23657f;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0393a.f23657f = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0393a = new C0393a(dVar);
            }
        } else {
            c0393a = new C0393a(dVar);
        }
        Object obj = c0393a.f23655d;
        Object objE = Bb.b.e();
        int i11 = c0393a.f23657f;
        if (i11 == 0) {
            s.b(obj);
            aVar2 = this.f23649a;
            c0393a.f23652a = this;
            c0393a.f23653b = aVar;
            c0393a.f23654c = aVar2;
            c0393a.f23657f = 1;
            if (aVar2.a(null, c0393a) == objE) {
                return objE;
            }
            aVar3 = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p041cc.a aVar4 = (p041cc.a) c0393a.f23654c;
            H7.a aVar5 = (H7.a) c0393a.f23653b;
            aVar3 = (a) c0393a.f23652a;
            s.b(obj);
            aVar2 = aVar4;
            aVar = aVar5;
        }
        try {
            InterfaceC0957v interfaceC0957vB = AbstractC0961x.b(null, 1, null);
            aVar3.f23651c.add(new q(aVar, interfaceC0957vB));
            aVar3.d();
            return interfaceC0957vB;
        } finally {
            aVar2.c(null);
        }
    }

    @Override // H7.c
    public Object b(String str, Ab.d dVar) {
        ArrayList arrayList = new ArrayList();
        for (q qVar : this.f23651c) {
            H7.a aVar = (H7.a) qVar.a();
            InterfaceC0957v interfaceC0957v = (InterfaceC0957v) qVar.b();
            if (kotlin.jvm.internal.q.b(aVar.getId(), str) && !interfaceC0957v.isCompleted()) {
                interfaceC0957v.b0(null);
            }
            arrayList.add(new q(aVar, interfaceC0957v));
        }
        this.f23651c.removeAll(arrayList);
        return H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // H7.c
    public Object c(String str, H7.b bVar, F7.b bVar2, Ab.d dVar) {
        b bVar3;
        p041cc.a aVar;
        a aVar2;
        if (dVar instanceof b) {
            bVar3 = (b) dVar;
            int i10 = bVar3.f23665h;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar3.f23665h = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar3 = new b(dVar);
            }
        } else {
            bVar3 = new b(dVar);
        }
        Object obj = bVar3.f23663f;
        Object objE = Bb.b.e();
        int i11 = bVar3.f23665h;
        if (i11 == 0) {
            s.b(obj);
            aVar = this.f23649a;
            bVar3.f23658a = this;
            bVar3.f23659b = str;
            bVar3.f23660c = bVar;
            bVar3.f23661d = bVar2;
            bVar3.f23662e = aVar;
            bVar3.f23665h = 1;
            if (aVar.a(null, bVar3) == objE) {
                return objE;
            }
            aVar2 = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p041cc.a aVar3 = (p041cc.a) bVar3.f23662e;
            bVar2 = (F7.b) bVar3.f23661d;
            bVar = (H7.b) bVar3.f23660c;
            String str2 = (String) bVar3.f23659b;
            aVar2 = (a) bVar3.f23658a;
            s.b(obj);
            aVar = aVar3;
            str = str2;
        }
        try {
            Map map = aVar2.f23650b;
            Object linkedHashMap = map.get(str);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                map.put(str, linkedHashMap);
            }
            ((Map) linkedHashMap).put(bVar, bVar2);
            aVar2.d();
            H h10 = H.f36859a;
            return H.f36859a;
        } finally {
            aVar.c(null);
        }
    }
}
