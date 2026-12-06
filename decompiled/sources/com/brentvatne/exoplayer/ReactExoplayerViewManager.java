package com.brentvatne.exoplayer;

import android.content.Context;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p206p2.EnumC2264a;

/* JADX INFO: loaded from: classes.dex */
public final class ReactExoplayerViewManager extends ViewGroupManager<X> {
    public static final a Companion = new a(null);
    private static final String PROP_AUDIO_OUTPUT = "audioOutput";
    private static final String PROP_BUFFERING_STRATEGY = "bufferingStrategy";
    private static final String PROP_CONTROLS = "controls";
    private static final String PROP_CONTROLS_STYLES = "controlsStyles";
    private static final String PROP_DEBUG = "debug";
    private static final String PROP_DISABLE_DISCONNECT_ERROR = "disableDisconnectError";
    private static final String PROP_DISABLE_FOCUS = "disableFocus";
    private static final String PROP_ENTER_PICTURE_IN_PICTURE_ON_LEAVE = "enterPictureInPictureOnLeave";
    private static final String PROP_FOCUSABLE = "focusable";
    private static final String PROP_FULLSCREEN = "fullscreen";
    private static final String PROP_MAXIMUM_BIT_RATE = "maxBitRate";
    private static final String PROP_MUTED = "muted";
    private static final String PROP_PAUSED = "paused";
    private static final String PROP_PLAY_IN_BACKGROUND = "playInBackground";
    private static final String PROP_PREVENTS_DISPLAY_SLEEP_DURING_VIDEO_PLAYBACK = "preventsDisplaySleepDuringVideoPlayback";
    private static final String PROP_PROGRESS_UPDATE_INTERVAL = "progressUpdateInterval";
    private static final String PROP_RATE = "rate";
    private static final String PROP_REPEAT = "repeat";
    private static final String PROP_REPORT_BANDWIDTH = "reportBandwidth";
    private static final String PROP_RESIZE_MODE = "resizeMode";
    private static final String PROP_SELECTED_AUDIO_TRACK = "selectedAudioTrack";
    private static final String PROP_SELECTED_AUDIO_TRACK_TYPE = "type";
    private static final String PROP_SELECTED_AUDIO_TRACK_VALUE = "value";
    private static final String PROP_SELECTED_TEXT_TRACK = "selectedTextTrack";
    private static final String PROP_SELECTED_TEXT_TRACK_TYPE = "type";
    private static final String PROP_SELECTED_TEXT_TRACK_VALUE = "value";
    private static final String PROP_SELECTED_VIDEO_TRACK = "selectedVideoTrack";
    private static final String PROP_SELECTED_VIDEO_TRACK_TYPE = "type";
    private static final String PROP_SELECTED_VIDEO_TRACK_VALUE = "value";
    private static final String PROP_SHOW_NOTIFICATION_CONTROLS = "showNotificationControls";
    private static final String PROP_SHUTTER_COLOR = "shutterColor";
    private static final String PROP_SRC = "src";
    private static final String PROP_SUBTITLE_STYLE = "subtitleStyle";
    private static final String PROP_VIEW_TYPE = "viewType";
    private static final String PROP_VOLUME = "volume";
    private static final String REACT_CLASS = "RCTVideo";
    private static final String TAG = "ExoViewManager";
    private final D config;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public ReactExoplayerViewManager(D config) {
        kotlin.jvm.internal.q.g(config, "config");
        this.config = config;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return EnumC2264a.f33701b.a();
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @ReactProp(name = PROP_AUDIO_OUTPUT)
    public final void setAudioOutput(X videoView, String audioOutput) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        kotlin.jvm.internal.q.g(audioOutput, "audioOutput");
        videoView.setAudioOutput(EnumC1353a.f18890c.a(audioOutput));
    }

    @ReactProp(name = PROP_BUFFERING_STRATEGY)
    public final void setBufferingStrategy(X videoView, String bufferingStrategy) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        kotlin.jvm.internal.q.g(bufferingStrategy, "bufferingStrategy");
        videoView.setBufferingStrategy(p193o2.c.f33226a.a(bufferingStrategy));
    }

    @ReactProp(defaultBoolean = false, name = PROP_CONTROLS)
    public final void setControls(X videoView, boolean z10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setControls(z10);
    }

    @ReactProp(name = PROP_CONTROLS_STYLES)
    public final void setControlsStyles(X videoView, ReadableMap readableMap) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setControlsStyles(p193o2.e.f33239o.a(readableMap));
    }

    @ReactProp(defaultBoolean = false, name = "debug")
    public final void setDebug(X videoView, ReadableMap readableMap) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        boolean zB = p219q2.b.b(readableMap, "enable", false);
        boolean zB2 = p219q2.b.b(readableMap, "thread", false);
        if (zB) {
            p219q2.a.e(2, zB2);
        } else {
            p219q2.a.e(5, zB2);
        }
        videoView.setDebug(zB);
    }

    @ReactProp(defaultBoolean = false, name = PROP_DISABLE_DISCONNECT_ERROR)
    public final void setDisableDisconnectError(X videoView, boolean z10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setDisableDisconnectError(z10);
    }

    @ReactProp(defaultBoolean = false, name = PROP_DISABLE_FOCUS)
    public final void setDisableFocus(X videoView, boolean z10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setDisableFocus(z10);
    }

    @ReactProp(defaultBoolean = false, name = PROP_ENTER_PICTURE_IN_PICTURE_ON_LEAVE)
    public final void setEnterPictureInPictureOnLeave(X videoView, boolean z10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setEnterPictureInPictureOnLeave(z10);
    }

    @ReactProp(defaultBoolean = true, name = PROP_FOCUSABLE)
    public final void setFocusable(X videoView, boolean z10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setFocusable(z10);
    }

    @ReactProp(defaultBoolean = false, name = "fullscreen")
    public final void setFullscreen(X videoView, boolean z10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setFullscreen(z10);
    }

    @ReactProp(name = PROP_MAXIMUM_BIT_RATE)
    public final void setMaxBitRate(X videoView, float f10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setMaxBitRateModifier((int) f10);
    }

    @ReactProp(defaultBoolean = false, name = PROP_MUTED)
    public final void setMuted(X videoView, boolean z10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setMutedModifier(z10);
    }

    @ReactProp(defaultBoolean = false, name = PROP_PAUSED)
    public final void setPaused(X videoView, boolean z10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setPausedModifier(z10);
    }

    @ReactProp(defaultBoolean = false, name = PROP_PLAY_IN_BACKGROUND)
    public final void setPlayInBackground(X videoView, boolean z10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setPlayInBackground(z10);
    }

    @ReactProp(defaultBoolean = false, name = PROP_PREVENTS_DISPLAY_SLEEP_DURING_VIDEO_PLAYBACK)
    public final void setPreventsDisplaySleepDuringVideoPlayback(X videoView, boolean z10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setPreventsDisplaySleepDuringVideoPlayback(z10);
    }

    @ReactProp(defaultFloat = 250.0f, name = PROP_PROGRESS_UPDATE_INTERVAL)
    public final void setProgressUpdateInterval(X videoView, float f10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setProgressUpdateInterval(f10);
    }

    @ReactProp(name = PROP_RATE)
    public final void setRate(X videoView, float f10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setRateModifier(f10);
    }

    @ReactProp(defaultBoolean = false, name = PROP_REPEAT)
    public final void setRepeat(X videoView, boolean z10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setRepeatModifier(z10);
    }

    @ReactProp(defaultBoolean = false, name = PROP_REPORT_BANDWIDTH)
    public final void setReportBandwidth(X videoView, boolean z10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setReportBandwidth(z10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        if (r5.equals("none") != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        r4.setResizeModeModifier(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if (r5.equals("contain") == false) goto L19;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @com.facebook.react.uimanager.annotations.ReactProp(name = "resizeMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setResizeMode(com.brentvatne.exoplayer.X r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "videoView"
            kotlin.jvm.internal.q.g(r4, r0)
            java.lang.String r0 = "resizeMode"
            kotlin.jvm.internal.q.g(r5, r0)
            int r0 = r5.hashCode()
            r1 = 0
            switch(r0) {
                case -1881872635: goto L36;
                case 3387192: goto L2a;
                case 94852023: goto L1c;
                case 951526612: goto L13;
                default: goto L12;
            }
        L12:
            goto L3e
        L13:
            java.lang.String r0 = "contain"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L32
            goto L3e
        L1c:
            java.lang.String r0 = "cover"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L25
            goto L3e
        L25:
            r5 = 4
            r4.setResizeModeModifier(r5)
            return
        L2a:
            java.lang.String r0 = "none"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L3e
        L32:
            r4.setResizeModeModifier(r1)
            return
        L36:
            java.lang.String r0 = "stretch"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L5d
        L3e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "Unsupported resize mode: "
            r0.append(r2)
            r0.append(r5)
            java.lang.String r5 = " - falling back to fit"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = "ExoViewManager"
            p219q2.a.f(r0, r5)
            r4.setResizeModeModifier(r1)
            return
        L5d:
            r5 = 3
            r4.setResizeModeModifier(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.brentvatne.exoplayer.ReactExoplayerViewManager.setResizeMode(com.brentvatne.exoplayer.X, java.lang.String):void");
    }

    @ReactProp(name = PROP_SELECTED_AUDIO_TRACK)
    public final void setSelectedAudioTrack(X videoView, ReadableMap readableMap) {
        String strG;
        String strG2;
        kotlin.jvm.internal.q.g(videoView, "videoView");
        if (readableMap != null) {
            strG = p219q2.b.g(readableMap, "type");
            strG2 = p219q2.b.g(readableMap, "value");
        } else {
            strG = null;
            strG2 = null;
        }
        videoView.V1(strG, strG2);
    }

    @ReactProp(name = PROP_SELECTED_TEXT_TRACK)
    public final void setSelectedTextTrack(X videoView, ReadableMap readableMap) {
        String strG;
        String strG2;
        kotlin.jvm.internal.q.g(videoView, "videoView");
        if (readableMap != null) {
            strG = p219q2.b.g(readableMap, "type");
            strG2 = p219q2.b.g(readableMap, "value");
        } else {
            strG = null;
            strG2 = null;
        }
        videoView.W1(strG, strG2);
    }

    @ReactProp(name = PROP_SELECTED_VIDEO_TRACK)
    public final void setSelectedVideoTrack(X videoView, ReadableMap readableMap) {
        String strG;
        String strG2;
        kotlin.jvm.internal.q.g(videoView, "videoView");
        if (readableMap != null) {
            strG = p219q2.b.g(readableMap, "type");
            strG2 = p219q2.b.g(readableMap, "value");
        } else {
            strG = null;
            strG2 = null;
        }
        videoView.Y1(strG, strG2);
    }

    @ReactProp(name = PROP_SHOW_NOTIFICATION_CONTROLS)
    public final void setShowNotificationControls(X videoView, boolean z10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setShowNotificationControls(z10);
    }

    @ReactProp(defaultInt = -16777216, name = PROP_SHUTTER_COLOR)
    public final void setShutterColor(X videoView, int i10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setShutterColor(Integer.valueOf(i10));
    }

    @ReactProp(name = PROP_SRC)
    public final void setSrc(X videoView, ReadableMap readableMap) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        Context applicationContext = videoView.getContext().getApplicationContext();
        o2.i.a aVar = p193o2.i.f33270r;
        kotlin.jvm.internal.q.d(applicationContext);
        videoView.setSrc(aVar.c(readableMap, applicationContext));
    }

    @ReactProp(name = PROP_SUBTITLE_STYLE)
    public final void setSubtitleStyle(X videoView, ReadableMap readableMap) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setSubtitleStyle(p193o2.j.f33294h.a(readableMap));
    }

    @ReactProp(defaultInt = 1, name = PROP_VIEW_TYPE)
    public final void setViewType(X videoView, int i10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setViewType(i10);
    }

    @ReactProp(defaultFloat = 1.0f, name = PROP_VOLUME)
    public final void setVolume(X videoView, float f10) {
        kotlin.jvm.internal.q.g(videoView, "videoView");
        videoView.setVolumeModifier(f10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(ThemedReactContext reactContext, X view) {
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
        kotlin.jvm.internal.q.g(view, "view");
        super.addEventEmitters(reactContext, view);
        view.f18821a.T(reactContext, view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public X createViewInstance(ThemedReactContext themedReactContext) {
        kotlin.jvm.internal.q.g(themedReactContext, "themedReactContext");
        p232r2.c.f35075d.a().j(this);
        return new X(themedReactContext, this.config);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(X view) {
        kotlin.jvm.internal.q.g(view, "view");
        view.V0();
        view.d1();
        p232r2.c.f35075d.a().l(this);
    }
}
