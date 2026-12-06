package vc;

import com.facebook.react.uimanager.ViewDefaults;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f37102c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f37103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f37104b = new int[10];

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final int a(int i10) {
        return this.f37104b[i10];
    }

    public final int b() {
        if ((this.f37103a & 2) != 0) {
            return this.f37104b[1];
        }
        return -1;
    }

    public final int c() {
        if ((this.f37103a & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
            return this.f37104b[7];
        }
        return 65535;
    }

    public final int d() {
        return (this.f37103a & 16) != 0 ? this.f37104b[4] : ViewDefaults.NUMBER_OF_LINES;
    }

    public final int e(int i10) {
        return (this.f37103a & 32) != 0 ? this.f37104b[5] : i10;
    }

    public final boolean f(int i10) {
        return ((1 << i10) & this.f37103a) != 0;
    }

    public final void g(m other) {
        q.g(other, "other");
        for (int i10 = 0; i10 < 10; i10++) {
            if (other.f(i10)) {
                h(i10, other.a(i10));
            }
        }
    }

    public final m h(int i10, int i11) {
        if (i10 >= 0) {
            int[] iArr = this.f37104b;
            if (i10 < iArr.length) {
                this.f37103a = (1 << i10) | this.f37103a;
                iArr[i10] = i11;
            }
        }
        return this;
    }

    public final int i() {
        return Integer.bitCount(this.f37103a);
    }
}
