package v5;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class g extends s5.f {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f9179v;

    public g(s5.k kVar, RectF rectF) {
        super(kVar);
        this.f9179v = rectF;
    }

    @Override // s5.f, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        h hVar = new h(this);
        hVar.invalidateSelf();
        return hVar;
    }

    public g(g gVar) {
        super(gVar);
        this.f9179v = gVar.f9179v;
    }
}
