package Tb;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Tb.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C0965z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0936k f7778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f7779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f7780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f7781e;

    public C0965z(Object obj, AbstractC0936k abstractC0936k, Function1 function1, Object obj2, Throwable th) {
        this.f7777a = obj;
        this.f7778b = abstractC0936k;
        this.f7779c = function1;
        this.f7780d = obj2;
        this.f7781e = th;
    }

    public static /* synthetic */ C0965z b(C0965z c0965z, Object obj, AbstractC0936k abstractC0936k, Function1 function1, Object obj2, Throwable th, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = c0965z.f7777a;
        }
        if ((i10 & 2) != 0) {
            abstractC0936k = c0965z.f7778b;
        }
        if ((i10 & 4) != 0) {
            function1 = c0965z.f7779c;
        }
        if ((i10 & 8) != 0) {
            obj2 = c0965z.f7780d;
        }
        if ((i10 & 16) != 0) {
            th = c0965z.f7781e;
        }
        Throwable th2 = th;
        Function1 function2 = function1;
        return c0965z.a(obj, abstractC0936k, function2, obj2, th2);
    }

    public final C0965z a(Object obj, AbstractC0936k abstractC0936k, Function1 function1, Object obj2, Throwable th) {
        return new C0965z(obj, abstractC0936k, function1, obj2, th);
    }

    public final boolean c() {
        return this.f7781e != null;
    }

    public final void d(C0942n c0942n, Throwable th) {
        AbstractC0936k abstractC0936k = this.f7778b;
        if (abstractC0936k != null) {
            c0942n.n(abstractC0936k, th);
        }
        Function1 function1 = this.f7779c;
        if (function1 != null) {
            c0942n.o(function1, th);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0965z)) {
            return false;
        }
        C0965z c0965z = (C0965z) obj;
        return kotlin.jvm.internal.q.b(this.f7777a, c0965z.f7777a) && kotlin.jvm.internal.q.b(this.f7778b, c0965z.f7778b) && kotlin.jvm.internal.q.b(this.f7779c, c0965z.f7779c) && kotlin.jvm.internal.q.b(this.f7780d, c0965z.f7780d) && kotlin.jvm.internal.q.b(this.f7781e, c0965z.f7781e);
    }

    public int hashCode() {
        Object obj = this.f7777a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        AbstractC0936k abstractC0936k = this.f7778b;
        int iHashCode2 = (iHashCode + (abstractC0936k == null ? 0 : abstractC0936k.hashCode())) * 31;
        Function1 function1 = this.f7779c;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Object obj2 = this.f7780d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f7781e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f7777a + ", cancelHandler=" + this.f7778b + ", onCancellation=" + this.f7779c + ", idempotentResume=" + this.f7780d + ", cancelCause=" + this.f7781e + ')';
    }

    public /* synthetic */ C0965z(Object obj, AbstractC0936k abstractC0936k, Function1 function1, Object obj2, Throwable th, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i10 & 2) != 0 ? null : abstractC0936k, (i10 & 4) != 0 ? null : function1, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th);
    }
}
