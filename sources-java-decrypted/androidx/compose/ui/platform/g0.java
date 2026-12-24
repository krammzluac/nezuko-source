package androidx.compose.ui.platform;

import android.os.Build;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ c2 f988s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ h0 f989t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(h0 h0Var, c2 c2Var) {
        super(0);
        this.f988s = c2Var;
        this.f989t = h0Var;
    }

    @Override // i7.a
    public final Object invoke() {
        c2 c2Var = this.f988s;
        i1.d dVar = c2Var.f939w;
        i1.d dVar2 = c2Var.f940x;
        Float f9 = c2Var.f937u;
        Float f10 = c2Var.f938v;
        float fFloatValue = (dVar == null || f9 == null) ? 0.0f : ((Number) dVar.f5150a.invoke()).floatValue() - f9.floatValue();
        float fFloatValue2 = (dVar2 == null || f10 == null) ? 0.0f : ((Number) dVar2.f5150a.invoke()).floatValue() - f10.floatValue();
        if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
            int i9 = c2Var.f935s;
            h0 h0Var = this.f989t;
            int iX = h0Var.x(i9);
            h0.A(h0Var, iX, 2048, 1, 8);
            AccessibilityEvent accessibilityEventM = h0Var.m(iX, 4096);
            if (dVar != null) {
                accessibilityEventM.setScrollX((int) ((Number) dVar.f5150a.invoke()).floatValue());
                accessibilityEventM.setMaxScrollX((int) ((Number) dVar.f5151b.invoke()).floatValue());
            }
            if (dVar2 != null) {
                accessibilityEventM.setScrollY((int) ((Number) dVar2.f5150a.invoke()).floatValue());
                accessibilityEventM.setMaxScrollY((int) ((Number) dVar2.f5151b.invoke()).floatValue());
            }
            if (Build.VERSION.SDK_INT >= 28) {
                y.a(accessibilityEventM, (int) fFloatValue, (int) fFloatValue2);
            }
            h0Var.y(accessibilityEventM);
        }
        if (dVar != null) {
            c2Var.f937u = (Float) dVar.f5150a.invoke();
        }
        if (dVar2 != null) {
            c2Var.f938v = (Float) dVar2.f5150a.invoke();
        }
        return y6.l.f10897a;
    }
}
