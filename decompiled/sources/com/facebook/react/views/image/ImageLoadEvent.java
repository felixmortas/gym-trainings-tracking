package com.facebook.react.views.image;

import app.notifee.core.event.LogEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.horcrux.svg.events.SvgLoadEvent;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class ImageLoadEvent extends Event<ImageLoadEvent> {
    public static final Companion Companion = new Companion(null);
    public static final int ON_ERROR = 1;
    public static final int ON_LOAD = 2;
    public static final int ON_LOAD_END = 3;
    public static final int ON_LOAD_START = 4;
    public static final int ON_PROGRESS = 5;
    private final String errorMessage;
    private final int eventType;
    private final int height;
    private final int loaded;
    private final String sourceUri;
    private final int total;
    private final int width;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ImageLoadEvent createErrorEvent(int i10, Throwable throwable) {
            q.g(throwable, "throwable");
            return createErrorEvent(-1, i10, throwable);
        }

        public final ImageLoadEvent createLoadEndEvent(int i10) {
            return createLoadEndEvent(-1, i10);
        }

        public final ImageLoadEvent createLoadEvent(int i10, String str, int i11, int i12) {
            return createLoadEvent(-1, i10, str, i11, i12);
        }

        public final ImageLoadEvent createLoadStartEvent(int i10) {
            return createLoadStartEvent(-1, i10);
        }

        public final ImageLoadEvent createProgressEvent(int i10, String str, int i11, int i12) {
            return createProgressEvent(-1, i10, str, i11, i12);
        }

        public final String eventNameForType(int i10) {
            if (i10 == 1) {
                return "topError";
            }
            if (i10 == 2) {
                return SvgLoadEvent.EVENT_NAME;
            }
            if (i10 == 3) {
                return "topLoadEnd";
            }
            if (i10 == 4) {
                return "topLoadStart";
            }
            if (i10 == 5) {
                return "topProgress";
            }
            throw new IllegalStateException(("Invalid image event: " + i10).toString());
        }

        private Companion() {
        }

        public final ImageLoadEvent createErrorEvent(int i10, int i11, Throwable throwable) {
            q.g(throwable, "throwable");
            return new ImageLoadEvent(i10, i11, 1, throwable.getMessage(), null, 0, 0, 0, 0, null);
        }

        public final ImageLoadEvent createLoadEndEvent(int i10, int i11) {
            return new ImageLoadEvent(i10, i11, 3, null, null, 0, 0, 0, 0, 504, null);
        }

        public final ImageLoadEvent createLoadEvent(int i10, int i11, String str, int i12, int i13) {
            return new ImageLoadEvent(i10, i11, 2, null, str, i12, i13, 0, 0, null);
        }

        public final ImageLoadEvent createLoadStartEvent(int i10, int i11) {
            return new ImageLoadEvent(i10, i11, 4, null, null, 0, 0, 0, 0, 504, null);
        }

        public final ImageLoadEvent createProgressEvent(int i10, int i11, String str, int i12, int i13) {
            return new ImageLoadEvent(i10, i11, 5, null, str, 0, 0, i12, i13, null);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ImageEventType {
    }

    public /* synthetic */ ImageLoadEvent(int i10, int i11, int i12, String str, String str2, int i13, int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, str, str2, i13, i14, i15, i16);
    }

    public static final ImageLoadEvent createErrorEvent(int i10, int i11, Throwable th) {
        return Companion.createErrorEvent(i10, i11, th);
    }

    private final WritableMap createEventDataSource() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("uri", this.sourceUri);
        writableMapCreateMap.putDouble("width", this.width);
        writableMapCreateMap.putDouble("height", this.height);
        q.f(writableMapCreateMap, "apply(...)");
        return writableMapCreateMap;
    }

    public static final ImageLoadEvent createLoadEndEvent(int i10) {
        return Companion.createLoadEndEvent(i10);
    }

    public static final ImageLoadEvent createLoadEvent(int i10, int i11, String str, int i12, int i13) {
        return Companion.createLoadEvent(i10, i11, str, i12, i13);
    }

    public static final ImageLoadEvent createLoadStartEvent(int i10) {
        return Companion.createLoadStartEvent(i10);
    }

    public static final ImageLoadEvent createProgressEvent(int i10, int i11, String str, int i12, int i13) {
        return Companion.createProgressEvent(i10, i11, str, i12, i13);
    }

    public static final String eventNameForType(int i10) {
        return Companion.eventNameForType(i10);
    }

    @Override // com.facebook.react.uimanager.events.Event
    public short getCoalescingKey() {
        return (short) this.eventType;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        int i10 = this.eventType;
        if (i10 == 1) {
            writableMapCreateMap.putString(LogEvent.LEVEL_ERROR, this.errorMessage);
            return writableMapCreateMap;
        }
        if (i10 == 2) {
            writableMapCreateMap.putMap("source", createEventDataSource());
            return writableMapCreateMap;
        }
        if (i10 != 5) {
            return writableMapCreateMap;
        }
        writableMapCreateMap.putInt("loaded", this.loaded);
        writableMapCreateMap.putInt("total", this.total);
        writableMapCreateMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, ((double) this.loaded) / ((double) this.total));
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return Companion.eventNameForType(this.eventType);
    }

    /* synthetic */ ImageLoadEvent(int i10, int i11, int i12, String str, String str2, int i13, int i14, int i15, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, (i17 & 8) != 0 ? null : str, (i17 & 16) != 0 ? null : str2, (i17 & 32) != 0 ? 0 : i13, (i17 & 64) != 0 ? 0 : i14, (i17 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? 0 : i15, (i17 & 256) != 0 ? 0 : i16);
    }

    public static final ImageLoadEvent createErrorEvent(int i10, Throwable th) {
        return Companion.createErrorEvent(i10, th);
    }

    public static final ImageLoadEvent createLoadEndEvent(int i10, int i11) {
        return Companion.createLoadEndEvent(i10, i11);
    }

    public static final ImageLoadEvent createLoadEvent(int i10, String str, int i11, int i12) {
        return Companion.createLoadEvent(i10, str, i11, i12);
    }

    public static final ImageLoadEvent createLoadStartEvent(int i10, int i11) {
        return Companion.createLoadStartEvent(i10, i11);
    }

    public static final ImageLoadEvent createProgressEvent(int i10, String str, int i11, int i12) {
        return Companion.createProgressEvent(i10, str, i11, i12);
    }

    private ImageLoadEvent(int i10, int i11, int i12, String str, String str2, int i13, int i14, int i15, int i16) {
        super(i10, i11);
        this.eventType = i12;
        this.errorMessage = str;
        this.sourceUri = str2;
        this.width = i13;
        this.height = i14;
        this.loaded = i15;
        this.total = i16;
    }
}
