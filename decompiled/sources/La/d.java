package La;

import Ma.AbstractC0818f;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;
import p012ab.B;
import p012ab.C;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f4567f = Logger.getLogger(d.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f4568a = new C(f4567f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f4569b = new AtomicBoolean();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f4571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Na.a f4572e;

    public d(B b10, o oVar, Supplier supplier, Ya.h hVar, String str) {
        this.f4570c = b10.e().b().e();
        this.f4571d = oVar;
        this.f4572e = new Na.a(hVar, supplier, b10, str);
    }

    private static String d(String str, byte[] bArr) {
        if (bArr == null) {
            return "Response body missing, HTTP status message: " + str;
        }
        try {
            return Ka.a.a(bArr);
        } catch (IOException unused) {
            return "Unable to parse response body, HTTP status message: " + str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Ya.e eVar, Na.a.b bVar, Throwable th) {
        bVar.c(th);
        this.f4568a.d(Level.SEVERE, "Failed to export " + this.f4570c + "s. The request could not be executed. Full error message: " + th.getMessage(), th);
        eVar.c(Ia.b.a(th));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Ya.e eVar, Na.a.b bVar, o.a aVar) {
        byte[] bArrA;
        int iB = aVar.b();
        bVar.e(iB);
        if (iB >= 200 && iB < 300) {
            bVar.d();
            eVar.m();
            return;
        }
        bVar.b(String.valueOf(iB));
        try {
            bArrA = aVar.a();
        } catch (IOException e10) {
            this.f4568a.d(Level.FINE, "Unable to obtain response body", e10);
            bArrA = null;
        }
        String strD = d(aVar.c(), bArrA);
        this.f4568a.c(Level.WARNING, "Failed to export " + this.f4570c + "s. Server responded with HTTP status code " + iB + ". Error message: " + strD);
        eVar.c(Ia.b.b(aVar));
    }

    public Ya.e c(AbstractC0818f abstractC0818f, int i10) {
        if (this.f4569b.get()) {
            return Ya.e.k();
        }
        final Na.a.b bVarB = this.f4572e.b(i10);
        final Ya.e eVar = new Ya.e();
        this.f4571d.a(abstractC0818f, abstractC0818f.a(), new Consumer() { // from class: La.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f4561a.f(eVar, bVarB, (o.a) obj);
            }
        }, new Consumer() { // from class: La.c
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f4564a.e(eVar, bVarB, (Throwable) obj);
            }
        });
        return eVar;
    }

    public Ya.e g() {
        if (this.f4569b.compareAndSet(false, true)) {
            return this.f4571d.shutdown();
        }
        this.f4568a.c(Level.INFO, "Calling shutdown() multiple times.");
        return Ya.e.l();
    }
}
