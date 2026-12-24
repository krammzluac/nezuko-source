package h8;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class m extends d8.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f4946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f4947f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, a0 a0Var, p pVar) {
        super(str, true);
        this.f4946e = a0Var;
        this.f4947f = pVar;
    }

    @Override // d8.a
    public final long a() {
        try {
            this.f4947f.f4955t.f4971t.b(this.f4946e);
            return -1L;
        } catch (IOException e9) {
            i8.n nVar = i8.n.f5268a;
            i8.n nVar2 = i8.n.f5268a;
            String str = "Http2Connection.Listener failure for " + this.f4947f.f4955t.f4973v;
            nVar2.getClass();
            i8.n.i(str, 4, e9);
            try {
                this.f4946e.c(b.f4877u, e9);
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }
}
