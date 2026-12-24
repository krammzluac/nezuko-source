package v5;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends s5.g {
    public static final /* synthetic */ int Q = 0;
    public g P;

    public i(g gVar) {
        super(gVar);
        this.P = gVar;
    }

    @Override // s5.g, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.P = new g(this.P);
        return this;
    }

    public final void s(float f9, float f10, float f11, float f12) {
        RectF rectF = this.P.f9179v;
        if (f9 == rectF.left && f10 == rectF.top && f11 == rectF.right && f12 == rectF.bottom) {
            return;
        }
        rectF.set(f9, f10, f11, f12);
        invalidateSelf();
    }
}
