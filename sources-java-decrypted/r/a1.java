package r;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends j7.i implements i7.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a1 f7496t = new a1(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a1 f7497u = new a1(1);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a1 f7498v = new a1(2);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7499s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a1(int i9) {
        super(0);
        this.f7499s = i9;
    }

    @Override // i7.a
    public final Object invoke() {
        switch (this.f7499s) {
            case 0:
                return null;
            case 1:
                return o0.f7681a;
            default:
                return new z1();
        }
    }
}
