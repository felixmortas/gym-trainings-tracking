package io.sentry.android.core.internal.gestures;

import android.content.Context;
import android.view.MotionEvent;
import android.view.Window;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SpanStatus;

/* JADX INFO: loaded from: classes3.dex */
public final class SentryWindowCallback extends WindowCallbackAdapter {
    private final Window.Callback delegate;
    private final SentryGestureDetector gestureDetector;
    private final SentryGestureListener gestureListener;
    private volatile boolean inert;
    private final MotionEventObtainer motionEventObtainer;
    private final SentryOptions options;

    interface MotionEventObtainer {
        default MotionEvent obtain(MotionEvent motionEvent) {
            return MotionEvent.obtain(motionEvent);
        }
    }

    public SentryWindowCallback(Window.Callback callback, Context context, SentryGestureListener sentryGestureListener, SentryOptions sentryOptions) {
        this(callback, new SentryGestureDetector(context, sentryGestureListener), sentryGestureListener, sentryOptions, new MotionEventObtainer() { // from class: io.sentry.android.core.internal.gestures.SentryWindowCallback.1
        });
    }

    private void handleTouchEvent(MotionEvent motionEvent) {
        if (this.inert) {
            return;
        }
        this.gestureDetector.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 1) {
            this.gestureListener.onUp(motionEvent);
        }
    }

    @Override // io.sentry.android.core.internal.gestures.WindowCallbackAdapter, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            MotionEvent motionEventObtain = this.motionEventObtainer.obtain(motionEvent);
            try {
                handleTouchEvent(motionEventObtain);
            } catch (Throwable th) {
                try {
                    if (this.options != null) {
                        this.options.getLogger().log(SentryLevel.ERROR, "Error dispatching touch event", th);
                    }
                } finally {
                    motionEventObtain.recycle();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public Window.Callback getDelegate() {
        return this.delegate;
    }

    public void stopTracking() {
        this.inert = true;
        this.gestureListener.stopTracing(SpanStatus.CANCELLED);
        this.gestureDetector.recycle();
    }

    SentryWindowCallback(Window.Callback callback, SentryGestureDetector sentryGestureDetector, SentryGestureListener sentryGestureListener, SentryOptions sentryOptions, MotionEventObtainer motionEventObtainer) {
        super(callback);
        this.delegate = callback;
        this.gestureListener = sentryGestureListener;
        this.options = sentryOptions;
        this.gestureDetector = sentryGestureDetector;
        this.motionEventObtainer = motionEventObtainer;
    }
}
