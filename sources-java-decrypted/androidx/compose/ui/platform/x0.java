package androidx.compose.ui.platform;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends ViewGroup {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final HashMap f1136s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final HashMap f1137t;

    public x0(Context context) {
        super(context);
        setClipChildren(false);
        this.f1136s = new HashMap();
        this.f1137t = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<Object, g1.i0> getHolderToLayoutNode() {
        return this.f1136s;
    }

    public final HashMap<g1.i0, Object> getLayoutNodeToHolder() {
        return this.f1137t;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        v4.d.m(view, "child");
        v4.d.m(view2, "target");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        Set setKeySet = this.f1136s.keySet();
        v4.d.l(setKeySet, "holderToLayoutNode.keys");
        Iterator it = setKeySet.iterator();
        if (it.hasNext()) {
            a2.a.v(it.next());
            throw null;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        if (View.MeasureSpec.getMode(i9) != 1073741824) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i9), View.MeasureSpec.getSize(i10));
        Set setKeySet = this.f1136s.keySet();
        v4.d.l(setKeySet, "holderToLayoutNode.keys");
        Iterator it = setKeySet.iterator();
        if (it.hasNext()) {
            a2.a.v(it.next());
            throw null;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            g1.i0 i0Var = (g1.i0) this.f1136s.get(childAt);
            if (childAt.isLayoutRequested() && i0Var != null) {
                i0Var.H(false);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
