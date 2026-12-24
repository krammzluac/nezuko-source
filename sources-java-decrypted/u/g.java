package u;

/* JADX INFO: loaded from: classes.dex */
public final class g extends j7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final g f8859s = new g(2);

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        w1.i iVar = (w1.i) obj2;
        v4.d.m(iVar, "layoutDirection");
        return Integer.valueOf(i8.d.X((1 + (iVar != w1.i.f9613s ? (-1.0f) * (-1) : -1.0f)) * (iIntValue / 2.0f)));
    }
}
