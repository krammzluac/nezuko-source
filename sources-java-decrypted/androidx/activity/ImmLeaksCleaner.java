package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
final class ImmLeaksCleaner implements androidx.lifecycle.t {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f527t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Field f528u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static Field f529v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static Field f530w;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Activity f531s;

    @Override // androidx.lifecycle.t
    public final void f(androidx.lifecycle.v vVar, androidx.lifecycle.n nVar) {
        if (nVar != androidx.lifecycle.n.ON_DESTROY) {
            return;
        }
        if (f527t == 0) {
            try {
                f527t = 2;
                Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                f529v = declaredField;
                declaredField.setAccessible(true);
                Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                f530w = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                f528u = declaredField3;
                declaredField3.setAccessible(true);
                f527t = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f527t == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f531s.getSystemService("input_method");
            try {
                Object obj = f528u.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f529v.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                f530w.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused2) {
                            }
                        } catch (ClassCastException unused3) {
                        } catch (IllegalAccessException unused4) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused5) {
            }
        }
    }
}
