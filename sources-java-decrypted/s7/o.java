package s7;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f8642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i7.c f8643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f8645e;

    public o(Object obj, f fVar, i7.c cVar, Object obj2, Throwable th) {
        this.f8641a = obj;
        this.f8642b = fVar;
        this.f8643c = cVar;
        this.f8644d = obj2;
        this.f8645e = th;
    }

    public static o a(o oVar, f fVar, CancellationException cancellationException, int i9) {
        Object obj = (i9 & 1) != 0 ? oVar.f8641a : null;
        if ((i9 & 2) != 0) {
            fVar = oVar.f8642b;
        }
        f fVar2 = fVar;
        i7.c cVar = (i9 & 4) != 0 ? oVar.f8643c : null;
        Object obj2 = (i9 & 8) != 0 ? oVar.f8644d : null;
        Throwable th = cancellationException;
        if ((i9 & 16) != 0) {
            th = oVar.f8645e;
        }
        oVar.getClass();
        return new o(obj, fVar2, cVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return v4.d.c(this.f8641a, oVar.f8641a) && v4.d.c(this.f8642b, oVar.f8642b) && v4.d.c(this.f8643c, oVar.f8643c) && v4.d.c(this.f8644d, oVar.f8644d) && v4.d.c(this.f8645e, oVar.f8645e);
    }

    public final int hashCode() {
        Object obj = this.f8641a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        f fVar = this.f8642b;
        int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
        i7.c cVar = this.f8643c;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        Object obj2 = this.f8644d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f8645e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f8641a + ", cancelHandler=" + this.f8642b + ", onCancellation=" + this.f8643c + ", idempotentResume=" + this.f8644d + ", cancelCause=" + this.f8645e + ')';
    }

    public /* synthetic */ o(Object obj, f fVar, i7.c cVar, CancellationException cancellationException, int i9) {
        this(obj, (i9 & 2) != 0 ? null : fVar, (i9 & 4) != 0 ? null : cVar, (Object) null, (i9 & 16) != 0 ? null : cancellationException);
    }
}
