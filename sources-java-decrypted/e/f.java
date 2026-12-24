package e;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Drawable.Callback {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4054s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Object f4055t;

    public f() {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.f4054s) {
            case 0:
                break;
            default:
                ((z3.f) this.f4055t).invalidateSelf();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
        switch (this.f4054s) {
            case 0:
                Drawable.Callback callback = (Drawable.Callback) this.f4055t;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j5);
                }
                break;
            default:
                ((z3.f) this.f4055t).scheduleSelf(runnable, j5);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.f4054s) {
            case 0:
                Drawable.Callback callback = (Drawable.Callback) this.f4055t;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                }
                break;
            default:
                ((z3.f) this.f4055t).unscheduleSelf(runnable);
                break;
        }
    }

    public f(z3.f fVar) {
        this.f4055t = fVar;
    }
}
