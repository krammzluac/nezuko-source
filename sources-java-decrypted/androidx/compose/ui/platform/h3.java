package androidx.compose.ui.platform;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.nezukosamp.game.R;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f1017a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ce  */
    public static final c0.f0 a(a aVar, c0.g0 g0Var, j0.b bVar) {
        AndroidComposeView androidComposeView;
        c0.j0 j0Var;
        WrappedComposition wrappedComposition;
        v4.d.m(aVar, "<this>");
        if (m1.f1047a.compareAndSet(false, true)) {
            u7.c cVarB = s7.z.b(-1, null, 6);
            j7.v.o(j7.v.a((c7.j) s0.E.getValue()), null, 0, new l1(cVarB, null), 3);
            p.d0 d0Var = new p.d0(19, cVarB);
            synchronized (l0.o.f6211b) {
                l0.o.f6216g.add(d0Var);
            }
            l0.o.a();
        }
        if (aVar.getChildCount() > 0) {
            View childAt = aVar.getChildAt(0);
            if (childAt instanceof AndroidComposeView) {
                androidComposeView = (AndroidComposeView) childAt;
            }
            if (androidComposeView == null) {
                Context context = aVar.getContext();
                v4.d.l(context, "context");
                androidComposeView = new AndroidComposeView(context);
                aVar.addView(androidComposeView.getView(), f1017a);
            }
            if (Build.VERSION.SDK_INT >= 29 && (!g3.f990a.a(androidComposeView).isEmpty())) {
                androidComposeView.setTag(R.id.inspection_slot_table_set, Collections.newSetFromMap(new WeakHashMap()));
                try {
                    Field declaredField = q1.class.getDeclaredField("a");
                    declaredField.setAccessible(true);
                    declaredField.setBoolean(null, true);
                } catch (Exception unused) {
                    Log.w("Wrapper", "Could not access isDebugInspectorInfoEnabled. Please set explicitly.");
                }
            }
            g1.s1 s1Var = new g1.s1(androidComposeView.getRoot());
            Object obj = c0.k0.f2528a;
            j0Var = new c0.j0(g0Var, s1Var);
            Object tag = androidComposeView.getView().getTag(R.id.wrapped_composition_tag);
            wrappedComposition = tag instanceof WrappedComposition ? (WrappedComposition) tag : null;
            if (wrappedComposition == null) {
                wrappedComposition = new WrappedComposition(androidComposeView, j0Var);
                androidComposeView.getView().setTag(R.id.wrapped_composition_tag, wrappedComposition);
            }
            wrappedComposition.e(bVar);
            return wrappedComposition;
        }
        aVar.removeAllViews();
        androidComposeView = null;
        if (androidComposeView == null) {
            Context context2 = aVar.getContext();
            v4.d.l(context2, "context");
            androidComposeView = new AndroidComposeView(context2);
            aVar.addView(androidComposeView.getView(), f1017a);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            androidComposeView.setTag(R.id.inspection_slot_table_set, Collections.newSetFromMap(new WeakHashMap()));
            Field declaredField2 = q1.class.getDeclaredField("a");
            declaredField2.setAccessible(true);
            declaredField2.setBoolean(null, true);
        }
        g1.s1 s1Var2 = new g1.s1(androidComposeView.getRoot());
        Object obj2 = c0.k0.f2528a;
        j0Var = new c0.j0(g0Var, s1Var2);
        Object tag2 = androidComposeView.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof WrappedComposition) {
        }
        if (wrappedComposition == null) {
            wrappedComposition = new WrappedComposition(androidComposeView, j0Var);
            androidComposeView.getView().setTag(R.id.wrapped_composition_tag, wrappedComposition);
        }
        wrappedComposition.e(bVar);
        return wrappedComposition;
    }
}
