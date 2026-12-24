package g8;

import a8.p;
import a8.r;
import a8.u;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import r7.i;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f4701v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4702w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final r f4703x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ h f4704y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar, r rVar) {
        super(hVar);
        v4.d.m(rVar, "url");
        this.f4704y = hVar;
        this.f4703x = rVar;
        this.f4701v = -1L;
        this.f4702w = true;
    }

    @Override // g8.b, m8.t
    public final long C(m8.e eVar, long j5) throws ProtocolException {
        v4.d.m(eVar, "sink");
        if (j5 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j5).toString());
        }
        if (!(!this.f4696t)) {
            throw new IllegalStateException("closed".toString());
        }
        if (!this.f4702w) {
            return -1L;
        }
        long j9 = this.f4701v;
        h hVar = this.f4704y;
        if (j9 == 0 || j9 == -1) {
            if (j9 != -1) {
                hVar.f4716f.v();
            }
            try {
                this.f4701v = hVar.f4716f.D();
                String strV = hVar.f4716f.v();
                if (strV == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                String string = i.Z0(strV).toString();
                if (this.f4701v < 0 || (string.length() > 0 && !i.U0(string, ";", false))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f4701v + string + '\"');
                }
                if (this.f4701v == 0) {
                    this.f4702w = false;
                    hVar.f4713c = hVar.f4712b.a();
                    u uVar = hVar.f4714d;
                    v4.d.j(uVar);
                    p pVar = hVar.f4713c;
                    v4.d.j(pVar);
                    f8.e.b(uVar.B, this.f4703x, pVar);
                    a();
                }
                if (!this.f4702w) {
                    return -1L;
                }
            } catch (NumberFormatException e9) {
                throw new ProtocolException(e9.getMessage());
            }
        }
        long jC = super.C(eVar, Math.min(j5, this.f4701v));
        if (jC != -1) {
            this.f4701v -= jC;
            return jC;
        }
        hVar.f4715e.l();
        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
        a();
        throw protocolException;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4696t) {
            return;
        }
        if (this.f4702w && !b8.c.f(this, TimeUnit.MILLISECONDS)) {
            this.f4704y.f4715e.l();
            a();
        }
        this.f4696t = true;
    }
}
