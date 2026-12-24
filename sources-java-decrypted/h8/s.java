package h8;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s extends d8.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f4964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4966h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(String str, u uVar, int i9, Object obj, int i10) {
        super(str, true);
        this.f4963e = i10;
        this.f4964f = uVar;
        this.f4965g = i9;
        this.f4966h = obj;
    }

    private void b() {
        j6.d dVar = this.f4964f.D;
        b bVar = (b) this.f4966h;
        dVar.getClass();
        v4.d.m(bVar, "errorCode");
        synchronized (this.f4964f) {
            this.f4964f.S.remove(Integer.valueOf(this.f4965g));
        }
    }

    @Override // d8.a
    public final long a() {
        switch (this.f4963e) {
            case 0:
                b();
                return -1L;
            case 1:
                u uVar = this.f4964f;
                try {
                    int i9 = this.f4965g;
                    b bVar = (b) this.f4966h;
                    uVar.getClass();
                    v4.d.m(bVar, "statusCode");
                    uVar.Q.q(i9, bVar);
                    break;
                } catch (IOException e9) {
                    uVar.b(e9);
                }
                return -1L;
            default:
                j6.d dVar = this.f4964f.D;
                List list = (List) this.f4966h;
                dVar.getClass();
                v4.d.m(list, "requestHeaders");
                try {
                    this.f4964f.Q.q(this.f4965g, b.f4881y);
                    synchronized (this.f4964f) {
                        this.f4964f.S.remove(Integer.valueOf(this.f4965g));
                    }
                } catch (IOException unused) {
                }
                return -1L;
        }
    }
}
