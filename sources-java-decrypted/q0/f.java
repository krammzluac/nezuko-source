package q0;

/* JADX INFO: loaded from: classes.dex */
public final class f extends j7.i implements i7.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final f f7344t = new f(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final f f7345u = new f(3);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final f f7346v = new f(4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final f f7347w = new f(5);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final f f7348x = new f(6);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f7349s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i9) {
        super(1);
        this.f7349s = i9;
    }

    public final Boolean a(q qVar) {
        switch (this.f7349s) {
            case 0:
                v4.d.m(qVar, "it");
                break;
            case 5:
                v4.d.m(qVar, "it");
                break;
            default:
                v4.d.m(qVar, "it");
                break;
        }
        return Boolean.valueOf(androidx.compose.ui.focus.a.y(qVar));
    }

    public final l b() {
        switch (this.f7349s) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return l.f7365b;
    }

    @Override // i7.c
    public final /* synthetic */ Object invoke(Object obj) {
        switch (this.f7349s) {
            case 0:
                return a((q) obj);
            case 1:
                int i9 = ((b) obj).f7338a;
                return b();
            case 2:
                int i10 = ((b) obj).f7338a;
                return b();
            case 3:
                int i11 = ((b) obj).f7338a;
                return b();
            case 4:
                int i12 = ((b) obj).f7338a;
                return b();
            case 5:
                return a((q) obj);
            default:
                return a((q) obj);
        }
    }
}
