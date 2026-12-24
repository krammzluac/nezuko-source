package o2;

import java.util.ArrayList;
import o.k;

/* JADX INFO: loaded from: classes.dex */
public final class e implements q2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6843b;

    public /* synthetic */ e(int i9, Object obj) {
        this.f6842a = i9;
        this.f6843b = obj;
    }

    @Override // q2.a
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        switch (this.f6842a) {
            case 0:
                b((f) obj);
                break;
            default:
                b((f) obj);
                break;
        }
    }

    public final void b(f fVar) {
        switch (this.f6842a) {
            case 0:
                if (fVar == null) {
                    fVar = new f(-3);
                }
                ((g4.b) this.f6843b).z(fVar);
                return;
            default:
                synchronized (g.f6848c) {
                    try {
                        k kVar = g.f6849d;
                        ArrayList arrayList = (ArrayList) kVar.getOrDefault((String) this.f6843b, null);
                        if (arrayList == null) {
                            return;
                        }
                        kVar.remove((String) this.f6843b);
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            ((q2.a) arrayList.get(i9)).a(fVar);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
