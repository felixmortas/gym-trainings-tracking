package p188na;

import Ba.a;
import Ya.e;
import java.time.Duration;
import java.util.Collection;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f32621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p175ma.a f32622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Duration f32623c;

    public b(a aVar, p175ma.a aVar2, Duration duration) {
        this.f32621a = aVar;
        this.f32622b = aVar2;
        this.f32623c = duration;
    }

    public e a(Collection collection) {
        try {
            Da.b bVar = (Da.b) this.f32621a.O(collection).get(this.f32623c.toMillis(), TimeUnit.MILLISECONDS);
            if (bVar.isSuccessful()) {
                this.f32622b.c(collection);
                return e.l();
            }
            Throwable error = bVar.getError();
            this.f32622b.b(collection, error);
            return error != null ? e.j(error) : e.k();
        } catch (InterruptedException e10) {
            e = e10;
            this.f32622b.b(collection, e);
            return e.j(e);
        } catch (ExecutionException e11) {
            e = e11;
            this.f32622b.b(collection, e);
            return e.j(e);
        } catch (TimeoutException e12) {
            e = e12;
            this.f32622b.b(collection, e);
            return e.j(e);
        }
    }
}
