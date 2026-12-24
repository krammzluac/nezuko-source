package e1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r extends g1.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f4144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i7.e f4145b;

    public r(s sVar, i7.e eVar, String str) {
        this.f4144a = sVar;
        this.f4145b = eVar;
        v4.d.m(str, "error");
    }

    @Override // e1.v
    public final w a(y yVar, List list, long j5) {
        v4.d.m(yVar, "$this$measure");
        s sVar = this.f4144a;
        p pVar = sVar.f4152g;
        w1.i layoutDirection = yVar.getLayoutDirection();
        pVar.getClass();
        v4.d.m(layoutDirection, "<set-?>");
        pVar.f4132s = layoutDirection;
        float density = yVar.getDensity();
        p pVar2 = sVar.f4152g;
        pVar2.f4133t = density;
        pVar2.f4134u = yVar.k();
        sVar.f4149d = 0;
        return new q((w) this.f4145b.invoke(pVar2, new w1.a(j5)), sVar, sVar.f4149d);
    }
}
