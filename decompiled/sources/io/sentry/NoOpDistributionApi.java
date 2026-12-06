package io.sentry;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class NoOpDistributionApi implements IDistributionApi {
    private static final NoOpDistributionApi instance = new NoOpDistributionApi();

    private static final class CompletedFuture<T> implements Future<T> {
        private final T result;

        CompletedFuture(T t10) {
            this.result = t10;
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            return false;
        }

        @Override // java.util.concurrent.Future
        public T get() {
            return this.result;
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return false;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return true;
        }

        @Override // java.util.concurrent.Future
        public T get(long j10, TimeUnit timeUnit) {
            return this.result;
        }
    }

    private NoOpDistributionApi() {
    }

    public static NoOpDistributionApi getInstance() {
        return instance;
    }

    @Override // io.sentry.IDistributionApi
    public Future<UpdateStatus> checkForUpdate() {
        return new CompletedFuture(UpdateStatus.UpToDate.getInstance());
    }

    @Override // io.sentry.IDistributionApi
    public UpdateStatus checkForUpdateBlocking() {
        return UpdateStatus.UpToDate.getInstance();
    }

    @Override // io.sentry.IDistributionApi
    public void downloadUpdate(UpdateInfo updateInfo) {
    }

    @Override // io.sentry.IDistributionApi
    public boolean isEnabled() {
        return false;
    }
}
