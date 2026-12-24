package e1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c extends j7.g implements i7.e {
    public static final c A = new c(2, l7.a.class, "max", "max(II)I", 1);

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(Math.max(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
