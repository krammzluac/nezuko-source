package z2;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.p0;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import o.l;
import r2.h0;
import r2.i0;
import r2.y0;
import s2.k;
import s2.o;
import v1.s;
import v1.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends r2.c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Rect f10951n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final s f10952o = new s();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final u f10953p = new u();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f10958h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f10959i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f10960j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f10954d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f10955e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f10956f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f10957g = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10961k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10962l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10963m = Integer.MIN_VALUE;

    public b(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f10959i = view;
        this.f10958h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap weakHashMap = y0.f7923a;
        if (h0.c(view) == 0) {
            h0.s(view, 1);
        }
    }

    @Override // r2.c
    public final p0 b(View view) {
        if (this.f10960j == null) {
            this.f10960j = new a(this);
        }
        return this.f10960j;
    }

    @Override // r2.c
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
    }

    @Override // r2.c
    public final void d(View view, k kVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f7830a;
        AccessibilityNodeInfo accessibilityNodeInfo = kVar.f8467a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Chip chip = ((h5.c) this).f4834q;
        accessibilityNodeInfo.setCheckable(chip.d());
        accessibilityNodeInfo.setClickable(chip.isClickable());
        kVar.i(chip.getAccessibilityClassName());
        CharSequence text = chip.getText();
        if (Build.VERSION.SDK_INT >= 23) {
            kVar.p(text);
        } else {
            accessibilityNodeInfo.setContentDescription(text);
        }
    }

    public final boolean j(int i9) {
        if (this.f10962l != i9) {
            return false;
        }
        this.f10962l = Integer.MIN_VALUE;
        h5.c cVar = (h5.c) this;
        if (i9 == 1) {
            Chip chip = cVar.f4834q;
            chip.E = false;
            chip.refreshDrawableState();
        }
        q(i9, 8);
        return true;
    }

    public final k k(int i9) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        k kVar = new k(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        kVar.i("android.view.View");
        Rect rect = f10951n;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        kVar.f8468b = -1;
        View view = this.f10959i;
        accessibilityNodeInfoObtain.setParent(view);
        o(i9, kVar);
        if (kVar.g() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f10955e;
        kVar.d(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(view.getContext().getPackageName());
        kVar.f8469c = i9;
        accessibilityNodeInfoObtain.setSource(view, i9);
        if (this.f10961k == i9) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            kVar.a(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            kVar.a(64);
        }
        boolean z = this.f10962l == i9;
        if (z) {
            kVar.a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            kVar.a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z);
        int[] iArr = this.f10957g;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.f10954d;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            kVar.d(rect3);
            if (kVar.f8468b != -1) {
                k kVar2 = new k(AccessibilityNodeInfo.obtain());
                int i10 = kVar.f8468b;
                while (true) {
                    accessibilityNodeInfo = kVar2.f8467a;
                    if (i10 == -1) {
                        break;
                    }
                    kVar2.f8468b = -1;
                    accessibilityNodeInfo.setParent(view, -1);
                    accessibilityNodeInfo.setBoundsInParent(rect);
                    o(i10, kVar2);
                    kVar2.d(rect2);
                    rect3.offset(rect2.left, rect2.top);
                    i10 = kVar2.f8468b;
                }
                accessibilityNodeInfo.recycle();
            }
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f10956f;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                AccessibilityNodeInfo accessibilityNodeInfo2 = kVar.f8467a;
                accessibilityNodeInfo2.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (parent instanceof View) {
                        View view2 = (View) parent;
                        if (view2.getAlpha() > 0.0f && view2.getVisibility() == 0) {
                            parent = view2.getParent();
                        }
                    }
                    if (parent != null) {
                        accessibilityNodeInfo2.setVisibleToUser(true);
                    }
                }
            }
        }
        return kVar;
    }

    public abstract void l(ArrayList arrayList);

    /* JADX WARN: Code duplicated, block: B:120:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:56:0x010b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0118  */
    /* JADX WARN: Code duplicated, block: B:62:0x011f  */
    /* JADX WARN: Code duplicated, block: B:68:0x012d  */
    /* JADX WARN: Code duplicated, block: B:70:0x014e  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a5  */
    public final boolean m(int i9, Rect rect) {
        Object obj;
        k kVar;
        int i10;
        Rect rect2;
        int i11;
        int iWidth;
        int iH;
        Rect rect3;
        int i12;
        k kVar2;
        int i13;
        int iK;
        int iM;
        int i14;
        int iHeight;
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        l lVar = new l();
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            lVar.g(((Integer) arrayList.get(i15)).intValue(), k(((Integer) arrayList.get(i15)).intValue()));
        }
        int i16 = this.f10962l;
        int iF = Integer.MIN_VALUE;
        k kVar3 = i16 == Integer.MIN_VALUE ? null : (k) lVar.e(i16, null);
        s sVar = f10952o;
        u uVar = f10953p;
        View view = this.f10959i;
        if (i9 == 1 || i9 == 2) {
            WeakHashMap weakHashMap = y0.f7923a;
            boolean z = i0.d(view) == 1;
            uVar.getClass();
            int iH2 = lVar.h();
            ArrayList arrayList2 = new ArrayList(iH2);
            for (int i17 = 0; i17 < iH2; i17++) {
                arrayList2.add((k) lVar.i(i17));
            }
            Collections.sort(arrayList2, new c(z, sVar));
            if (i9 == 1) {
                int size = arrayList2.size();
                if (kVar3 != null) {
                    size = arrayList2.indexOf(kVar3);
                }
                int i18 = size - 1;
                if (i18 >= 0) {
                    obj = arrayList2.get(i18);
                } else {
                    obj = null;
                }
            } else {
                if (i9 != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (kVar3 == null ? -1 : arrayList2.lastIndexOf(kVar3)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                } else {
                    obj = null;
                }
            }
            kVar = (k) obj;
        } else {
            if (i9 != 17 && i9 != 33 && i9 != 66 && i9 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect4 = new Rect();
            int i19 = this.f10962l;
            if (i19 != Integer.MIN_VALUE) {
                n(i19).d(rect4);
            } else if (rect != null) {
                rect4.set(rect);
            } else {
                int width = view.getWidth();
                int height = view.getHeight();
                if (i9 == 17) {
                    rect4.set(width, 0, width, height);
                } else if (i9 == 33) {
                    rect4.set(0, height, width, height);
                } else if (i9 == 66) {
                    rect4.set(-1, 0, -1, height);
                } else {
                    if (i9 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect4.set(0, -1, width, -1);
                }
                rect2 = new Rect(rect4);
                if (i9 != 17) {
                    if (i9 != 33) {
                        i14 = 0;
                        iHeight = rect4.height() + 1;
                    } else if (i9 != 66) {
                        i11 = 0;
                        iWidth = -(rect4.width() + 1);
                    } else {
                        if (i9 == 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        iHeight = -(rect4.height() + 1);
                        i14 = 0;
                    }
                    rect2.offset(i14, iHeight);
                    uVar.getClass();
                    iH = lVar.h();
                    rect3 = new Rect();
                    kVar = null;
                    for (i12 = 0; i12 < iH; i12++) {
                        kVar2 = (k) lVar.i(i12);
                        if (kVar2 == kVar3) {
                            sVar.getClass();
                            kVar2.d(rect3);
                            if (i8.d.F(i9, rect4, rect3)) {
                                if (i8.d.F(i9, rect4, rect2) || i8.d.d(i9, rect4, rect3, rect2)) {
                                    rect2.set(rect3);
                                    kVar = kVar2;
                                } else if (i8.d.d(i9, rect4, rect2, rect3)) {
                                    int iK2 = i8.d.K(i9, rect4, rect3);
                                    int iM2 = i8.d.M(i9, rect4, rect3);
                                    i13 = (iM2 * iM2) + (iK2 * 13 * iK2);
                                    iK = i8.d.K(i9, rect4, rect2);
                                    iM = i8.d.M(i9, rect4, rect2);
                                    if (i13 < (iM * iM) + (iK * 13 * iK)) {
                                        rect2.set(rect3);
                                        kVar = kVar2;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    i11 = 0;
                    iWidth = rect4.width() + 1;
                }
                rect2.offset(iWidth, i11);
                uVar.getClass();
                iH = lVar.h();
                rect3 = new Rect();
                kVar = null;
                while (i12 < iH) {
                    kVar2 = (k) lVar.i(i12);
                    if (kVar2 == kVar3) {
                        sVar.getClass();
                        kVar2.d(rect3);
                        if (i8.d.F(i9, rect4, rect3)) {
                            if (i8.d.F(i9, rect4, rect2)) {
                                rect2.set(rect3);
                                kVar = kVar2;
                            } else if (i8.d.d(i9, rect4, rect2, rect3)) {
                                int iK3 = i8.d.K(i9, rect4, rect3);
                                int iM3 = i8.d.M(i9, rect4, rect3);
                                i13 = (iM3 * iM3) + (iK3 * 13 * iK3);
                                iK = i8.d.K(i9, rect4, rect2);
                                iM = i8.d.M(i9, rect4, rect2);
                                if (i13 < (iM * iM) + (iK * 13 * iK)) {
                                    rect2.set(rect3);
                                    kVar = kVar2;
                                }
                            }
                        }
                    }
                }
            }
            rect2 = new Rect(rect4);
            if (i9 != 17) {
                if (i9 != 33) {
                    i14 = 0;
                    iHeight = rect4.height() + 1;
                } else if (i9 != 66) {
                    i11 = 0;
                    iWidth = -(rect4.width() + 1);
                } else {
                    if (i9 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    iHeight = -(rect4.height() + 1);
                    i14 = 0;
                }
                rect2.offset(i14, iHeight);
                uVar.getClass();
                iH = lVar.h();
                rect3 = new Rect();
                kVar = null;
                while (i12 < iH) {
                    kVar2 = (k) lVar.i(i12);
                    if (kVar2 == kVar3) {
                        sVar.getClass();
                        kVar2.d(rect3);
                        if (i8.d.F(i9, rect4, rect3)) {
                            if (i8.d.F(i9, rect4, rect2)) {
                                rect2.set(rect3);
                                kVar = kVar2;
                            } else if (i8.d.d(i9, rect4, rect2, rect3)) {
                                int iK4 = i8.d.K(i9, rect4, rect3);
                                int iM4 = i8.d.M(i9, rect4, rect3);
                                i13 = (iM4 * iM4) + (iK4 * 13 * iK4);
                                iK = i8.d.K(i9, rect4, rect2);
                                iM = i8.d.M(i9, rect4, rect2);
                                if (i13 < (iM * iM) + (iK * 13 * iK)) {
                                    rect2.set(rect3);
                                    kVar = kVar2;
                                }
                            }
                        }
                    }
                }
            } else {
                i11 = 0;
                iWidth = rect4.width() + 1;
            }
            rect2.offset(iWidth, i11);
            uVar.getClass();
            iH = lVar.h();
            rect3 = new Rect();
            kVar = null;
            while (i12 < iH) {
                kVar2 = (k) lVar.i(i12);
                if (kVar2 == kVar3) {
                    sVar.getClass();
                    kVar2.d(rect3);
                    if (i8.d.F(i9, rect4, rect3)) {
                        if (i8.d.F(i9, rect4, rect2)) {
                            rect2.set(rect3);
                            kVar = kVar2;
                        } else if (i8.d.d(i9, rect4, rect2, rect3)) {
                            int iK5 = i8.d.K(i9, rect4, rect3);
                            int iM5 = i8.d.M(i9, rect4, rect3);
                            i13 = (iM5 * iM5) + (iK5 * 13 * iK5);
                            iK = i8.d.K(i9, rect4, rect2);
                            iM = i8.d.M(i9, rect4, rect2);
                            if (i13 < (iM * iM) + (iK * 13 * iK)) {
                                rect2.set(rect3);
                                kVar = kVar2;
                            }
                        }
                    }
                }
            }
        }
        k kVar4 = kVar;
        if (kVar4 != null) {
            if (lVar.f6807s) {
                lVar.d();
            }
            int i20 = 0;
            while (true) {
                if (i20 >= lVar.f6810v) {
                    i10 = -1;
                    break;
                }
                if (lVar.f6809u[i20] == kVar4) {
                    i10 = i20;
                    break;
                }
                i20++;
            }
            iF = lVar.f(i10);
        }
        return p(iF);
    }

    public final k n(int i9) {
        if (i9 != -1) {
            return k(i9);
        }
        View view = this.f10959i;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
        k kVar = new k(accessibilityNodeInfoObtain);
        WeakHashMap weakHashMap = y0.f7923a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            kVar.f8467a.addChild(view, ((Integer) arrayList.get(i10)).intValue());
        }
        return kVar;
    }

    public abstract void o(int i9, k kVar);

    public final boolean p(int i9) {
        int i10;
        View view = this.f10959i;
        if ((!view.isFocused() && !view.requestFocus()) || (i10 = this.f10962l) == i9) {
            return false;
        }
        if (i10 != Integer.MIN_VALUE) {
            j(i10);
        }
        if (i9 == Integer.MIN_VALUE) {
            return false;
        }
        this.f10962l = i9;
        h5.c cVar = (h5.c) this;
        if (i9 == 1) {
            Chip chip = cVar.f4834q;
            chip.E = true;
            chip.refreshDrawableState();
        }
        q(i9, 8);
        return true;
    }

    public final void q(int i9, int i10) {
        View view;
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        if (i9 == Integer.MIN_VALUE || !this.f10958h.isEnabled() || (parent = (view = this.f10959i).getParent()) == null) {
            return;
        }
        if (i9 != -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i10);
            k kVarN = n(i9);
            accessibilityEventObtain.getText().add(kVarN.g());
            AccessibilityNodeInfo accessibilityNodeInfo = kVarN.f8467a;
            accessibilityEventObtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            accessibilityEventObtain.setScrollable(accessibilityNodeInfo.isScrollable());
            accessibilityEventObtain.setPassword(accessibilityNodeInfo.isPassword());
            accessibilityEventObtain.setEnabled(accessibilityNodeInfo.isEnabled());
            accessibilityEventObtain.setChecked(accessibilityNodeInfo.isChecked());
            if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            accessibilityEventObtain.setClassName(accessibilityNodeInfo.getClassName());
            o.a(accessibilityEventObtain, view, i9);
            accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain(i10);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
        }
        parent.requestSendAccessibilityEvent(view, accessibilityEventObtain);
    }
}
