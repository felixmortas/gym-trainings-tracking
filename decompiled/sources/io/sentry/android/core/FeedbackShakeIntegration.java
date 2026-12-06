package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.NoOpLogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class FeedbackShakeIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {
    private final Application application;
    private volatile WeakReference<Activity> currentActivityRef;
    private SentryAndroidOptions options;
    private volatile Runnable previousOnFormClose;
    private volatile boolean isDialogShowing = false;
    private final SentryShakeDetector shakeDetector = new SentryShakeDetector(NoOpLogger.getInstance());

    public FeedbackShakeIntegration(Application application) {
        this.application = (Application) Objects.requireNonNull(application, "Application is required");
    }

    public static /* synthetic */ void a(FeedbackShakeIntegration feedbackShakeIntegration, Runnable runnable) {
        feedbackShakeIntegration.isDialogShowing = false;
        feedbackShakeIntegration.options.getFeedbackOptions().setOnFormClose(runnable);
        if (runnable != null) {
            runnable.run();
        }
        feedbackShakeIntegration.previousOnFormClose = null;
    }

    public static /* synthetic */ void b(final FeedbackShakeIntegration feedbackShakeIntegration) {
        WeakReference<Activity> weakReference = feedbackShakeIntegration.currentActivityRef;
        final Activity activity = weakReference != null ? weakReference.get() : null;
        Boolean boolIsInBackground = AppState.getInstance().isInBackground();
        if (activity == null || feedbackShakeIntegration.options == null || feedbackShakeIntegration.isDialogShowing || Boolean.TRUE.equals(boolIsInBackground)) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: io.sentry.android.core.c0
            @Override // java.lang.Runnable
            public final void run() {
                FeedbackShakeIntegration.d(this.f29953a, activity);
            }
        });
    }

    public static /* synthetic */ void d(final FeedbackShakeIntegration feedbackShakeIntegration, Activity activity) {
        if (feedbackShakeIntegration.isDialogShowing || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        try {
            feedbackShakeIntegration.isDialogShowing = true;
            final Runnable onFormClose = feedbackShakeIntegration.options.getFeedbackOptions().getOnFormClose();
            feedbackShakeIntegration.previousOnFormClose = onFormClose;
            feedbackShakeIntegration.options.getFeedbackOptions().setOnFormClose(new Runnable() { // from class: io.sentry.android.core.b0
                @Override // java.lang.Runnable
                public final void run() {
                    FeedbackShakeIntegration.a(this.f29949a, onFormClose);
                }
            });
            new SentryUserFeedbackDialog.Builder(activity).create().show();
        } catch (Throwable th) {
            feedbackShakeIntegration.isDialogShowing = false;
            feedbackShakeIntegration.options.getFeedbackOptions().setOnFormClose(feedbackShakeIntegration.previousOnFormClose);
            feedbackShakeIntegration.previousOnFormClose = null;
            feedbackShakeIntegration.options.getLogger().log(SentryLevel.ERROR, "Failed to show feedback dialog on shake.", th);
        }
    }

    private void startShakeDetection(Activity activity) {
        if (this.options == null) {
            return;
        }
        stopShakeDetection();
        this.shakeDetector.start(activity, new SentryShakeDetector.Listener() { // from class: io.sentry.android.core.a0
            @Override // io.sentry.android.core.SentryShakeDetector.Listener
            public final void onShake() {
                FeedbackShakeIntegration.b(this.f29943a);
            }
        });
    }

    private void stopShakeDetection() {
        this.shakeDetector.stop();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.application.unregisterActivityLifecycleCallbacks(this);
        this.shakeDetector.close();
        if (this.isDialogShowing) {
            this.isDialogShowing = false;
            SentryAndroidOptions sentryAndroidOptions = this.options;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getFeedbackOptions().setOnFormClose(this.previousOnFormClose);
            }
            this.previousOnFormClose = null;
        }
        this.currentActivityRef = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Activity activity2 = this.currentActivityRef != null ? this.currentActivityRef.get() : null;
        if (this.isDialogShowing && activity == activity2) {
            this.isDialogShowing = false;
            this.currentActivityRef = null;
            SentryAndroidOptions sentryAndroidOptions = this.options;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getFeedbackOptions().setOnFormClose(this.previousOnFormClose);
            }
            this.previousOnFormClose = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (activity == (this.currentActivityRef != null ? this.currentActivityRef.get() : null)) {
            stopShakeDetection();
            if (this.isDialogShowing) {
                return;
            }
            this.currentActivityRef = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Activity activity2 = this.currentActivityRef != null ? this.currentActivityRef.get() : null;
        if (this.isDialogShowing && activity2 != null && activity2 != activity) {
            this.isDialogShowing = false;
            SentryAndroidOptions sentryAndroidOptions = this.options;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getFeedbackOptions().setOnFormClose(this.previousOnFormClose);
            }
            this.previousOnFormClose = null;
        }
        this.currentActivityRef = new WeakReference<>(activity);
        startShakeDetection(activity);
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

    @Override // io.sentry.Integration
    public void register(IScopes iScopes, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.requireNonNull(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.options = sentryAndroidOptions;
        if (sentryAndroidOptions.getFeedbackOptions().isUseShakeGesture()) {
            this.shakeDetector.init(this.application, this.options.getLogger());
            IntegrationUtils.addIntegrationToSdkVersion("FeedbackShake");
            this.application.registerActivityLifecycleCallbacks(this);
            this.options.getLogger().log(SentryLevel.DEBUG, "FeedbackShakeIntegration installed.", new Object[0]);
            Activity activity = CurrentActivityHolder.getInstance().getActivity();
            if (activity != null) {
                this.currentActivityRef = new WeakReference<>(activity);
                startShakeDetection(activity);
            }
        }
    }
}
