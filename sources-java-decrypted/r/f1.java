package r;

import android.content.Context;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes.dex */
public final class f1 extends EdgeEffect {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f7568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f7569b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(Context context) {
        super(context);
        v4.d.m(context, "context");
        this.f7568a = s4.h.a(context).f9600s * 1;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i9) {
        this.f7569b = 0.0f;
        super.onAbsorb(i9);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f9) {
        this.f7569b = 0.0f;
        super.onPull(f9);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.f7569b = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f9, float f10) {
        this.f7569b = 0.0f;
        super.onPull(f9, f10);
    }
}
