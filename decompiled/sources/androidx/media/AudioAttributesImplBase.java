package androidx.media;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14186a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14187b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14188c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14189d = -1;

    public int a() {
        return this.f14187b;
    }

    public int b() {
        int i10 = this.f14188c;
        int iC = c();
        if (iC == 6) {
            i10 |= 4;
        } else if (iC == 7) {
            i10 |= 1;
        }
        return i10 & 273;
    }

    public int c() {
        int i10 = this.f14189d;
        return i10 != -1 ? i10 : AudioAttributesCompat.a(false, this.f14188c, this.f14186a);
    }

    public int d() {
        return this.f14186a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f14187b == audioAttributesImplBase.a() && this.f14188c == audioAttributesImplBase.b() && this.f14186a == audioAttributesImplBase.d() && this.f14189d == audioAttributesImplBase.f14189d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f14187b), Integer.valueOf(this.f14188c), Integer.valueOf(this.f14186a), Integer.valueOf(this.f14189d)});
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f14189d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f14189d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        sb2.append(AudioAttributesCompat.b(this.f14186a));
        sb2.append(" content=");
        sb2.append(this.f14187b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f14188c).toUpperCase());
        return sb2.toString();
    }
}
