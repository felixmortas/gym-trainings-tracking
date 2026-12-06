package io.sentry.android.replay.gestures;

import Hb.a;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.ISentryLifecycleToken;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.OnRootViewsChangedListener;
import io.sentry.android.replay.WindowsKt;
import io.sentry.android.replay.util.FixedWindowCallback;
import io.sentry.util.AutoClosableReentrantLock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.internal.q;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
public final class GestureRecorder implements OnRootViewsChangedListener {
    public static final int $stable = 8;
    private final SentryOptions options;
    private final ArrayList<WeakReference<View>> rootViews;
    private final AutoClosableReentrantLock rootViewsLock;
    private final TouchRecorderCallback touchRecorderCallback;
    private final WeakHashMap<Window, WeakReference<SentryReplayGestureRecorder>> wrappedWindows;
    private final AutoClosableReentrantLock wrappedWindowsLock;

    @StabilityInferred(parameters = 0)
    public static final class SentryReplayGestureRecorder extends FixedWindowCallback {
        public static final int $stable = 8;
        private final SentryOptions options;
        private volatile TouchRecorderCallback touchRecorderCallback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SentryReplayGestureRecorder(SentryOptions options, TouchRecorderCallback touchRecorderCallback, Window.Callback callback) {
            super(callback);
            q.g(options, "options");
            this.options = options;
            this.touchRecorderCallback = touchRecorderCallback;
        }

        @Override // io.sentry.android.replay.util.FixedWindowCallback, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            if (motionEvent != null) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                q.f(motionEventObtainNoHistory, "obtainNoHistory(...)");
                try {
                    TouchRecorderCallback touchRecorderCallback = this.touchRecorderCallback;
                    if (touchRecorderCallback != null) {
                        touchRecorderCallback.onTouchEvent(motionEventObtainNoHistory);
                    }
                } catch (Throwable th) {
                    try {
                        this.options.getLogger().log(SentryLevel.ERROR, "Error dispatching touch event", th);
                    } finally {
                        motionEventObtainNoHistory.recycle();
                    }
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }

        public final void inert() {
            this.touchRecorderCallback = null;
        }
    }

    public GestureRecorder(SentryOptions options, TouchRecorderCallback touchRecorderCallback) {
        q.g(options, "options");
        q.g(touchRecorderCallback, "touchRecorderCallback");
        this.options = options;
        this.touchRecorderCallback = touchRecorderCallback;
        this.rootViews = new ArrayList<>();
        this.rootViewsLock = new AutoClosableReentrantLock();
        this.wrappedWindows = new WeakHashMap<>();
        this.wrappedWindowsLock = new AutoClosableReentrantLock();
    }

    private final void startGestureTracking(View view) throws Exception {
        Window phoneWindow = WindowsKt.getPhoneWindow(view);
        if (phoneWindow == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Window is invalid, not tracking gestures", new Object[0]);
            return;
        }
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.wrappedWindowsLock.acquire();
        try {
            WeakReference<SentryReplayGestureRecorder> weakReference = this.wrappedWindows.get(phoneWindow);
            if ((weakReference != null ? weakReference.get() : null) != null) {
                a.a(iSentryLifecycleTokenAcquire, null);
                return;
            }
            H h10 = H.f36859a;
            a.a(iSentryLifecycleTokenAcquire, null);
            SentryReplayGestureRecorder sentryReplayGestureRecorder = new SentryReplayGestureRecorder(this.options, this.touchRecorderCallback, phoneWindow.getCallback());
            phoneWindow.setCallback(sentryReplayGestureRecorder);
            ISentryLifecycleToken iSentryLifecycleTokenAcquire2 = this.wrappedWindowsLock.acquire();
            try {
                this.wrappedWindows.put(phoneWindow, new WeakReference<>(sentryReplayGestureRecorder));
                a.a(iSentryLifecycleTokenAcquire2, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    a.a(iSentryLifecycleTokenAcquire2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                a.a(iSentryLifecycleTokenAcquire, th3);
                throw th4;
            }
        }
    }

    private final void stopGestureTracking(View view) throws Exception {
        Window phoneWindow = WindowsKt.getPhoneWindow(view);
        if (phoneWindow == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Window was null in stopGestureTracking", new Object[0]);
            return;
        }
        Window.Callback callback = phoneWindow.getCallback();
        if (callback instanceof SentryReplayGestureRecorder) {
            phoneWindow.setCallback(((SentryReplayGestureRecorder) callback).delegate);
            ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.wrappedWindowsLock.acquire();
            try {
                this.wrappedWindows.remove(phoneWindow);
                a.a(iSentryLifecycleTokenAcquire, null);
                return;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    a.a(iSentryLifecycleTokenAcquire, th);
                    throw th2;
                }
            }
        }
        ISentryLifecycleToken iSentryLifecycleTokenAcquire2 = this.wrappedWindowsLock.acquire();
        try {
            WeakReference<SentryReplayGestureRecorder> weakReference = this.wrappedWindows.get(phoneWindow);
            SentryReplayGestureRecorder sentryReplayGestureRecorder = weakReference != null ? weakReference.get() : null;
            this.wrappedWindows.remove(phoneWindow);
            a.a(iSentryLifecycleTokenAcquire2, null);
            if (sentryReplayGestureRecorder != null) {
                sentryReplayGestureRecorder.inert();
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                a.a(iSentryLifecycleTokenAcquire2, th3);
                throw th4;
            }
        }
    }

    @Override // io.sentry.android.replay.OnRootViewsChangedListener
    public void onRootViewsChanged(View root, boolean z10) throws Exception {
        q.g(root, "root");
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.rootViewsLock.acquire();
        try {
            if (z10) {
                this.rootViews.add(new WeakReference<>(root));
                startGestureTracking(root);
                H h10 = H.f36859a;
            } else {
                stopGestureTracking(root);
                AbstractC2399p.E(this.rootViews, new GestureRecorder$onRootViewsChanged$1$1(root));
            }
            a.a(iSentryLifecycleTokenAcquire, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a.a(iSentryLifecycleTokenAcquire, th);
                throw th2;
            }
        }
    }

    public final void stop() throws Exception {
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.rootViewsLock.acquire();
        try {
            Iterator<T> it = this.rootViews.iterator();
            while (it.hasNext()) {
                View view = (View) ((WeakReference) it.next()).get();
                if (view != null) {
                    q.d(view);
                    stopGestureTracking(view);
                }
            }
            this.rootViews.clear();
            H h10 = H.f36859a;
            a.a(iSentryLifecycleTokenAcquire, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                a.a(iSentryLifecycleTokenAcquire, th);
                throw th2;
            }
        }
    }
}
