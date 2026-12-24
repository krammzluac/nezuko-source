package q5;

import android.graphics.drawable.Drawable;
import s5.g;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f7448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7449b;

    public a(a aVar) {
        this.f7448a = (g) aVar.f7448a.f8527s.newDrawable();
        this.f7449b = aVar.f7449b;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new b(new a(this));
    }
}
