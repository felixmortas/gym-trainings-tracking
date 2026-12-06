package com.facebook.react.views.scroll;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.PixelUtil;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class ReactScrollViewCommandHelper {
    public static final int COMMAND_FLASH_SCROLL_INDICATORS = 3;
    public static final int COMMAND_SCROLL_TO = 1;
    public static final int COMMAND_SCROLL_TO_END = 2;
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final <T> void scrollTo(ScrollCommandHandler<T> scrollCommandHandler, T t10, ReadableArray readableArray) {
            scrollCommandHandler.scrollTo(t10, new ScrollToCommandData(Math.round(PixelUtil.toPixelFromDIP(readableArray.getDouble(0))), Math.round(PixelUtil.toPixelFromDIP(readableArray.getDouble(1))), readableArray.getBoolean(2)));
        }

        private final <T> void scrollToEnd(ScrollCommandHandler<T> scrollCommandHandler, T t10, ReadableArray readableArray) {
            scrollCommandHandler.scrollToEnd(t10, new ScrollToEndCommandData(readableArray.getBoolean(0)));
        }

        public final Map<String, Integer> getCommandsMap() {
            return L.j(w.a("scrollTo", 1), w.a("scrollToEnd", 2), w.a("flashScrollIndicators", 3));
        }

        public final <T> void receiveCommand(ScrollCommandHandler<T> viewManager, T t10, int i10, ReadableArray readableArray) {
            q.g(viewManager, "viewManager");
            if (t10 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (i10 == 1) {
                if (readableArray == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                scrollTo(viewManager, t10, readableArray);
                return;
            }
            if (i10 == 2) {
                if (readableArray == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                scrollToEnd(viewManager, t10, readableArray);
            } else {
                if (i10 == 3) {
                    viewManager.flashScrollIndicators(t10);
                    return;
                }
                throw new IllegalArgumentException("Unsupported command " + i10 + " received by " + viewManager.getClass().getSimpleName() + ".");
            }
        }

        private Companion() {
        }

        public final <T> void receiveCommand(ScrollCommandHandler<T> viewManager, T t10, String commandType, ReadableArray readableArray) {
            q.g(viewManager, "viewManager");
            q.g(commandType, "commandType");
            if (t10 != null) {
                int iHashCode = commandType.hashCode();
                if (iHashCode != -402165208) {
                    if (iHashCode != 28425985) {
                        if (iHashCode == 2055114131 && commandType.equals("scrollToEnd")) {
                            if (readableArray == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            scrollToEnd(viewManager, t10, readableArray);
                            return;
                        }
                    } else if (commandType.equals("flashScrollIndicators")) {
                        viewManager.flashScrollIndicators(t10);
                        return;
                    }
                } else if (commandType.equals("scrollTo")) {
                    if (readableArray == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    scrollTo(viewManager, t10, readableArray);
                    return;
                }
                throw new IllegalArgumentException("Unsupported command " + commandType + " received by " + viewManager.getClass().getSimpleName() + ".");
            }
            throw new IllegalStateException("Required value was null.");
        }
    }

    public interface ScrollCommandHandler<T> {
        void flashScrollIndicators(T t10);

        void scrollTo(T t10, ScrollToCommandData scrollToCommandData);

        void scrollToEnd(T t10, ScrollToEndCommandData scrollToEndCommandData);
    }

    public static final class ScrollToCommandData {
        public final boolean mAnimated;
        public final int mDestX;
        public final int mDestY;

        public ScrollToCommandData(int i10, int i11, boolean z10) {
            this.mDestX = i10;
            this.mDestY = i11;
            this.mAnimated = z10;
        }
    }

    public static final class ScrollToEndCommandData {
        public final boolean mAnimated;

        public ScrollToEndCommandData(boolean z10) {
            this.mAnimated = z10;
        }
    }

    public static final Map<String, Integer> getCommandsMap() {
        return Companion.getCommandsMap();
    }

    public static final <T> void receiveCommand(ScrollCommandHandler<T> scrollCommandHandler, T t10, int i10, ReadableArray readableArray) {
        Companion.receiveCommand(scrollCommandHandler, t10, i10, readableArray);
    }

    public static final <T> void receiveCommand(ScrollCommandHandler<T> scrollCommandHandler, T t10, String str, ReadableArray readableArray) {
        Companion.receiveCommand(scrollCommandHandler, t10, str, readableArray);
    }
}
