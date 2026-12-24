package s7;

/* JADX INFO: loaded from: classes.dex */
public final class s extends j7.i implements i7.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final s f8660t = new s(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final s f8661u = new s(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8662s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(int i9) {
        super(1);
        this.f8662s = i9;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        switch (this.f8662s) {
            case 0:
                c7.h hVar = (c7.h) obj;
                if (hVar instanceof u) {
                    return (u) hVar;
                }
                return null;
            default:
                c7.h hVar2 = (c7.h) obj;
                if (hVar2 instanceof q0) {
                    return (q0) hVar2;
                }
                return null;
        }
    }
}
