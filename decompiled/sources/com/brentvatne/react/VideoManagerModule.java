package com.brentvatne.react;

import android.view.View;
import com.brentvatne.exoplayer.X;
import com.brentvatne.react.VideoManagerModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.UIManagerHelper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p193o2.i;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public final class VideoManagerModule extends ReactContextBaseJavaModule {
    public static final a Companion = new a(null);
    private static final String REACT_CLASS = "VideoManager";

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public VideoManagerModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H enterPictureInPictureCmd$lambda$5(X x10) {
        if (x10 != null) {
            x10.c1();
        }
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H exitPictureInPictureCmd$lambda$6(X x10) {
        if (x10 != null) {
            x10.d1();
        }
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H getCurrentPosition$lambda$8(Promise promise, X x10) {
        if (x10 != null) {
            x10.h1(promise);
        }
        return H.f36859a;
    }

    private final void performOnPlayerView(final int i10, final Function1 function1) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: r2.f
            @Override // java.lang.Runnable
            public final void run() {
                VideoManagerModule.performOnPlayerView$lambda$0(this.f35081a, i10, function1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void performOnPlayerView$lambda$0(VideoManagerModule videoManagerModule, int i10, Function1 function1) {
        try {
            UIManager uIManager = UIManagerHelper.getUIManager(videoManagerModule.getReactApplicationContext(), 2);
            View viewResolveView = uIManager != null ? uIManager.resolveView(i10) : null;
            if (viewResolveView instanceof X) {
                function1.invoke(viewResolveView);
            } else {
                function1.invoke(null);
            }
        } catch (Exception unused) {
            function1.invoke(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H seekCmd$lambda$2(float f10, X x10) {
        if (x10 != null) {
            x10.T1(Lb.a.d(f10 * 1000.0f));
        }
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H setFullScreenCmd$lambda$4(boolean z10, X x10) {
        if (x10 != null) {
            x10.setFullscreen(z10);
        }
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H setPlayerPauseStateCmd$lambda$1(Boolean bool, X x10) {
        if (x10 != null) {
            q.d(bool);
            x10.setPausedModifier(bool.booleanValue());
        }
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H setSourceCmd$lambda$7(ReadableMap readableMap, VideoManagerModule videoManagerModule, X x10) {
        if (x10 != null) {
            i.a aVar = i.f33270r;
            ReactApplicationContext reactApplicationContext = videoManagerModule.getReactApplicationContext();
            q.f(reactApplicationContext, "getReactApplicationContext(...)");
            x10.setSrc(aVar.c(readableMap, reactApplicationContext));
        }
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H setVolumeCmd$lambda$3(float f10, X x10) {
        if (x10 != null) {
            x10.setVolumeModifier(f10);
        }
        return H.f36859a;
    }

    @ReactMethod
    public final void enterPictureInPictureCmd(int i10) {
        performOnPlayerView(i10, new Function1() { // from class: r2.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.enterPictureInPictureCmd$lambda$5((X) obj);
            }
        });
    }

    @ReactMethod
    public final void exitPictureInPictureCmd(int i10) {
        performOnPlayerView(i10, new Function1() { // from class: r2.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.exitPictureInPictureCmd$lambda$6((X) obj);
            }
        });
    }

    @ReactMethod
    public final void getCurrentPosition(int i10, final Promise promise) {
        q.g(promise, "promise");
        performOnPlayerView(i10, new Function1() { // from class: r2.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.getCurrentPosition$lambda$8(promise, (X) obj);
            }
        });
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @ReactMethod
    public final void seekCmd(int i10, final float f10, float f11) {
        performOnPlayerView(i10, new Function1() { // from class: r2.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.seekCmd$lambda$2(f10, (X) obj);
            }
        });
    }

    @ReactMethod
    public final void setFullScreenCmd(int i10, final boolean z10) {
        performOnPlayerView(i10, new Function1() { // from class: r2.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.setFullScreenCmd$lambda$4(z10, (X) obj);
            }
        });
    }

    @ReactMethod
    public final void setPlayerPauseStateCmd(int i10, final Boolean bool) {
        performOnPlayerView(i10, new Function1() { // from class: r2.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.setPlayerPauseStateCmd$lambda$1(bool, (X) obj);
            }
        });
    }

    @ReactMethod
    public final void setSourceCmd(int i10, final ReadableMap readableMap) {
        performOnPlayerView(i10, new Function1() { // from class: r2.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.setSourceCmd$lambda$7(readableMap, this, (X) obj);
            }
        });
    }

    @ReactMethod
    public final void setVolumeCmd(int i10, final float f10) {
        performOnPlayerView(i10, new Function1() { // from class: r2.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VideoManagerModule.setVolumeCmd$lambda$3(f10, (X) obj);
            }
        });
    }
}
