package g1;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4527j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(b bVar, int i9) {
        super(bVar);
        this.f4527j = i9;
        if (i9 != 1) {
            v4.d.m(bVar, "alignmentLinesOwner");
        } else {
            v4.d.m(bVar, "alignmentLinesOwner");
            super(bVar);
        }
    }

    @Override // g1.a
    public final Map b(c1 c1Var) {
        switch (this.f4527j) {
            case 0:
                v4.d.m(c1Var, "<this>");
                return c1Var.U().c();
            default:
                v4.d.m(c1Var, "<this>");
                r0 r0Var = c1Var.I;
                v4.d.j(r0Var);
                return r0Var.U().c();
        }
    }

    @Override // g1.a
    public final int c(c1 c1Var, e1.a aVar) {
        switch (this.f4527j) {
            case 0:
                v4.d.m(aVar, "alignmentLine");
                return c1Var.P(aVar);
            default:
                v4.d.m(aVar, "alignmentLine");
                r0 r0Var = c1Var.I;
                v4.d.j(r0Var);
                return r0Var.P(aVar);
        }
    }
}
