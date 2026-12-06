package com.facebook.react.modules.network;

import java.util.List;
import nc.n;
import nc.u;

/* JADX INFO: loaded from: classes.dex */
public interface CookieJarContainer extends n {
    @Override // nc.n
    /* synthetic */ List loadForRequest(u uVar);

    void removeCookieJar();

    @Override // nc.n
    /* synthetic */ void saveFromResponse(u uVar, List list);

    void setCookieJar(n nVar);
}
