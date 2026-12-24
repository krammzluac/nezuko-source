package g0;

/* JADX INFO: loaded from: classes.dex */
public final class l extends d {
    /* JADX WARN: Illegal instructions before constructor call */
    public l(n nVar, int i9) {
        int i10 = 0;
        if (i9 == 1) {
            v4.d.m(nVar, "node");
            o[] oVarArr = new o[8];
            while (i10 < 8) {
                oVarArr[i10] = new p(1);
                i10++;
            }
            super(nVar, oVarArr);
            return;
        }
        if (i9 == 2) {
            v4.d.m(nVar, "node");
            o[] oVarArr2 = new o[8];
            while (i10 < 8) {
                oVarArr2[i10] = new p(2);
                i10++;
            }
            super(nVar, oVarArr2);
            return;
        }
        v4.d.m(nVar, "node");
        o[] oVarArr3 = new o[8];
        for (int i11 = 0; i11 < 8; i11++) {
            oVarArr3[i11] = new p(0);
        }
        super(nVar, oVarArr3);
    }
}
