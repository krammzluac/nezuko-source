package r;

import s.y2;

/* JADX INFO: loaded from: classes.dex */
public final class n extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ float f7671s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f7672t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f7673u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(y2 y2Var, float f9, i7.c cVar) {
        super(1);
        this.f7672t = y2Var;
        this.f7671s = f9;
        this.f7673u = cVar;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        long jRound;
        long jLongValue = ((Number) obj).longValue();
        y2 y2Var = (y2) this.f7672t;
        if (y2Var.f8338a == Long.MIN_VALUE) {
            y2Var.f8338a = jLongValue;
        }
        float f9 = y2Var.f8341d;
        q.n nVar = new q.n(f9);
        float f10 = this.f7671s;
        if (f10 == 0.0f) {
            jRound = y2.f8337f.d(new q.n(f9), y2.f8336e, y2Var.f8339b);
        } else {
            double d9 = (jLongValue - y2Var.f8338a) / f10;
            if (Double.isNaN(d9)) {
                throw new IllegalArgumentException("Cannot round NaN value.");
            }
            jRound = Math.round(d9);
        }
        q.m1 m1Var = y2.f8337f;
        q.n nVar2 = y2.f8336e;
        float f11 = ((q.n) m1Var.b(jRound, nVar, nVar2, y2Var.f8339b)).f7252a;
        y2Var.f8339b = (q.n) m1Var.c(jRound, nVar, nVar2, y2Var.f8339b);
        y2Var.f8338a = jLongValue;
        float f12 = y2Var.f8341d - f11;
        y2Var.f8341d = f11;
        ((i7.c) this.f7673u).invoke(Float.valueOf(f12));
        return y6.l.f10897a;
    }
}
