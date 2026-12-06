package com.facebook;

import android.content.Intent;
import p286v4.C2302e;

/* JADX INFO: loaded from: classes.dex */
public interface r {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f20165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f20166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Intent f20167c;

        public a(int i10, int i11, Intent intent) {
            this.f20165a = i10;
            this.f20166b = i11;
            this.f20167c = intent;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f20165a == aVar.f20165a && this.f20166b == aVar.f20166b && kotlin.jvm.internal.q.b(this.f20167c, aVar.f20167c);
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.f20165a) * 31) + Integer.hashCode(this.f20166b)) * 31;
            Intent intent = this.f20167c;
            return iHashCode + (intent == null ? 0 : intent.hashCode());
        }

        public String toString() {
            return "ActivityResultParameters(requestCode=" + this.f20165a + ", resultCode=" + this.f20166b + ", data=" + this.f20167c + ')';
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f20168a = new b();

        private b() {
        }

        public static final r a() {
            return new C2302e();
        }
    }

    boolean a(int i10, int i11, Intent intent);
}
