package androidx.media;

import androidx.versionedparcelable.a;

/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f14186a = aVar.p(audioAttributesImplBase.f14186a, 1);
        audioAttributesImplBase.f14187b = aVar.p(audioAttributesImplBase.f14187b, 2);
        audioAttributesImplBase.f14188c = aVar.p(audioAttributesImplBase.f14188c, 3);
        audioAttributesImplBase.f14189d = aVar.p(audioAttributesImplBase.f14189d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.x(false, false);
        aVar.F(audioAttributesImplBase.f14186a, 1);
        aVar.F(audioAttributesImplBase.f14187b, 2);
        aVar.F(audioAttributesImplBase.f14188c, 3);
        aVar.F(audioAttributesImplBase.f14189d, 4);
    }
}
