package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e extends ContextWrapper {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final n f18975k = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B2.b f18976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final S2.f.b f18977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final P2.g f18978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c.a f18979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f18980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f18981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final A2.k f18982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final f f18983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f18984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.bumptech.glide.request.h f18985j;

    public e(Context context, B2.b bVar, S2.f.b bVar2, P2.g gVar, c.a aVar, Map map, List list, A2.k kVar, f fVar, int i10) {
        super(context.getApplicationContext());
        this.f18976a = bVar;
        this.f18978c = gVar;
        this.f18979d = aVar;
        this.f18980e = list;
        this.f18981f = map;
        this.f18982g = kVar;
        this.f18983h = fVar;
        this.f18984i = i10;
        this.f18977b = S2.f.a(bVar2);
    }

    public P2.k a(ImageView imageView, Class cls) {
        return this.f18978c.a(imageView, cls);
    }

    public B2.b b() {
        return this.f18976a;
    }

    public List c() {
        return this.f18980e;
    }

    public synchronized com.bumptech.glide.request.h d() {
        try {
            if (this.f18985j == null) {
                this.f18985j = (com.bumptech.glide.request.h) this.f18979d.a().lock();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f18985j;
    }

    public n e(Class cls) {
        n nVar = (n) this.f18981f.get(cls);
        if (nVar == null) {
            for (Map.Entry entry : this.f18981f.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    nVar = (n) entry.getValue();
                }
            }
        }
        return nVar == null ? f18975k : nVar;
    }

    public A2.k f() {
        return this.f18982g;
    }

    public f g() {
        return this.f18983h;
    }

    public int h() {
        return this.f18984i;
    }

    public j i() {
        return (j) this.f18977b.get();
    }
}
