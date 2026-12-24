package w0;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final m0 f9547s = new m0(2);

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        g gVar = (g) obj;
        float fFloatValue = ((Number) obj2).floatValue();
        v4.d.m(gVar, "$this$set");
        if (gVar.f9499k != fFloatValue) {
            gVar.f9499k = fFloatValue;
            gVar.f9504p = true;
            gVar.c();
        }
        return y6.l.f10897a;
    }
}
