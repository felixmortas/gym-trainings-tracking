package com.facebook.react.uimanager.events;

import L.f;
import android.view.MotionEvent;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.SoftAssertions;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.o;

/* JADX INFO: loaded from: classes2.dex */
public final class TouchEvent extends Event<TouchEvent> {
    private static final int TOUCH_EVENTS_POOL_SIZE = 3;
    public static final long UNSET = Long.MIN_VALUE;
    private short coalescingKey;
    private MotionEvent motionEvent;
    private TouchEventType touchEventType;
    private float viewX;
    private float viewY;
    public static final Companion Companion = new Companion(null);
    private static final String TAG = TouchEvent.class.getSimpleName();
    private static final f EVENTS_POOL = new f(3);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TouchEvent obtain(int i10, TouchEventType touchEventType, MotionEvent motionEvent, long j10, float f10, float f11, TouchEventCoalescingKeyHelper touchEventCoalescingKeyHelper) {
            q.g(touchEventCoalescingKeyHelper, "touchEventCoalescingKeyHelper");
            return obtain(-1, i10, touchEventType, (MotionEvent) p273u4.a.c(motionEvent), j10, f10, f11, touchEventCoalescingKeyHelper);
        }

        private Companion() {
        }

        public final TouchEvent obtain(int i10, int i11, TouchEventType touchEventType, MotionEvent motionEvent, long j10, float f10, float f11, TouchEventCoalescingKeyHelper touchEventCoalescingKeyHelper) {
            q.g(touchEventCoalescingKeyHelper, "touchEventCoalescingKeyHelper");
            TouchEvent touchEvent = (TouchEvent) TouchEvent.EVENTS_POOL.acquire();
            if (touchEvent == null) {
                touchEvent = new TouchEvent(null);
            }
            TouchEvent touchEvent2 = touchEvent;
            Object objC = p273u4.a.c(motionEvent);
            q.f(objC, "assertNotNull(...)");
            touchEvent2.init(i10, i11, touchEventType, (MotionEvent) objC, j10, f10, f11, touchEventCoalescingKeyHelper);
            return touchEvent2;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TouchEventType.values().length];
            try {
                iArr[TouchEventType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TouchEventType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TouchEventType.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TouchEventType.MOVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ TouchEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void init(int i10, int i11, TouchEventType touchEventType, MotionEvent motionEvent, long j10, float f10, float f11, TouchEventCoalescingKeyHelper touchEventCoalescingKeyHelper) {
        super.init(i10, i11, motionEvent.getEventTime());
        short coalescingKey = 0;
        SoftAssertions.assertCondition(j10 != Long.MIN_VALUE, "Gesture start time must be initialized");
        int action = motionEvent.getAction() & SetSpanOperation.SPAN_MAX_PRIORITY;
        if (action == 0) {
            touchEventCoalescingKeyHelper.addCoalescingKey(j10);
        } else if (action == 1) {
            touchEventCoalescingKeyHelper.removeCoalescingKey(j10);
        } else if (action == 2) {
            coalescingKey = touchEventCoalescingKeyHelper.getCoalescingKey(j10);
        } else if (action == 3) {
            touchEventCoalescingKeyHelper.removeCoalescingKey(j10);
        } else {
            if (action != 5 && action != 6) {
                throw new RuntimeException("Unhandled MotionEvent action: " + action);
            }
            touchEventCoalescingKeyHelper.incrementCoalescingKey(j10);
        }
        this.motionEvent = MotionEvent.obtain(motionEvent);
        this.touchEventType = touchEventType;
        this.coalescingKey = coalescingKey;
        this.viewX = f10;
        this.viewY = f11;
    }

    public static final TouchEvent obtain(int i10, int i11, TouchEventType touchEventType, MotionEvent motionEvent, long j10, float f10, float f11, TouchEventCoalescingKeyHelper touchEventCoalescingKeyHelper) {
        return Companion.obtain(i10, i11, touchEventType, motionEvent, j10, f10, f11, touchEventCoalescingKeyHelper);
    }

    private final boolean verifyMotionEvent() {
        if (this.motionEvent != null) {
            return true;
        }
        String TAG2 = TAG;
        q.f(TAG2, "TAG");
        ReactSoftExceptionLogger.logSoftException(TAG2, new IllegalStateException("Cannot dispatch a TouchEvent that has no MotionEvent; the TouchEvent has been recycled"));
        return false;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public boolean canCoalesce() {
        TouchEventType touchEventType = (TouchEventType) p273u4.a.c(this.touchEventType);
        int i10 = touchEventType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[touchEventType.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return false;
        }
        if (i10 == 4) {
            return true;
        }
        throw new RuntimeException("Unknown touch event type: " + this.touchEventType);
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void dispatch(RCTEventEmitter rctEventEmitter) {
        q.g(rctEventEmitter, "rctEventEmitter");
        if (verifyMotionEvent()) {
            TouchesHelper.sendTouchesLegacy(rctEventEmitter, this);
        }
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void dispatchModern(RCTModernEventEmitter rctEventEmitter) {
        q.g(rctEventEmitter, "rctEventEmitter");
        if (verifyMotionEvent()) {
            rctEventEmitter.receiveTouches(this);
        }
    }

    @Override // com.facebook.react.uimanager.events.Event
    public short getCoalescingKey() {
        return this.coalescingKey;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected int getEventCategory() {
        TouchEventType touchEventType = this.touchEventType;
        if (touchEventType == null) {
            return 2;
        }
        int i10 = WhenMappings.$EnumSwitchMapping$0[touchEventType.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2 || i10 == 3) {
            return 1;
        }
        if (i10 == 4) {
            return 4;
        }
        throw new o();
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        TouchEventType.Companion companion = TouchEventType.Companion;
        Object objC = p273u4.a.c(this.touchEventType);
        q.f(objC, "assertNotNull(...)");
        return companion.getJSEventName((TouchEventType) objC);
    }

    public final MotionEvent getMotionEvent() {
        Object objC = p273u4.a.c(this.motionEvent);
        q.f(objC, "assertNotNull(...)");
        return (MotionEvent) objC;
    }

    public final TouchEventType getTouchEventType() {
        Object objC = p273u4.a.c(this.touchEventType);
        q.f(objC, "assertNotNull(...)");
        return (TouchEventType) objC;
    }

    public final float getViewX() {
        return this.viewX;
    }

    public final float getViewY() {
        return this.viewY;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void onDispose() {
        MotionEvent motionEvent = this.motionEvent;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.motionEvent = null;
        try {
            EVENTS_POOL.release(this);
        } catch (IllegalStateException e10) {
            String TAG2 = TAG;
            q.f(TAG2, "TAG");
            ReactSoftExceptionLogger.logSoftException(TAG2, e10);
        }
    }

    private TouchEvent() {
    }

    public static final TouchEvent obtain(int i10, TouchEventType touchEventType, MotionEvent motionEvent, long j10, float f10, float f11, TouchEventCoalescingKeyHelper touchEventCoalescingKeyHelper) {
        return Companion.obtain(i10, touchEventType, motionEvent, j10, f10, f11, touchEventCoalescingKeyHelper);
    }
}
