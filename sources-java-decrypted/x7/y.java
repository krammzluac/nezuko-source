package x7;

/* JADX INFO: loaded from: classes.dex */
public final class y extends j7.i implements i7.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final y f10680t = new y(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final y f10681u = new y(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final y f10682v = new y(2);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10683s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(int i9) {
        super(2);
        this.f10683s = i9;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10683s) {
            case 0:
                return obj;
            case 1:
                a2.a.v(obj);
                return null;
            default:
                return (a0) obj;
        }
    }
}
