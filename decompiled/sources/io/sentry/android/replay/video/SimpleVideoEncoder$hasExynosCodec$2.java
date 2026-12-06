package io.sentry.android.replay.video;

import Rb.m;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class SimpleVideoEncoder$hasExynosCodec$2 extends r implements Function0 {
    public static final SimpleVideoEncoder$hasExynosCodec$2 INSTANCE = new SimpleVideoEncoder$hasExynosCodec$2();

    SimpleVideoEncoder$hasExynosCodec$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z10 = false;
        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
        q.f(codecInfos, "getCodecInfos(...)");
        for (MediaCodecInfo mediaCodecInfo : codecInfos) {
            String name = mediaCodecInfo.getName();
            q.f(name, "getName(...)");
            if (m.N(name, "c2.exynos", false, 2, null)) {
                z10 = true;
                break;
            }
        }
        return Boolean.valueOf(z10);
    }
}
