package K9;

import android.animation.FloatEvaluator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends FloatEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f4327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f4328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Number f4329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Number f4330d;

    public a(Function1 startValueProvider, Function1 endValueProvider) {
        q.g(startValueProvider, "startValueProvider");
        q.g(endValueProvider, "endValueProvider");
        this.f4327a = startValueProvider;
        this.f4328b = endValueProvider;
    }

    private final Number a(Number number) {
        if (this.f4330d == null) {
            this.f4330d = (Number) this.f4328b.invoke(number);
        }
        return this.f4330d;
    }

    private final Number b(Number number) {
        if (this.f4329c == null) {
            this.f4329c = (Number) this.f4327a.invoke(number);
        }
        return this.f4329c;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.animation.TypeEvaluator
    public Float evaluate(float f10, Number number, Number number2) {
        Number numberB = b(number);
        Number numberA = a(number2);
        if (numberB == null || numberA == null) {
            return null;
        }
        return super.evaluate(f10, numberB, numberA);
    }
}
