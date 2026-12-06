package D6;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f1569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0032a f1570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1571c;

    /* JADX INFO: renamed from: D6.a$a, reason: collision with other inner class name */
    public interface InterfaceC0032a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0032a interfaceC0032a, Typeface typeface) {
        this.f1569a = typeface;
        this.f1570b = interfaceC0032a;
    }

    private void d(Typeface typeface) {
        if (this.f1571c) {
            return;
        }
        this.f1570b.a(typeface);
    }

    @Override // D6.f
    public void a(int i10) {
        d(this.f1569a);
    }

    @Override // D6.f
    public void b(Typeface typeface, boolean z10) {
        d(typeface);
    }

    public void c() {
        this.f1571c = true;
    }
}
