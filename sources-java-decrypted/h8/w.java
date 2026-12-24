package h8;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class w implements m8.t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4985s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4986t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4987u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4988v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4989w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final m8.g f4990x;

    public w(m8.g gVar) {
        this.f4990x = gVar;
    }

    @Override // m8.t
    public final long C(m8.e eVar, long j5) throws IOException {
        int i9;
        int iR;
        v4.d.m(eVar, "sink");
        do {
            int i10 = this.f4988v;
            m8.g gVar = this.f4990x;
            if (i10 != 0) {
                long jC = gVar.C(eVar, Math.min(j5, i10));
                if (jC == -1) {
                    return -1L;
                }
                this.f4988v -= (int) jC;
                return jC;
            }
            gVar.l(this.f4989w);
            this.f4989w = 0;
            if ((this.f4986t & 4) != 0) {
                return -1L;
            }
            i9 = this.f4987u;
            int iQ = b8.c.q(gVar);
            this.f4988v = iQ;
            this.f4985s = iQ;
            int iF = gVar.F() & 255;
            this.f4986t = gVar.F() & 255;
            Logger logger = x.f4991w;
            if (logger.isLoggable(Level.FINE)) {
                m8.h hVar = g.f4927a;
                logger.fine(g.a(true, this.f4987u, this.f4985s, iF, this.f4986t));
            }
            iR = gVar.r() & Integer.MAX_VALUE;
            this.f4987u = iR;
            if (iF != 9) {
                throw new IOException(iF + " != TYPE_CONTINUATION");
            }
        } while (iR == i9);
        throw new IOException("TYPE_CONTINUATION streamId changed");
    }

    @Override // m8.t
    public final m8.v c() {
        return this.f4990x.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
