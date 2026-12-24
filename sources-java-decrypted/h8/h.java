package h8;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends d8.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f4932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f4933f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, u uVar, long j5) {
        super(str, true);
        this.f4932e = uVar;
        this.f4933f = j5;
    }

    @Override // d8.a
    public final long a() {
        u uVar;
        boolean z;
        synchronized (this.f4932e) {
            uVar = this.f4932e;
            long j5 = uVar.F;
            long j9 = uVar.E;
            if (j5 < j9) {
                z = true;
            } else {
                uVar.E = j9 + 1;
                z = false;
            }
        }
        if (z) {
            uVar.b(null);
            return -1L;
        }
        try {
            uVar.Q.k(1, 0, false);
        } catch (IOException e9) {
            uVar.b(e9);
        }
        return this.f4933f;
    }
}
