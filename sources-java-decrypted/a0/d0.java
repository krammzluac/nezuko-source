package a0;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends RippleDrawable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static Method f38w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static boolean f39x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f40s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public s0.r f41t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Integer f42u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f43v;

    public d0(boolean z) {
        super(ColorStateList.valueOf(-16777216), null, z ? new ColorDrawable(-1) : null);
        this.f40s = z;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f40s) {
            this.f43v = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        v4.d.l(dirtyBounds, "super.getDirtyBounds()");
        this.f43v = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f43v;
    }
}
