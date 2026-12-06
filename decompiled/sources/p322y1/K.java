package p322y1;

import S0.r;
import android.util.SparseArray;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import java.util.Collections;
import java.util.List;
import p191o0.B;
import p191o0.H;

/* JADX INFO: loaded from: classes.dex */
public interface K {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f38510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f38511b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f38512c;

        public a(String str, int i10, byte[] bArr) {
            this.f38510a = str;
            this.f38511b = i10;
            this.f38512c = bArr;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f38513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f38514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f38515c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f38516d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f38517e;

        public b(int i10, String str, int i11, List list, byte[] bArr) {
            this.f38513a = i10;
            this.f38514b = str;
            this.f38515c = i11;
            this.f38516d = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
            this.f38517e = bArr;
        }

        public int a() {
            int i10 = this.f38515c;
            if (i10 != 2) {
                return i10 != 3 ? 0 : 512;
            }
            return CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
        }
    }

    public interface c {
        SparseArray a();

        K b(int i10, b bVar);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f38519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f38520c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f38521d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f38522e;

        public d(int i10, int i11) {
            this(androidx.customview.widget.a.INVALID_ID, i10, i11);
        }

        private void d() {
            if (this.f38521d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void a() {
            int i10 = this.f38521d;
            this.f38521d = i10 == Integer.MIN_VALUE ? this.f38519b : i10 + this.f38520c;
            this.f38522e = this.f38518a + this.f38521d;
        }

        public String b() {
            d();
            return this.f38522e;
        }

        public int c() {
            d();
            return this.f38521d;
        }

        public d(int i10, int i11, int i12) {
            String str;
            if (i10 != Integer.MIN_VALUE) {
                str = i10 + "/";
            } else {
                str = "";
            }
            this.f38518a = str;
            this.f38519b = i11;
            this.f38520c = i12;
            this.f38521d = androidx.customview.widget.a.INVALID_ID;
            this.f38522e = "";
        }
    }

    void a(H h10, r rVar, d dVar);

    void b(B b10, int i10);

    void c();
}
