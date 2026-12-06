package R4;

import p286v4.InterfaceC2305h;

/* JADX INFO: loaded from: classes2.dex */
public enum e implements InterfaceC2305h {
    MESSAGE_DIALOG(20140204),
    PHOTOS(20140324),
    VIDEO(20141218),
    MESSENGER_GENERIC_TEMPLATE(20171115),
    MESSENGER_OPEN_GRAPH_MUSIC_TEMPLATE(20171115),
    MESSENGER_MEDIA_TEMPLATE(20171115);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6385a;

    e(int i10) {
        this.f6385a = i10;
    }

    @Override // p286v4.InterfaceC2305h
    public int a() {
        return this.f6385a;
    }

    @Override // p286v4.InterfaceC2305h
    public String b() {
        return "com.facebook.platform.action.request.MESSAGE_DIALOG";
    }
}
