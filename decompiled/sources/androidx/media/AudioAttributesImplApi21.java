package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioAttributes f14184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14185b = -1;

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f14184a.equals(((AudioAttributesImplApi21) obj).f14184a);
        }
        return false;
    }

    public int hashCode() {
        return this.f14184a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f14184a;
    }
}
