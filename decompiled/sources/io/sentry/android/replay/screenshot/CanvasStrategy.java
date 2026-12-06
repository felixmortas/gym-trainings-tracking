package io.sentry.android.replay.screenshot;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import io.sentry.ISentryLifecycleToken;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.ExecutorProvider;
import io.sentry.android.replay.ScreenshotRecorderCallback;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.util.ReplayRunnable;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.IntegrationUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@SuppressLint({"NewApi", "UseKtx"})
public final class CanvasStrategy implements ScreenshotStrategy {
    public static final int $stable = 8;
    private final ScreenshotRecorderConfig config;
    private final ExecutorProvider executor;
    private final AtomicBoolean isClosed;
    private final AtomicBoolean lastCaptureSuccessful;
    private final SentryOptions options;

    @SuppressLint({"NewApi"})
    private final Runnable pictureRenderTask;
    private final Lazy prescaledMatrix$delegate;
    private volatile Bitmap screenshot;
    private final AutoClosableReentrantLock screenshotLock;
    private final ScreenshotRecorderCallback screenshotRecorderCallback;
    private final Surface surface;
    private final SurfaceTexture surfaceTexture;
    private final TextIgnoringDelegateCanvas textIgnoringCanvas;
    private AtomicReference<Picture> unprocessedPictureRef;

    public CanvasStrategy(ExecutorProvider executor, ScreenshotRecorderCallback screenshotRecorderCallback, SentryOptions options, ScreenshotRecorderConfig config) {
        kotlin.jvm.internal.q.g(executor, "executor");
        kotlin.jvm.internal.q.g(options, "options");
        kotlin.jvm.internal.q.g(config, "config");
        this.executor = executor;
        this.screenshotRecorderCallback = screenshotRecorderCallback;
        this.options = options;
        this.config = config;
        this.unprocessedPictureRef = new AtomicReference<>(null);
        this.screenshotLock = new AutoClosableReentrantLock();
        this.prescaledMatrix$delegate = p293vb.k.b(p293vb.n.NONE, new CanvasStrategy$prescaledMatrix$2(this));
        this.lastCaptureSuccessful = new AtomicBoolean(false);
        this.textIgnoringCanvas = new TextIgnoringDelegateCanvas();
        this.isClosed = new AtomicBoolean(false);
        SurfaceTexture surfaceTextureA = a.a(false);
        surfaceTextureA.setDefaultBufferSize(config.getRecordingWidth(), config.getRecordingHeight());
        this.surfaceTexture = surfaceTextureA;
        this.surface = new Surface(surfaceTextureA);
        IntegrationUtils.addIntegrationToSdkVersion("ReplayCanvasStrategy");
        this.pictureRenderTask = new Runnable() { // from class: io.sentry.android.replay.screenshot.b
            @Override // java.lang.Runnable
            public final void run() {
                CanvasStrategy.pictureRenderTask$lambda$3(this.f30125a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$6(CanvasStrategy canvasStrategy) {
        Bitmap bitmap = canvasStrategy.screenshot;
        if (bitmap != null) {
            synchronized (bitmap) {
                try {
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    H h10 = H.f36859a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        canvasStrategy.surface.release();
        canvasStrategy.surfaceTexture.release();
    }

    private final Matrix getPrescaledMatrix() {
        return (Matrix) this.prescaledMatrix$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pictureRenderTask$lambda$3(final CanvasStrategy canvasStrategy) {
        if (canvasStrategy.isClosed.get()) {
            canvasStrategy.options.getLogger().log(SentryLevel.DEBUG, "Canvas Strategy already closed, skipping picture render", new Object[0]);
            return;
        }
        Picture andSet = canvasStrategy.unprocessedPictureRef.getAndSet(null);
        if (andSet == null) {
            return;
        }
        try {
            Canvas canvasLockHardwareCanvas = canvasStrategy.surface.lockHardwareCanvas();
            try {
                canvasLockHardwareCanvas.drawColor(-16777216, PorterDuff.Mode.CLEAR);
                andSet.draw(canvasLockHardwareCanvas);
                canvasStrategy.surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                if (canvasStrategy.screenshot == null) {
                    ISentryLifecycleToken iSentryLifecycleTokenAcquire = canvasStrategy.screenshotLock.acquire();
                    try {
                        if (canvasStrategy.screenshot == null) {
                            canvasStrategy.screenshot = Bitmap.createBitmap(canvasStrategy.config.getRecordingWidth(), canvasStrategy.config.getRecordingHeight(), Bitmap.Config.ARGB_8888);
                        }
                        H h10 = H.f36859a;
                        Hb.a.a(iSentryLifecycleTokenAcquire, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            Hb.a.a(iSentryLifecycleTokenAcquire, th);
                            throw th2;
                        }
                    }
                }
                if (canvasStrategy.isClosed.get()) {
                    canvasStrategy.options.getLogger().log(SentryLevel.DEBUG, "Canvas Strategy already closed, skipping pixel copy request", new Object[0]);
                    return;
                }
                Surface surface = canvasStrategy.surface;
                Bitmap bitmap = canvasStrategy.screenshot;
                kotlin.jvm.internal.q.d(bitmap);
                PixelCopy.request(surface, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: io.sentry.android.replay.screenshot.c
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i10) {
                        CanvasStrategy.pictureRenderTask$lambda$3$lambda$2(this.f30126a, i10);
                    }
                }, canvasStrategy.executor.getBackgroundHandler());
            } catch (Throwable th3) {
                canvasStrategy.surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                throw th3;
            }
        } catch (Throwable th4) {
            canvasStrategy.options.getLogger().log(SentryLevel.ERROR, "Canvas Strategy: picture render failed", th4);
            canvasStrategy.lastCaptureSuccessful.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pictureRenderTask$lambda$3$lambda$2(CanvasStrategy canvasStrategy, int i10) {
        ScreenshotRecorderCallback screenshotRecorderCallback;
        if (canvasStrategy.isClosed.get()) {
            canvasStrategy.options.getLogger().log(SentryLevel.DEBUG, "CanvasStrategy is closed, ignoring capture result", new Object[0]);
            return;
        }
        if (i10 == 0) {
            canvasStrategy.lastCaptureSuccessful.set(true);
            Bitmap bitmap = canvasStrategy.screenshot;
            if (bitmap == null || bitmap.isRecycled() || (screenshotRecorderCallback = canvasStrategy.screenshotRecorderCallback) == null) {
                return;
            }
            screenshotRecorderCallback.onScreenshotRecorded(bitmap);
            return;
        }
        canvasStrategy.options.getLogger().log(SentryLevel.ERROR, "Canvas Strategy: PixelCopy failed with code " + i10, new Object[0]);
        canvasStrategy.lastCaptureSuccessful.set(false);
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    @SuppressLint({"NewApi"})
    public void capture(View root) {
        kotlin.jvm.internal.q.g(root, "root");
        if (this.isClosed.get()) {
            return;
        }
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(this.config.getRecordingWidth(), this.config.getRecordingHeight());
        kotlin.jvm.internal.q.f(canvasBeginRecording, "beginRecording(...)");
        this.textIgnoringCanvas.setDelegate(canvasBeginRecording);
        this.textIgnoringCanvas.setMatrix(getPrescaledMatrix());
        root.draw(this.textIgnoringCanvas);
        picture.endRecording();
        if (this.isClosed.get()) {
            return;
        }
        this.unprocessedPictureRef.set(picture);
        postSafely(this.executor.getBackgroundHandler(), new ReplayRunnable("screenshot_recorder.canvas", this.pictureRenderTask));
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public void close() {
        this.isClosed.set(true);
        postSafely(this.executor.getBackgroundHandler(), new ReplayRunnable("CanvasStrategy.close", new Runnable() { // from class: io.sentry.android.replay.screenshot.d
            @Override // java.lang.Runnable
            public final void run() {
                CanvasStrategy.close$lambda$6(this.f30127a);
            }
        }));
        this.unprocessedPictureRef.getAndSet(null);
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public void emitLastScreenshot() {
        Bitmap bitmap;
        ScreenshotRecorderCallback screenshotRecorderCallback;
        if (!lastCaptureSuccessful() || (bitmap = this.screenshot) == null || bitmap.isRecycled() || (screenshotRecorderCallback = this.screenshotRecorderCallback) == null) {
            return;
        }
        screenshotRecorderCallback.onScreenshotRecorded(bitmap);
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public boolean lastCaptureSuccessful() {
        return this.lastCaptureSuccessful.get();
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public void onContentChanged() {
    }

    public final void postSafely(Handler handler, ReplayRunnable runnable) {
        kotlin.jvm.internal.q.g(handler, "<this>");
        kotlin.jvm.internal.q.g(runnable, "runnable");
        try {
            handler.post(runnable);
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, "Canvas Strategy: failed to post runnable " + runnable.getTaskName(), th);
        }
    }
}
