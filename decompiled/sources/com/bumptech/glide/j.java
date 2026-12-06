package com.bumptech.glide;

import A2.t;
import A2.v;
import E2.o;
import E2.p;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f19027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final O2.a f19028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O2.e f19029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final O2.f f19030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.data.f f19031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final M2.f f19032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final O2.b f19033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final O2.d f19034h = new O2.d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final O2.c f19035i = new O2.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final L.e f19036j;

    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    public static class c extends a {
        public c(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public c(Object obj, List list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + obj);
        }

        public c(Class cls, Class cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class d extends a {
        public d(Class cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class e extends a {
        public e(Class cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public j() {
        L.e eVarE = T2.a.e();
        this.f19036j = eVarE;
        this.f19027a = new p(eVarE);
        this.f19028b = new O2.a();
        this.f19029c = new O2.e();
        this.f19030d = new O2.f();
        this.f19031e = new com.bumptech.glide.load.data.f();
        this.f19032f = new M2.f();
        this.f19033g = new O2.b();
        v(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    private List f(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f19029c.d(cls, cls2)) {
            for (Class cls5 : this.f19032f.b(cls4, cls3)) {
                arrayList.add(new A2.i(cls, cls4, cls5, this.f19029c.b(cls, cls4), this.f19032f.a(cls4, cls5), this.f19036j));
            }
        }
        return arrayList;
    }

    public j a(Class cls, Class cls2, o oVar) {
        this.f19027a.a(cls, cls2, oVar);
        return this;
    }

    public j b(Class cls, Class cls2, p323y2.k kVar) {
        e("legacy_append", cls, cls2, kVar);
        return this;
    }

    public j c(Class cls, p323y2.d dVar) {
        this.f19028b.a(cls, dVar);
        return this;
    }

    public j d(Class cls, p323y2.l lVar) {
        this.f19030d.a(cls, lVar);
        return this;
    }

    public j e(String str, Class cls, Class cls2, p323y2.k kVar) {
        this.f19029c.a(str, kVar, cls, cls2);
        return this;
    }

    public List g() {
        List listB = this.f19033g.b();
        if (listB.isEmpty()) {
            throw new b();
        }
        return listB;
    }

    public t h(Class cls, Class cls2, Class cls3) {
        Class cls4;
        Class cls5;
        Class cls6;
        t tVarA = this.f19035i.a(cls, cls2, cls3);
        t tVar = null;
        if (this.f19035i.c(tVarA)) {
            return null;
        }
        if (tVarA != null) {
            return tVarA;
        }
        List listF = f(cls, cls2, cls3);
        if (listF.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            tVar = new t(cls4, cls5, cls6, listF, this.f19036j);
        }
        this.f19035i.d(cls4, cls5, cls6, tVar);
        return tVar;
    }

    public List i(Object obj) {
        return this.f19027a.d(obj);
    }

    public List j(Class cls, Class cls2, Class cls3) {
        List listA = this.f19034h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList();
            Iterator it = this.f19027a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class cls4 : this.f19029c.d((Class) it.next(), cls2)) {
                    if (!this.f19032f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.f19034h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    public p323y2.l k(v vVar) {
        p323y2.l lVarB = this.f19030d.b(vVar.c());
        if (lVarB != null) {
            return lVarB;
        }
        throw new d(vVar.c());
    }

    public com.bumptech.glide.load.data.e l(Object obj) {
        return this.f19031e.a(obj);
    }

    public p323y2.d m(Object obj) {
        p323y2.d dVarB = this.f19028b.b(obj.getClass());
        if (dVarB != null) {
            return dVarB;
        }
        throw new e(obj.getClass());
    }

    public boolean n(v vVar) {
        return this.f19030d.b(vVar.c()) != null;
    }

    public j o(Class cls, Class cls2, p323y2.k kVar) {
        q("legacy_prepend_all", cls, cls2, kVar);
        return this;
    }

    public j p(Class cls, p323y2.l lVar) {
        this.f19030d.c(cls, lVar);
        return this;
    }

    public j q(String str, Class cls, Class cls2, p323y2.k kVar) {
        this.f19029c.e(str, kVar, cls, cls2);
        return this;
    }

    public j r(ImageHeaderParser imageHeaderParser) {
        this.f19033g.a(imageHeaderParser);
        return this;
    }

    public j s(com.bumptech.glide.load.data.e.a aVar) {
        this.f19031e.b(aVar);
        return this;
    }

    public j t(Class cls, Class cls2, M2.e eVar) {
        this.f19032f.c(cls, cls2, eVar);
        return this;
    }

    public j u(Class cls, Class cls2, o oVar) {
        this.f19027a.f(cls, cls2, oVar);
        return this;
    }

    public final j v(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        this.f19029c.f(arrayList);
        return this;
    }
}
