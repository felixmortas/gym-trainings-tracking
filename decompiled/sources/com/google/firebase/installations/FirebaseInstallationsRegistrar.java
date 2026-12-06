package com.google.firebase.installations;

import U6.C0994c;
import U6.D;
import U6.InterfaceC0995d;
import U6.q;
import V6.j;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static /* synthetic */ p092g7.e a(InterfaceC0995d interfaceC0995d) {
        return new c((R6.e) interfaceC0995d.a(R6.e.class), interfaceC0995d.g(p050d7.i.class), (ExecutorService) interfaceC0995d.f(D.a(T6.a.class, ExecutorService.class)), j.a((Executor) interfaceC0995d.f(D.a(T6.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C0994c> getComponents() {
        return Arrays.asList(C0994c.e(p092g7.e.class).g(LIBRARY_NAME).b(q.k(R6.e.class)).b(q.i(p050d7.i.class)).b(q.j(D.a(T6.a.class, ExecutorService.class))).b(q.j(D.a(T6.b.class, Executor.class))).e(new U6.g() { // from class: g7.f
            @Override // U6.g
            public final Object a(InterfaceC0995d interfaceC0995d) {
                return FirebaseInstallationsRegistrar.a(interfaceC0995d);
            }
        }).d(), p050d7.h.a(), p185n7.h.b(LIBRARY_NAME, "17.2.0"));
    }
}
