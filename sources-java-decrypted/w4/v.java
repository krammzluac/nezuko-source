package w4;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f10226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f10228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f10229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f10230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f10231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Long f10232j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f10233k;

    public v(String str, String str2, long j5) {
        this(str, str2, 0L, 0L, 0L, j5, 0L, null, null, null, null);
    }

    public final v a(Long l9, Long l10, Boolean bool) {
        return new v(this.f10223a, this.f10224b, this.f10225c, this.f10226d, this.f10227e, this.f10228f, this.f10229g, this.f10230h, l9, l10, (bool == null || bool.booleanValue()) ? bool : null);
    }

    public v(String str, String str2, long j5, long j9, long j10, long j11, long j12, Long l9, Long l10, Long l11, Boolean bool) {
        q4.a.r(str);
        q4.a.r(str2);
        q4.a.o(j5 >= 0);
        q4.a.o(j9 >= 0);
        q4.a.o(j10 >= 0);
        q4.a.o(j12 >= 0);
        this.f10223a = str;
        this.f10224b = str2;
        this.f10225c = j5;
        this.f10226d = j9;
        this.f10227e = j10;
        this.f10228f = j11;
        this.f10229g = j12;
        this.f10230h = l9;
        this.f10231i = l10;
        this.f10232j = l11;
        this.f10233k = bool;
    }
}
