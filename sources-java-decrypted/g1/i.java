package g1;

/* JADX INFO: loaded from: classes.dex */
public final class i implements q0.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f4506a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f4507b;

    @Override // q0.h
    public final boolean a() {
        Boolean bool = f4507b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // q0.h
    public final void b(boolean z) {
        f4507b = Boolean.valueOf(z);
    }
}
