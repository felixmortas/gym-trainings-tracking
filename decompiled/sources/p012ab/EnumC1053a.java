package p012ab;

import java.util.Random;
import java.util.function.Supplier;

/* JADX INFO: renamed from: ab.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
enum EnumC1053a implements Supplier {
    INSTANCE;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Random f10358b = new Random();

    @Override // java.util.function.Supplier
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Random get() {
        return f10358b;
    }
}
