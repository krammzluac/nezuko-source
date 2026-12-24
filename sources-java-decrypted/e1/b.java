package e1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b extends j7.g implements i7.e {
    public static final b A = new b(2, l7.a.class, "min", "min(II)I", 1);

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(Math.min(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
