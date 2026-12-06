package androidx.activity;

import android.window.BackEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: androidx.activity.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1057b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f10593e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f10594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f10595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f10596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10597d;

    /* JADX INFO: renamed from: androidx.activity.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1057b(float f10, float f11, float f12, int i10) {
        this.f10594a = f10;
        this.f10595b = f11;
        this.f10596c = f12;
        this.f10597d = i10;
    }

    public final float a() {
        return this.f10596c;
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.f10594a + ", touchY=" + this.f10595b + ", progress=" + this.f10596c + ", swipeEdge=" + this.f10597d + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1057b(BackEvent backEvent) {
        kotlin.jvm.internal.q.g(backEvent, "backEvent");
        C1056a c1056a = C1056a.f10592a;
        this(c1056a.c(backEvent), c1056a.d(backEvent), c1056a.a(backEvent), c1056a.b(backEvent));
    }
}
