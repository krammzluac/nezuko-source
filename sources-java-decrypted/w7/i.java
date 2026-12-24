package w7;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends g {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final v7.e f10467v;

    public i(int i9, c7.j jVar, u7.a aVar, v7.e eVar) {
        super(jVar, i9, aVar);
        this.f10467v = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    @Override // v7.e
    public final Object c(v7.f fVar, c7.e eVar) {
        Object objH;
        d7.a aVar = d7.a.f4017s;
        y6.l lVar = y6.l.f10897a;
        if (this.f10462t == -3) {
            c7.j context = eVar.getContext();
            c7.j jVarH = context.H(this.f10461s);
            if (v4.d.c(jVarH, context)) {
                objH = g(fVar, eVar);
                if (objH != aVar) {
                    return lVar;
                }
            } else {
                c7.f fVar2 = c7.f.f2742s;
                if (v4.d.c(jVarH.f(fVar2), context.f(fVar2))) {
                    c7.j context2 = eVar.getContext();
                    if (!(fVar instanceof x) && !(fVar instanceof s)) {
                        fVar = new v7.c(fVar, context2);
                    }
                    objH = v4.d.x0(jVarH, fVar, x7.a.d(jVarH), new h(this, null), eVar);
                    if (objH != aVar) {
                        objH = lVar;
                    }
                    if (objH != aVar) {
                        return lVar;
                    }
                } else {
                    objH = j7.v.h(new e(null, fVar, this), eVar);
                    if (objH != aVar) {
                        objH = lVar;
                    }
                    if (objH != aVar) {
                        return lVar;
                    }
                }
            }
        } else {
            objH = j7.v.h(new e(null, fVar, this), eVar);
            if (objH != aVar) {
                objH = lVar;
            }
            if (objH != aVar) {
                return lVar;
            }
        }
        return objH;
    }

    public abstract Object g(v7.f fVar, c7.e eVar);

    @Override // w7.g
    public final String toString() {
        return this.f10467v + " -> " + super.toString();
    }
}
