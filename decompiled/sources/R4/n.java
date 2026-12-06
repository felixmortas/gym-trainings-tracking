package R4;

import p286v4.InterfaceC2305h;

/* JADX INFO: loaded from: classes2.dex */
public enum n implements InterfaceC2305h {
    SHARE_STORY_ASSET(20170417);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6416a;

    n(int i10) {
        this.f6416a = i10;
    }

    @Override // p286v4.InterfaceC2305h
    public int a() {
        return this.f6416a;
    }

    @Override // p286v4.InterfaceC2305h
    public String b() {
        return "com.facebook.platform.action.request.SHARE_STORY";
    }
}
