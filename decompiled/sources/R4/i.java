package R4;

import p286v4.InterfaceC2305h;

/* JADX INFO: loaded from: classes2.dex */
public enum i implements InterfaceC2305h {
    SHARE_DIALOG(20130618),
    PHOTOS(20140204),
    VIDEO(20141028),
    MULTIMEDIA(20160327),
    HASHTAG(20160327),
    LINK_SHARE_QUOTES(20160327);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6400a;

    i(int i10) {
        this.f6400a = i10;
    }

    @Override // p286v4.InterfaceC2305h
    public int a() {
        return this.f6400a;
    }

    @Override // p286v4.InterfaceC2305h
    public String b() {
        return "com.facebook.platform.action.request.FEED_DIALOG";
    }
}
