package r;

/* JADX INFO: loaded from: classes.dex */
public final class g2 extends j7.i implements i7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7583s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ j2 f7584t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g2(j2 j2Var, int i9) {
        super(0);
        this.f7583s = i9;
        this.f7584t = j2Var;
    }

    public final Boolean a() {
        int i9 = this.f7583s;
        j2 j2Var = this.f7584t;
        switch (i9) {
            case 2:
                return Boolean.valueOf(j2Var.f() > 0);
            default:
                return Boolean.valueOf(j2Var.f() < ((Number) j2Var.f7630d.getValue()).intValue());
        }
    }

    @Override // i7.a
    public final Object invoke() {
        j2 j2Var = this.f7584t;
        int i9 = this.f7583s;
        switch (i9) {
            case 0:
                switch (i9) {
                    case 0:
                        return Float.valueOf(j2Var.f());
                    default:
                        return Float.valueOf(((Number) j2Var.f7630d.getValue()).intValue());
                }
            case 1:
                switch (i9) {
                    case 0:
                        return Float.valueOf(j2Var.f());
                    default:
                        return Float.valueOf(((Number) j2Var.f7630d.getValue()).intValue());
                }
            case 2:
                return a();
            default:
                return a();
        }
    }
}
