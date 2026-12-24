package j;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class j2 implements View.OnTouchListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ k2 f5377s;

    public j2(k2 k2Var) {
        this.f5377s = k2Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        e0 e0Var;
        int action = motionEvent.getAction();
        int x8 = (int) motionEvent.getX();
        int y8 = (int) motionEvent.getY();
        k2 k2Var = this.f5377s;
        if (action == 0 && (e0Var = k2Var.R) != null && e0Var.isShowing() && x8 >= 0 && x8 < k2Var.R.getWidth() && y8 >= 0 && y8 < k2Var.R.getHeight()) {
            k2Var.N.postDelayed(k2Var.J, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        k2Var.N.removeCallbacks(k2Var.J);
        return false;
    }
}
