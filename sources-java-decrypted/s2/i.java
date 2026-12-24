package s2;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f8449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f8450f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f8451g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f8452h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final i f8453i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final i f8454j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final i f8455k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final i f8456l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final i f8457m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final i f8458n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final i f8459o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final i f8460p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f8463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f8464d;

    static {
        new i(1, (String) null);
        new i(2, (String) null);
        new i(4, (String) null);
        new i(8, (String) null);
        f8449e = new i(16, (String) null);
        new i(32, (String) null);
        f8450f = new i(64, (String) null);
        f8451g = new i(128, (String) null);
        new i(256, p.class);
        new i(512, p.class);
        new i(1024, q.class);
        new i(2048, q.class);
        f8452h = new i(4096, (String) null);
        f8453i = new i(8192, (String) null);
        new i(16384, (String) null);
        new i(32768, (String) null);
        new i(65536, (String) null);
        new i(131072, u.class);
        f8454j = new i(262144, (String) null);
        f8455k = new i(524288, (String) null);
        f8456l = new i(1048576, (String) null);
        new i(2097152, v.class);
        int i9 = Build.VERSION.SDK_INT;
        new i(i9 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN : null, R.id.accessibilityActionShowOnScreen, null, null, null);
        new i(i9 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION : null, R.id.accessibilityActionScrollToPosition, null, null, s.class);
        f8457m = new i(i9 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP : null, R.id.accessibilityActionScrollUp, null, null, null);
        f8458n = new i(i9 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT : null, R.id.accessibilityActionScrollLeft, null, null, null);
        f8459o = new i(i9 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN : null, R.id.accessibilityActionScrollDown, null, null, null);
        f8460p = new i(i9 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT : null, R.id.accessibilityActionScrollRight, null, null, null);
        new i(i9 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        new i(i9 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
        new i(i9 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        new i(i9 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
        new i(i9 >= 23 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK : null, R.id.accessibilityActionContextClick, null, null, null);
        new i(i9 >= 24 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS : null, R.id.accessibilityActionSetProgress, null, null, t.class);
        new i(i9 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, r.class);
        new i(i9 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
        new i(i9 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
        new i(i9 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new i(i9 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        new i(i9 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        new i(i9 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
        new i(i9 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
        new i(i9 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
    }

    public i(int i9, Class cls) {
        this(null, i9, null, null, cls);
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f8461a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof i)) {
            return false;
        }
        Object obj2 = ((i) obj).f8461a;
        Object obj3 = this.f8461a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f8461a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public i(int i9, String str) {
        this(null, i9, str, null, null);
    }

    public i(Object obj, int i9, String str, w wVar, Class cls) {
        this.f8462b = i9;
        this.f8464d = wVar;
        this.f8461a = obj == null ? new AccessibilityNodeInfo.AccessibilityAction(i9, str) : obj;
        this.f8463c = cls;
    }
}
