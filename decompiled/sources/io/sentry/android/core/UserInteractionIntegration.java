package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.InterfaceC1211o;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.gestures.NoOpWindowCallback;
import io.sentry.android.core.internal.gestures.SentryGestureListener;
import io.sentry.android.core.internal.gestures.SentryWindowCallback;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class UserInteractionIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {
    private final Application application;
    private final boolean isAndroidxLifecycleAvailable;
    private SentryAndroidOptions options;
    private IScopes scopes;
    private final WeakHashMap<Window, WeakReference<SentryWindowCallback>> wrappedWindows = new WeakHashMap<>();
    private final Object wrappedWindowsLock = new Object();

    public UserInteractionIntegration(Application application, io.sentry.util.LoadClass loadClass) {
        this.application = (Application) Objects.requireNonNull(application, "Application is required");
        this.isAndroidxLifecycleAvailable = loadClass.isClassAvailable("androidx.lifecycle.Lifecycle", this.options);
    }

    private void startTracking(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            SentryAndroidOptions sentryAndroidOptions = this.options;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().log(SentryLevel.INFO, "Window was null in startTracking", new Object[0]);
                return;
            }
            return;
        }
        if (this.scopes == null || this.options == null) {
            return;
        }
        synchronized (this.wrappedWindowsLock) {
            try {
                WeakReference<SentryWindowCallback> weakReference = this.wrappedWindows.get(window);
                if (weakReference == null || weakReference.get() == null) {
                    Window.Callback callback = window.getCallback();
                    if (callback == null) {
                        callback = new NoOpWindowCallback();
                    }
                    SentryWindowCallback sentryWindowCallback = new SentryWindowCallback(callback, activity, new SentryGestureListener(activity, this.scopes, this.options), this.options);
                    window.setCallback(sentryWindowCallback);
                    synchronized (this.wrappedWindowsLock) {
                        this.wrappedWindows.put(window, new WeakReference<>(sentryWindowCallback));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void stopTracking(Activity activity) {
        Window window = activity.getWindow();
        if (window != null) {
            unwrapWindow(window);
            return;
        }
        SentryAndroidOptions sentryAndroidOptions = this.options;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().log(SentryLevel.INFO, "Window was null in stopTracking", new Object[0]);
        }
    }

    private void unwrapWindow(Window window) {
        SentryWindowCallback sentryWindowCallback;
        Window.Callback callback = window.getCallback();
        if (callback instanceof SentryWindowCallback) {
            SentryWindowCallback sentryWindowCallback2 = (SentryWindowCallback) callback;
            sentryWindowCallback2.stopTracking();
            if (sentryWindowCallback2.getDelegate() instanceof NoOpWindowCallback) {
                window.setCallback(null);
            } else {
                window.setCallback(sentryWindowCallback2.getDelegate());
            }
            synchronized (this.wrappedWindowsLock) {
                this.wrappedWindows.remove(window);
            }
            return;
        }
        synchronized (this.wrappedWindowsLock) {
            try {
                WeakReference<SentryWindowCallback> weakReferenceRemove = this.wrappedWindows.remove(window);
                sentryWindowCallback = weakReferenceRemove != null ? weakReferenceRemove.get() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (sentryWindowCallback != null) {
            sentryWindowCallback.stopTracking();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ArrayList<Window> arrayList;
        this.application.unregisterActivityLifecycleCallbacks(this);
        synchronized (this.wrappedWindowsLock) {
            arrayList = new ArrayList(this.wrappedWindows.keySet());
        }
        for (Window window : arrayList) {
            if (window != null) {
                unwrapWindow(window);
            }
        }
        synchronized (this.wrappedWindowsLock) {
            this.wrappedWindows.clear();
        }
        SentryAndroidOptions sentryAndroidOptions = this.options;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().log(SentryLevel.DEBUG, "UserInteractionIntegration removed.", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        stopTracking(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        startTracking(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.sentry.Integration
    public void register(IScopes iScopes, SentryOptions sentryOptions) {
        this.options = (SentryAndroidOptions) Objects.requireNonNull(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.scopes = (IScopes) Objects.requireNonNull(iScopes, "Scopes are required");
        boolean z10 = this.options.isEnableUserInteractionBreadcrumbs() || this.options.isEnableUserInteractionTracing();
        ILogger logger = this.options.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.log(sentryLevel, "UserInteractionIntegration enabled: %s", Boolean.valueOf(z10));
        if (z10) {
            this.application.registerActivityLifecycleCallbacks(this);
            this.options.getLogger().log(sentryLevel, "UserInteractionIntegration installed.", new Object[0]);
            IntegrationUtils.addIntegrationToSdkVersion("UserInteraction");
            if (this.isAndroidxLifecycleAvailable) {
                Activity activity = CurrentActivityHolder.getInstance().getActivity();
                if ((activity instanceof InterfaceC1211o) && ((InterfaceC1211o) activity).getLifecycle().b() == AbstractC1203g.b.RESUMED) {
                    startTracking(activity);
                }
            }
        }
    }
}
