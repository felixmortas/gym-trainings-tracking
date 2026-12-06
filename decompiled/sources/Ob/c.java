package Ob;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends Ob.a implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f5591e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c f5592f = new c(1, 0);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(char c10, char c11) {
        super(c10, c11, 1);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (isEmpty() && ((c) obj).isEmpty()) {
            return true;
        }
        c cVar = (c) obj;
        return e() == cVar.e() && f() == cVar.f();
    }

    @Override // Ob.d
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Character c() {
        return Character.valueOf(f());
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (e() * 31) + f();
    }

    @Override // Ob.d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Character b() {
        return Character.valueOf(e());
    }

    @Override // Ob.d
    public boolean isEmpty() {
        return q.i(e(), f()) > 0;
    }

    public String toString() {
        return e() + ".." + f();
    }
}
