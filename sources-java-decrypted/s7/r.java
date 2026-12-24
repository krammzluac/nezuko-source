package s7;

/* JADX INFO: loaded from: classes.dex */
public final class r extends j7.i implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final r f8656t = new r(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final r f8657u = new r(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8658s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(int i9) {
        super(2);
        this.f8658s = i9;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f8658s) {
            case 0:
                return ((c7.j) obj).H((c7.h) obj2);
            default:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
        }
    }
}
