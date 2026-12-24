package c7;

/* JADX INFO: loaded from: classes.dex */
public final class c extends j7.i implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final c f2737t = new c(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final c f2738u = new c(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f2739s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i9) {
        super(2);
        this.f2739s = i9;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        d dVar;
        switch (this.f2739s) {
            case 0:
                String str = (String) obj;
                h hVar = (h) obj2;
                v4.d.m(str, "acc");
                v4.d.m(hVar, "element");
                if (str.length() == 0) {
                    return hVar.toString();
                }
                return str + ", " + hVar;
            default:
                j jVar = (j) obj;
                h hVar2 = (h) obj2;
                v4.d.m(jVar, "acc");
                v4.d.m(hVar2, "element");
                j jVarQ = jVar.q(hVar2.getKey());
                k kVar = k.f2744s;
                if (jVarQ == kVar) {
                    return hVar2;
                }
                f fVar = f.f2742s;
                g gVar = (g) jVarQ.f(fVar);
                if (gVar == null) {
                    dVar = new d(hVar2, jVarQ);
                } else {
                    j jVarQ2 = jVarQ.q(fVar);
                    if (jVarQ2 == kVar) {
                        return new d(gVar, hVar2);
                    }
                    dVar = new d(gVar, new d(hVar2, jVarQ2));
                }
                return dVar;
        }
    }
}
