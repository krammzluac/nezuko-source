package w0;

import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final r0 f9566s = new r0(2);

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        g gVar = (g) obj;
        int i9 = ((s0.y) obj2).f8413a;
        v4.d.m(gVar, "$this$set");
        s0.g gVar2 = gVar.f9507s;
        gVar2.getClass();
        gVar2.f8379a.setFillType(i9 == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
        gVar.c();
        return y6.l.f10897a;
    }
}
