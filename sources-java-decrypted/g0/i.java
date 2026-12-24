package g0;

/* JADX INFO: loaded from: classes.dex */
public final class i extends f {
    /* JADX WARN: Illegal instructions before constructor call */
    public i(int i9, e eVar) {
        int i10 = 0;
        if (i9 != 1) {
            v4.d.m(eVar, "builder");
            o[] oVarArr = new o[8];
            while (i10 < 8) {
                oVarArr[i10] = new p(1);
                i10++;
            }
            super(eVar, oVarArr);
            return;
        }
        v4.d.m(eVar, "builder");
        o[] oVarArr2 = new o[8];
        while (i10 < 8) {
            oVarArr2[i10] = new p(2);
            i10++;
        }
        super(eVar, oVarArr2);
    }
}
