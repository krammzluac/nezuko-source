package androidx.compose.ui.platform;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public class k1 extends ViewGroup {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1026s;

    public k1(Context context) {
        super(context);
        setClipChildren(false);
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final void a(s0.p pVar, View view, long j5) {
        v4.d.m(pVar, "canvas");
        v4.d.m(view, "view");
        Canvas canvas = s0.c.f8366a;
        super.drawChild(((s0.b) pVar).f8356a, view, j5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        v4.d.m(canvas, "canvas");
        int childCount = super.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            v4.d.k(childAt, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            if (((k2) childAt).z) {
                this.f1026s = true;
                try {
                    super.dispatchDraw(canvas);
                    return;
                } finally {
                    this.f1026s = false;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        if (this.f1026s) {
            return super.getChildCount();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        setMeasuredDimension(0, 0);
    }
}
