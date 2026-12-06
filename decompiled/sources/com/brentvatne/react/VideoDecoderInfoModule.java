package com.brentvatne.react;

import Rb.m;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaDrm;
import android.media.MediaFormat;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class VideoDecoderInfoModule extends ReactContextBaseJavaModule {
    private static final String REACT_CLASS = "VideoDecoderInfoModule";
    private static final String SECURITY_LEVEL_PROPERTY = "securityLevel";
    public static final a Companion = new a(null);
    private static final UUID WIDEVINE_UUID = new UUID(-1301668207276963122L, -6645017420763422227L);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public VideoDecoderInfoModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ReactMethod
    public final void getWidevineLevel(Promise p10) {
        q.g(p10, "p");
        int i10 = 0;
        try {
            String propertyString = new MediaDrm(WIDEVINE_UUID).getPropertyString("securityLevel");
            q.f(propertyString, "getPropertyString(...)");
            switch (propertyString.hashCode()) {
                case 2405:
                    if (propertyString.equals("L1")) {
                        i10 = 1;
                    }
                    break;
                case 2406:
                    if (propertyString.equals("L2")) {
                        i10 = 2;
                    }
                    break;
                case 2407:
                    if (propertyString.equals("L3")) {
                        i10 = 3;
                    }
                    break;
            }
        } catch (UnsupportedSchemeException e10) {
            e10.printStackTrace();
        }
        p10.resolve(Integer.valueOf(i10));
    }

    @ReactMethod
    public final void isCodecSupported(String str, double d10, double d11, Promise promise) {
        int i10 = Build.VERSION.SDK_INT;
        boolean z10 = false;
        MediaCodecList mediaCodecList = new MediaCodecList(0);
        q.d(str);
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, (int) d10, (int) d11);
        q.f(mediaFormatCreateVideoFormat, "createVideoFormat(...)");
        String strFindDecoderForFormat = mediaCodecList.findDecoderForFormat(mediaFormatCreateVideoFormat);
        if (strFindDecoderForFormat == null) {
            if (promise != null) {
                promise.resolve("unsupported");
                return;
            }
            return;
        }
        if (i10 < 29) {
            if (promise != null) {
                promise.resolve("software");
                return;
            }
            return;
        }
        MediaCodecInfo[] codecInfos = mediaCodecList.getCodecInfos();
        q.f(codecInfos, "getCodecInfos(...)");
        for (MediaCodecInfo mediaCodecInfo : codecInfos) {
            if (m.x(mediaCodecInfo.getName(), strFindDecoderForFormat, true) && mediaCodecInfo.isHardwareAccelerated()) {
                z10 = true;
                break;
            }
        }
        if (promise != null) {
            promise.resolve(z10 ? "software" : "hardware");
        }
    }

    @ReactMethod
    public final void isHEVCSupported(Promise p10) {
        q.g(p10, "p");
        isCodecSupported("video/hevc", 1920.0d, 1080.0d, p10);
    }
}
