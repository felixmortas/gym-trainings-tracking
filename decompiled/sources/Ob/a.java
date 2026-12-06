package Ob;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2398o;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements Iterable, Kb.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0116a f5583d = new C0116a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f5584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f5585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5586c;

    /* JADX INFO: renamed from: Ob.a$a, reason: collision with other inner class name */
    public static final class C0116a {
        public /* synthetic */ C0116a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0116a() {
        }
    }

    public a(char c10, char c11, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i10 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f5584a = c10;
        this.f5585b = (char) Db.c.c(c10, c11, i10);
        this.f5586c = i10;
    }

    public final char e() {
        return this.f5584a;
    }

    public final char f() {
        return this.f5585b;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public AbstractC2398o iterator() {
        return new b(this.f5584a, this.f5585b, this.f5586c);
    }
}
