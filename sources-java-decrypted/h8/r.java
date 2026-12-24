package h8;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r extends d8.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f4960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f4962g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str, u uVar, int i9, List list, boolean z) {
        super(str, true);
        this.f4960e = uVar;
        this.f4961f = i9;
        this.f4962g = list;
    }

    @Override // d8.a
    public final long a() {
        j6.d dVar = this.f4960e.D;
        List list = this.f4962g;
        dVar.getClass();
        v4.d.m(list, "responseHeaders");
        try {
            this.f4960e.Q.q(this.f4961f, b.f4881y);
            synchronized (this.f4960e) {
                this.f4960e.S.remove(Integer.valueOf(this.f4961f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
