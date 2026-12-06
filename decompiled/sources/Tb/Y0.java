package Tb;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class Y0 extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient InterfaceC0956u0 f7718a;

    public Y0(String str, InterfaceC0956u0 interfaceC0956u0) {
        super(str);
        this.f7718a = interfaceC0956u0;
    }

    public Y0(String str) {
        this(str, null);
    }
}
