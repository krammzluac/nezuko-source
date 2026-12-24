package l2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class i extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Drawable.ConstantState f6327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f6328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f6329d;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        int i9 = this.f6326a;
        Drawable.ConstantState constantState = this.f6327b;
        return i9 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        h hVar = new h(this, resources);
        h.e();
        return hVar;
    }
}
