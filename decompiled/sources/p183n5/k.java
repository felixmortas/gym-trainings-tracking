package p183n5;

import p196o5.a;

/* JADX INFO: loaded from: classes2.dex */
public class k extends e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f32577g = e.a("VP8X");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    byte f32578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32580f;

    @Override // p183n5.e
    void b(a aVar) {
        this.f32578d = aVar.peek();
        aVar.skip(3L);
        this.f32579e = aVar.a();
        this.f32580f = aVar.a();
    }

    boolean d() {
        return (this.f32578d & 16) == 16;
    }

    boolean e() {
        return (this.f32578d & 2) == 2;
    }
}
