package g6;

import androidx.emoji2.text.m;
import androidx.emoji2.text.u;
import androidx.emoji2.text.v;
import java.util.concurrent.ThreadPoolExecutor;
import y3.z;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f4676s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f4677t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f4678u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ Object f4679v;

    public /* synthetic */ d(Object obj, Object obj2, Object obj3, int i9) {
        this.f4676s = i9;
        this.f4677t = obj;
        this.f4678u = obj2;
        this.f4679v = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4676s) {
            case 0:
                g gVar = (g) this.f4677t;
                final Runnable runnable = (Runnable) this.f4678u;
                final z zVar = (z) this.f4679v;
                gVar.getClass();
                final int i9 = 0;
                gVar.f4686s.execute(new Runnable() { // from class: g6.f
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i10 = i9;
                        z zVar2 = zVar;
                        Runnable runnable2 = runnable;
                        switch (i10) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e9) {
                                    i iVar = (i) zVar2.f10818t;
                                    int i11 = i.A;
                                    iVar.j(e9);
                                    throw e9;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    i iVar2 = (i) zVar2.f10818t;
                                    int i12 = i.A;
                                    iVar2.i(null);
                                    return;
                                } catch (Exception e10) {
                                    i iVar3 = (i) zVar2.f10818t;
                                    int i13 = i.A;
                                    iVar3.j(e10);
                                    return;
                                }
                            default:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e11) {
                                    i iVar4 = (i) zVar2.f10818t;
                                    int i14 = i.A;
                                    iVar4.j(e11);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 1:
                g gVar2 = (g) this.f4677t;
                final Runnable runnable2 = (Runnable) this.f4678u;
                final z zVar2 = (z) this.f4679v;
                gVar2.getClass();
                final int i10 = 2;
                gVar2.f4686s.execute(new Runnable() { // from class: g6.f
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i11 = i10;
                        z zVar3 = zVar2;
                        Runnable runnable3 = runnable2;
                        switch (i11) {
                            case 0:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e9) {
                                    i iVar = (i) zVar3.f10818t;
                                    int i12 = i.A;
                                    iVar.j(e9);
                                    throw e9;
                                }
                            case 1:
                                try {
                                    runnable3.run();
                                    i iVar2 = (i) zVar3.f10818t;
                                    int i13 = i.A;
                                    iVar2.i(null);
                                    return;
                                } catch (Exception e10) {
                                    i iVar3 = (i) zVar3.f10818t;
                                    int i14 = i.A;
                                    iVar3.j(e10);
                                    return;
                                }
                            default:
                                try {
                                    runnable3.run();
                                    return;
                                } catch (Exception e11) {
                                    i iVar4 = (i) zVar3.f10818t;
                                    int i15 = i.A;
                                    iVar4.j(e11);
                                    return;
                                }
                        }
                    }
                });
                return;
            case 2:
                g gVar3 = (g) this.f4677t;
                final Runnable runnable3 = (Runnable) this.f4678u;
                final z zVar3 = (z) this.f4679v;
                gVar3.getClass();
                final int i11 = 1;
                gVar3.f4686s.execute(new Runnable() { // from class: g6.f
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i12 = i11;
                        z zVar4 = zVar3;
                        Runnable runnable4 = runnable3;
                        switch (i12) {
                            case 0:
                                try {
                                    runnable4.run();
                                    return;
                                } catch (Exception e9) {
                                    i iVar = (i) zVar4.f10818t;
                                    int i13 = i.A;
                                    iVar.j(e9);
                                    throw e9;
                                }
                            case 1:
                                try {
                                    runnable4.run();
                                    i iVar2 = (i) zVar4.f10818t;
                                    int i14 = i.A;
                                    iVar2.i(null);
                                    return;
                                } catch (Exception e10) {
                                    i iVar3 = (i) zVar4.f10818t;
                                    int i15 = i.A;
                                    iVar3.j(e10);
                                    return;
                                }
                            default:
                                try {
                                    runnable4.run();
                                    return;
                                } catch (Exception e11) {
                                    i iVar4 = (i) zVar4.f10818t;
                                    int i16 = i.A;
                                    iVar4.j(e11);
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                h.a aVar = (h.a) this.f4677t;
                a6.b bVar = (a6.b) this.f4678u;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f4679v;
                aVar.getClass();
                try {
                    v vVarO = i8.d.o(aVar.f4718a);
                    if (vVarO == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    u uVar = (u) vVarO.f1227a;
                    synchronized (uVar.f1260d) {
                        uVar.f1262f = threadPoolExecutor;
                        break;
                    }
                    vVarO.f1227a.a(new m(bVar, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    bVar.B(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
        }
    }
}
