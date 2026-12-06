package p266ta;

import Pa.j;
import java.io.OutputStream;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f36029a = new j();

    a() {
    }

    @Override // p266ta.b
    public int c() {
        return this.f36029a.a();
    }

    @Override // p266ta.b
    public void d(OutputStream outputStream) {
        Aa.a.b(this.f36029a.a(), outputStream);
        this.f36029a.b(outputStream);
    }

    @Override // p266ta.b
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a b(Collection collection) {
        this.f36029a.g(collection);
        return this;
    }

    @Override // p266ta.b
    public void reset() {
        this.f36029a.h();
    }
}
