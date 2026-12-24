package d8;

import h8.p;
import h8.u;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4031e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4032f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p pVar, String str) {
        super(str, true);
        this.f4032f = pVar;
    }

    @Override // d8.a
    public final long a() {
        int i9 = this.f4031e;
        Object obj = this.f4032f;
        switch (i9) {
            case 0:
                ((i7.a) obj).invoke();
                break;
            default:
                u uVar = (u) obj;
                uVar.getClass();
                try {
                    uVar.Q.k(2, 0, false);
                } catch (IOException e9) {
                    uVar.b(e9);
                }
                break;
        }
        return -1L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, u uVar) {
        super(str, true);
        this.f4032f = uVar;
    }
}
