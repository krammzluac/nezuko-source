package r2;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.google.android.gms.internal.measurement.r4;
import com.nezukosamp.game.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q1 extends t1 {
    public static void e(View view) {
        c5.e eVarJ = j(view);
        if (eVarJ != null) {
            eVarJ.f2727b.setTranslationY(0.0f);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                e(viewGroup.getChildAt(i9));
            }
        }
    }

    public static void f(View view, WindowInsets windowInsets, boolean z) {
        c5.e eVarJ = j(view);
        if (eVarJ != null) {
            eVarJ.f2726a = windowInsets;
            if (!z) {
                View view2 = eVarJ.f2727b;
                int[] iArr = eVarJ.f2730e;
                view2.getLocationOnScreen(iArr);
                z = true;
                eVarJ.f2728c = iArr[1];
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                f(viewGroup.getChildAt(i9), windowInsets, z);
            }
        }
    }

    public static void g(View view, i2 i2Var, List list) {
        c5.e eVarJ = j(view);
        if (eVarJ != null) {
            eVarJ.a(i2Var, list);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
                g(viewGroup.getChildAt(i9), i2Var, list);
            }
        }
    }

    public static void h(View view, r4 r4Var) {
        c5.e eVarJ = j(view);
        if (eVarJ != null) {
            View view2 = eVarJ.f2727b;
            int[] iArr = eVarJ.f2730e;
            view2.getLocationOnScreen(iArr);
            int i9 = eVarJ.f2728c - iArr[1];
            eVarJ.f2729d = i9;
            view2.setTranslationY(i9);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                h(viewGroup.getChildAt(i10), r4Var);
            }
        }
    }

    public static WindowInsets i(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static c5.e j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof p1) {
            return ((p1) tag).f7883a;
        }
        return null;
    }
}
