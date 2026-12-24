package z3;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k2.f[] f11040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f11041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11043d;

    public m() {
        this.f11040a = null;
        this.f11042c = 0;
    }

    public k2.f[] getPathData() {
        return this.f11040a;
    }

    public String getPathName() {
        return this.f11041b;
    }

    public void setPathData(k2.f[] fVarArr) {
        if (!a6.b.f(this.f11040a, fVarArr)) {
            this.f11040a = a6.b.o(fVarArr);
            return;
        }
        k2.f[] fVarArr2 = this.f11040a;
        for (int i9 = 0; i9 < fVarArr.length; i9++) {
            fVarArr2[i9].f5903a = fVarArr[i9].f5903a;
            int i10 = 0;
            while (true) {
                float[] fArr = fVarArr[i9].f5904b;
                if (i10 < fArr.length) {
                    fVarArr2[i9].f5904b[i10] = fArr[i10];
                    i10++;
                }
            }
        }
    }

    public m(m mVar) {
        this.f11040a = null;
        this.f11042c = 0;
        this.f11041b = mVar.f11041b;
        this.f11043d = mVar.f11043d;
        this.f11040a = a6.b.o(mVar.f11040a);
    }
}
