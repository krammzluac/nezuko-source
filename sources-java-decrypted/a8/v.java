package a8;

/* JADX INFO: loaded from: classes.dex */
public enum v {
    HTTP_1_0(0),
    HTTP_1_1(1),
    SPDY_3(2),
    HTTP_2(3),
    H2_PRIOR_KNOWLEDGE(4),
    QUIC(5);


    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f495s;

    v(int i9) {
        this.f495s = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f495s;
    }
}
