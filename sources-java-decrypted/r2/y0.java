package r2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.nezukosamp.game.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap f7923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f7924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f7925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ThreadLocal f7926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f7927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c0 f7928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e0 f7929g;

    static {
        new AtomicInteger(1);
        f7923a = null;
        f7925c = false;
        f7927e = new int[]{R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        f7928f = new c0();
        f7929g = new e0();
    }

    public static i1 a(View view) {
        if (f7923a == null) {
            f7923a = new WeakHashMap();
        }
        i1 i1Var = (i1) f7923a.get(view);
        if (i1Var != null) {
            return i1Var;
        }
        i1 i1Var2 = new i1(view);
        f7923a.put(view, i1Var2);
        return i1Var2;
    }

    public static boolean b(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = x0.f7918d;
        x0 x0Var = (x0) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (x0Var == null) {
            x0Var = new x0();
            x0Var.f7919a = null;
            x0Var.f7920b = null;
            x0Var.f7921c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, x0Var);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = x0Var.f7919a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = x0.f7918d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (x0Var.f7919a == null) {
                            x0Var.f7919a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = x0.f7918d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                x0Var.f7919a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    x0Var.f7919a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        View viewA = x0Var.a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (x0Var.f7920b == null) {
                    x0Var.f7920b = new SparseArray();
                }
                x0Var.f7920b.put(keyCode, new WeakReference(viewA));
            }
        }
        return viewA != null;
    }

    public static View.AccessibilityDelegate c(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return s0.a(view);
        }
        if (f7925c) {
            return null;
        }
        if (f7924b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f7924b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f7925c = true;
                return null;
            }
        }
        Object obj = f7924b.get(view);
        if (obj instanceof View.AccessibilityDelegate) {
            return (View.AccessibilityDelegate) obj;
        }
        return null;
    }

    public static CharSequence d(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = r0.b(view);
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static ArrayList e(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static Rect f() {
        if (f7926d == null) {
            f7926d = new ThreadLocal();
        }
        Rect rect = (Rect) f7926d.get();
        if (rect == null) {
            rect = new Rect();
            f7926d.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static String[] g(View view) {
        return Build.VERSION.SDK_INT >= 31 ? u0.a(view) : (String[]) view.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static i2 h(View view) {
        return Build.VERSION.SDK_INT >= 23 ? o0.a(view) : n0.j(view);
    }

    public static void i(View view, int i9) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = d(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (k0.a(view) != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                k0.g(accessibilityEventObtain, i9);
                if (z) {
                    accessibilityEventObtain.getText().add(d(view));
                    if (h0.c(view) == 0) {
                        h0.s(view, 1);
                    }
                    for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                        if (h0.c((View) parent) == 4) {
                            h0.s(view, 2);
                            break;
                        }
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i9 != 32) {
                if (view.getParent() != null) {
                    try {
                        k0.e(view.getParent(), view, view, i9);
                        return;
                    } catch (AbstractMethodError e9) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e9);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            k0.g(accessibilityEventObtain2, i9);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(d(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static void j(View view, int i9) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i9);
            return;
        }
        Rect rectF = f();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectF.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z = !rectF.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z = false;
        }
        view.offsetLeftAndRight(i9);
        if (view.getVisibility() == 0) {
            s(view);
            Object parent2 = view.getParent();
            if (parent2 instanceof View) {
                s((View) parent2);
            }
        }
        if (z && rectF.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectF);
        }
    }

    public static void k(View view, int i9) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i9);
            return;
        }
        Rect rectF = f();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectF.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z = !rectF.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z = false;
        }
        view.offsetTopAndBottom(i9);
        if (view.getVisibility() == 0) {
            s(view);
            Object parent2 = view.getParent();
            if (parent2 instanceof View) {
                s((View) parent2);
            }
        }
        if (z && rectF.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectF);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static h l(View view, h hVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + hVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return u0.b(view, hVar);
        }
        z zVar = (z) view.getTag(R.id.tag_on_receive_content_listener);
        a0 a0Var = f7928f;
        if (zVar == null) {
            if (view instanceof a0) {
                a0Var = (a0) view;
            }
            return a0Var.a(hVar);
        }
        h hVarA = ((v2.v) zVar).a(view, hVar);
        if (hVarA == null) {
            return null;
        }
        if (view instanceof a0) {
            a0Var = (a0) view;
        }
        return a0Var.a(hVarA);
    }

    public static void m(View view, int i9) {
        ArrayList arrayListE = e(view);
        for (int i10 = 0; i10 < arrayListE.size(); i10++) {
            if (((s2.i) arrayListE.get(i10)).a() == i9) {
                arrayListE.remove(i10);
                return;
            }
        }
    }

    public static void n(View view, s2.i iVar, s2.w wVar) {
        c cVar;
        s2.i iVar2 = new s2.i(null, iVar.f8462b, null, wVar, iVar.f8463c);
        View.AccessibilityDelegate accessibilityDelegateC = c(view);
        if (accessibilityDelegateC == null) {
            cVar = null;
        } else {
            cVar = accessibilityDelegateC instanceof a ? ((a) accessibilityDelegateC).f7813a : new c(accessibilityDelegateC);
        }
        if (cVar == null) {
            cVar = new c();
        }
        p(view, cVar);
        m(view, iVar2.a());
        e(view).add(iVar2);
        i(view, 0);
    }

    public static void o(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i9) {
        if (Build.VERSION.SDK_INT >= 29) {
            s0.c(view, context, iArr, attributeSet, typedArray, i9, 0);
        }
    }

    public static void p(View view, c cVar) {
        if (cVar == null && (c(view) instanceof a)) {
            cVar = new c();
        }
        view.setAccessibilityDelegate(cVar == null ? null : cVar.f7831b);
    }

    public static void q(View view, CharSequence charSequence) {
        new d0(R.id.tag_accessibility_pane_title, 8, 28, 1 == true ? 1 : 0).b(view, charSequence);
        e0 e0Var = f7929g;
        if (charSequence == null) {
            e0Var.f7837s.remove(view);
            view.removeOnAttachStateChangeListener(e0Var);
            h0.o(view.getViewTreeObserver(), e0Var);
        } else {
            e0Var.f7837s.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(e0Var);
            if (k0.b(view)) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(e0Var);
            }
        }
    }

    public static void r(View view, ColorStateList colorStateList) {
        int i9 = Build.VERSION.SDK_INT;
        n0.q(view, colorStateList);
        if (i9 == 21) {
            Drawable background = view.getBackground();
            boolean z = (n0.g(view) == null && n0.h(view) == null) ? false : true;
            if (background == null || !z) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            h0.q(view, background);
        }
    }

    public static void s(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }
}
