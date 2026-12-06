package p261t5;

import C5.a;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f35944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f35945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f35946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f35947d;

    c(Context context, a aVar, a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f35944a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f35945b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f35946c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f35947d = str;
    }

    @Override // p261t5.h
    public Context b() {
        return this.f35944a;
    }

    @Override // p261t5.h
    public String c() {
        return this.f35947d;
    }

    @Override // p261t5.h
    public a d() {
        return this.f35946c;
    }

    @Override // p261t5.h
    public a e() {
        return this.f35945b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f35944a.equals(hVar.b()) && this.f35945b.equals(hVar.e()) && this.f35946c.equals(hVar.d()) && this.f35947d.equals(hVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f35944a.hashCode() ^ 1000003) * 1000003) ^ this.f35945b.hashCode()) * 1000003) ^ this.f35946c.hashCode()) * 1000003) ^ this.f35947d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f35944a + ", wallClock=" + this.f35945b + ", monotonicClock=" + this.f35946c + ", backendName=" + this.f35947d + "}";
    }
}
