package y3;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import j.n3;
import java.util.HashMap;
import java.util.WeakHashMap;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public final class f extends r {
    public static final String[] P = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final n3 Q;
    public static final n3 R;
    public static final n3 S;
    public static final n3 T;
    public static final n3 U;

    static {
        new b(PointF.class, "boundsOrigin").f10746a = new Rect();
        Q = new n3(PointF.class, "topLeft", 1);
        R = new n3(PointF.class, "bottomRight", 2);
        S = new n3(PointF.class, "bottomRight", 3);
        T = new n3(PointF.class, "topLeft", 4);
        U = new n3(PointF.class, "position", 5);
    }

    public static void I(y yVar) {
        View view = yVar.f10815b;
        WeakHashMap weakHashMap = y0.f7923a;
        if (!r2.k0.c(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = yVar.f10814a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", yVar.f10815b.getParent());
    }

    @Override // y3.r
    public final void e(y yVar) {
        I(yVar);
    }

    @Override // y3.r
    public final void h(y yVar) {
        I(yVar);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0126  */
    @Override // y3.r
    public final Animator l(ViewGroup viewGroup, y yVar, y yVar2) {
        int i9;
        f fVar;
        Path pathP;
        n3 n3Var;
        Animator animatorOfObject;
        if (yVar == null || yVar2 == null) {
            return null;
        }
        HashMap map = yVar.f10814a;
        HashMap map2 = yVar2.f10814a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i10 = rect.left;
        int i11 = rect2.left;
        int i12 = rect.top;
        int i13 = rect2.top;
        int i14 = rect.right;
        int i15 = rect2.right;
        int i16 = rect.bottom;
        int i17 = rect2.bottom;
        int i18 = i14 - i10;
        int i19 = i16 - i12;
        int i20 = i15 - i11;
        int i21 = i17 - i13;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i18 == 0 || i19 == 0) && (i20 == 0 || i21 == 0)) {
            i9 = 0;
        } else {
            i9 = (i10 == i11 && i12 == i13) ? 0 : 1;
            if (i14 != i15 || i16 != i17) {
                i9++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i9++;
        }
        int i22 = i9;
        if (i22 <= 0) {
            return null;
        }
        View view = yVar2.f10815b;
        a0.a(view, i10, i12, i14, i16);
        if (i22 == 2) {
            if (i18 == i20 && i19 == i21) {
                fVar = this;
                fVar.L.getClass();
                pathP = v1.s.p(i10, i12, i11, i13);
                n3Var = U;
            } else {
                fVar = this;
                e eVar = new e();
                eVar.f10756e = view;
                fVar.L.getClass();
                ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(eVar, Q, (TypeConverter) null, v1.s.p(i10, i12, i11, i13));
                fVar.L.getClass();
                ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(eVar, R, (TypeConverter) null, v1.s.p(i14, i16, i15, i17));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfObject, objectAnimatorOfObject2);
                animatorSet.addListener(new c(eVar));
                animatorOfObject = animatorSet;
            }
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                i8.l.H(viewGroup4, true);
                fVar.a(new d(viewGroup4));
            }
            return animatorOfObject;
        }
        fVar = this;
        if (i10 == i11 && i12 == i13) {
            fVar.L.getClass();
            pathP = v1.s.p(i14, i16, i15, i17);
            n3Var = S;
        } else {
            fVar.L.getClass();
            pathP = v1.s.p(i10, i12, i11, i13);
            n3Var = T;
        }
        animatorOfObject = ObjectAnimator.ofObject(view, n3Var, (TypeConverter) null, pathP);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup5 = (ViewGroup) view.getParent();
            i8.l.H(viewGroup5, true);
            fVar.a(new d(viewGroup5));
        }
        return animatorOfObject;
    }

    @Override // y3.r
    public final String[] q() {
        return P;
    }
}
