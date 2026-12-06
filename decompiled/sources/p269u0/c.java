package p269u0;

import android.media.MediaCodec;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f36075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f36076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f36078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f36079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36082h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MediaCodec.CryptoInfo f36083i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f36084j;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MediaCodec.CryptoInfo f36085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MediaCodec.CryptoInfo.Pattern f36086b;

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i10, int i11) {
            this.f36086b.set(i10, i11);
            this.f36085a.setPattern(this.f36086b);
        }

        private b(MediaCodec.CryptoInfo cryptoInfo) {
            this.f36085a = cryptoInfo;
            this.f36086b = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f36083i = cryptoInfo;
        this.f36084j = N.f33109a >= 24 ? new b(cryptoInfo) : null;
    }

    public MediaCodec.CryptoInfo a() {
        return this.f36083i;
    }

    public void b(int i10) {
        if (i10 == 0) {
            return;
        }
        if (this.f36078d == null) {
            int[] iArr = new int[1];
            this.f36078d = iArr;
            this.f36083i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f36078d;
        iArr2[0] = iArr2[0] + i10;
    }

    public void c(int i10, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i11, int i12, int i13) {
        this.f36080f = i10;
        this.f36078d = iArr;
        this.f36079e = iArr2;
        this.f36076b = bArr;
        this.f36075a = bArr2;
        this.f36077c = i11;
        this.f36081g = i12;
        this.f36082h = i13;
        MediaCodec.CryptoInfo cryptoInfo = this.f36083i;
        cryptoInfo.numSubSamples = i10;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i11;
        if (N.f33109a >= 24) {
            ((b) AbstractC2240a.e(this.f36084j)).b(i12, i13);
        }
    }
}
