package v;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a implements e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View f9058s;

    public a(View view) {
        v4.d.m(view, "view");
        this.f9058s = view;
    }

    @Override // v.e
    public final Object d(e1.l lVar, i7.a aVar, c7.e eVar) {
        long jX = lVar.x(r0.c.f7783b);
        r0.d dVar = (r0.d) aVar.invoke();
        y6.l lVar2 = y6.l.f10897a;
        if (dVar != null) {
            r0.d dVarF = dVar.f(jX);
            this.f9058s.requestRectangleOnScreen(new Rect((int) dVarF.f7789a, (int) dVarF.f7790b, (int) dVarF.f7791c, (int) dVarF.f7792d), false);
        }
        return lVar2;
    }
}
