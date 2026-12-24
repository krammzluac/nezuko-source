package i5;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Dialog f5229s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f5230t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f5231u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f5232v;

    public a(Dialog dialog, Rect rect) {
        this.f5229s = dialog;
        this.f5230t = rect.left;
        this.f5231u = rect.top;
        this.f5232v = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = viewFindViewById.getLeft() + this.f5230t;
        int width = viewFindViewById.getWidth() + left;
        int top = viewFindViewById.getTop() + this.f5231u;
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i9 = this.f5232v;
            motionEventObtain.setLocation((-i9) - 1, (-i9) - 1);
        }
        view.performClick();
        return this.f5229s.onTouchEvent(motionEventObtain);
    }
}
