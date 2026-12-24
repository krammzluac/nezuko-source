package e8;

import h8.a0;
import h8.u;
import j7.v;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class h extends m8.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4251k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f4252l;

    public h(int i9, Object obj) {
        this.f4251k = i9;
        this.f4252l = obj;
    }

    @Override // m8.d
    public final InterruptedIOException j(IOException iOException) {
        switch (this.f4251k) {
            case 1:
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            case 2:
                SocketTimeoutException socketTimeoutException2 = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException2.initCause(iOException);
                }
                return socketTimeoutException2;
            default:
                return super.j(iOException);
        }
    }

    @Override // m8.d
    public final void k() {
        Level level;
        StringBuilder sb;
        Logger logger;
        Throwable th;
        switch (this.f4251k) {
            case 0:
                ((i) this.f4252l).d();
                return;
            case 1:
                ((a0) this.f4252l).e(h8.b.f4881y);
                u uVar = ((a0) this.f4252l).f4875n;
                synchronized (uVar) {
                    long j5 = uVar.H;
                    long j9 = uVar.G;
                    if (j5 < j9) {
                        return;
                    }
                    uVar.G = j9 + 1;
                    uVar.I = System.nanoTime() + ((long) 1000000000);
                    uVar.A.c(new d8.b(a2.a.q(new StringBuilder(), uVar.f4973v, " ping"), uVar), 0L);
                    return;
                }
            default:
                Object obj = this.f4252l;
                try {
                    ((Socket) obj).close();
                    return;
                } catch (AssertionError e9) {
                    if (!v.l(e9)) {
                        throw e9;
                    }
                    Logger logger2 = m8.l.f6577a;
                    level = Level.WARNING;
                    sb = new StringBuilder("Failed to close timed out socket ");
                    th = e9;
                    logger = logger2;
                    sb.append((Socket) obj);
                    logger.log(level, sb.toString(), th);
                    return;
                } catch (Exception e10) {
                    Logger logger3 = m8.l.f6577a;
                    level = Level.WARNING;
                    sb = new StringBuilder("Failed to close timed out socket ");
                    th = e10;
                    logger = logger3;
                    sb.append((Socket) obj);
                    logger.log(level, sb.toString(), th);
                    return;
                }
        }
    }

    public final void l() throws InterruptedIOException {
        if (i()) {
            throw j(null);
        }
    }

    public h(Socket socket) {
        this.f4251k = 2;
        this.f4252l = socket;
    }
}
