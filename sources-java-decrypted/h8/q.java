package h8;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class q extends d8.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f4956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m8.e f4958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4959h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(String str, u uVar, int i9, m8.e eVar, int i10, boolean z) {
        super(str, true);
        this.f4956e = uVar;
        this.f4957f = i9;
        this.f4958g = eVar;
        this.f4959h = i10;
    }

    @Override // d8.a
    public final long a() {
        try {
            j6.d dVar = this.f4956e.D;
            m8.e eVar = this.f4958g;
            int i9 = this.f4959h;
            dVar.getClass();
            v4.d.m(eVar, "source");
            eVar.l(i9);
            this.f4956e.Q.q(this.f4957f, b.f4881y);
            synchronized (this.f4956e) {
                this.f4956e.S.remove(Integer.valueOf(this.f4957f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
