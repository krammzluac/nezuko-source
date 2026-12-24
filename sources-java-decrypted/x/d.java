package x;

import k1.x;

/* JADX INFO: loaded from: classes.dex */
public final class d extends j7.i implements i7.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final d f10509t = new d(1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f10510s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i9) {
        super(1);
        this.f10510s = i9;
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        switch (this.f10510s) {
            case 0:
                return Long.valueOf(((Number) obj).longValue());
            default:
                v4.d.m((x) obj, "it");
                return y6.l.f10897a;
        }
    }
}
