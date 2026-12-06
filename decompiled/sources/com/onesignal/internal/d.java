package com.onesignal.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {

    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24864a = new a();

        private a() {
            super(null);
        }
    }

    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Z7.b f24865a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Z7.b logLevel) {
            super(null);
            q.g(logLevel, "logLevel");
            this.f24865a = logLevel;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f24865a == ((b) obj).f24865a;
        }

        public int hashCode() {
            return this.f24865a.hashCode();
        }

        public String toString() {
            return "Enable(logLevel=" + this.f24865a + ')';
        }
    }

    public static final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f24866a = new c();

        private c() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.internal.d$d, reason: collision with other inner class name */
    public static final class C0439d extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Z7.b f24867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Z7.b f24868b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0439d(Z7.b oldLevel, Z7.b newLevel) {
            super(null);
            q.g(oldLevel, "oldLevel");
            q.g(newLevel, "newLevel");
            this.f24867a = oldLevel;
            this.f24868b = newLevel;
        }

        public final Z7.b a() {
            return this.f24868b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0439d)) {
                return false;
            }
            C0439d c0439d = (C0439d) obj;
            return this.f24867a == c0439d.f24867a && this.f24868b == c0439d.f24868b;
        }

        public int hashCode() {
            return (this.f24867a.hashCode() * 31) + this.f24868b.hashCode();
        }

        public String toString() {
            return "UpdateLogLevel(oldLevel=" + this.f24867a + ", newLevel=" + this.f24868b + ')';
        }
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private d() {
    }
}
