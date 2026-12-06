package N3;

import W3.j;

/* JADX INFO: loaded from: classes.dex */
public class a extends p169m4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C3.b f5138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f5139b;

    public a(C3.b bVar, j jVar) {
        this.f5138a = bVar;
        this.f5139b = jVar;
    }

    @Override // p169m4.e
    public void onRequestCancellation(String str) {
        this.f5139b.J(this.f5138a.now());
        this.f5139b.P(str);
    }

    @Override // p169m4.e
    public void onRequestFailure(com.facebook.imagepipeline.request.b bVar, String str, Throwable th, boolean z10) {
        this.f5139b.J(this.f5138a.now());
        this.f5139b.I(bVar);
        this.f5139b.P(str);
        this.f5139b.O(z10);
    }

    @Override // p169m4.e
    public void onRequestStart(com.facebook.imagepipeline.request.b bVar, Object obj, String str, boolean z10) {
        this.f5139b.K(this.f5138a.now());
        this.f5139b.I(bVar);
        this.f5139b.y(obj);
        this.f5139b.P(str);
        this.f5139b.O(z10);
    }

    @Override // p169m4.e
    public void onRequestSuccess(com.facebook.imagepipeline.request.b bVar, String str, boolean z10) {
        this.f5139b.J(this.f5138a.now());
        this.f5139b.I(bVar);
        this.f5139b.P(str);
        this.f5139b.O(z10);
    }
}
