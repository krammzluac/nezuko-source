package e;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import o.l;

/* JADX INFO: loaded from: classes.dex */
public final class b extends i {
    public static final /* synthetic */ int K = 0;
    public o.e I;
    public l J;

    public b(b bVar, e eVar, Resources resources) {
        l lVar;
        super(bVar, eVar, resources);
        if (bVar != null) {
            this.H = bVar.H;
        } else {
            this.H = new int[this.f4062g.length][];
        }
        if (bVar != null) {
            this.I = bVar.I;
            lVar = bVar.J;
        } else {
            this.I = new o.e();
            lVar = new l();
        }
        this.J = lVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new e(this, null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new e(this, resources);
    }
}
