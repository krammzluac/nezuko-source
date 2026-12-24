package m4;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class x implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6458a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6459b;

    public x(h.h hVar) {
        this.f6459b = hVar;
    }

    private final boolean a(Message message) {
        int i9 = message.what;
        if (i9 == 0) {
            synchronized (((y) this.f6459b).f6462a) {
                try {
                    v vVar = (v) message.obj;
                    w wVar = (w) ((y) this.f6459b).f6462a.get(vVar);
                    if (wVar != null && wVar.f6451a.isEmpty()) {
                        if (wVar.f6453c) {
                            wVar.f6457g.f6464c.removeMessages(1, wVar.f6455e);
                            y yVar = wVar.f6457g;
                            yVar.f6465d.b(yVar.f6463b, wVar);
                            wVar.f6453c = false;
                            wVar.f6452b = 2;
                        }
                        ((y) this.f6459b).f6462a.remove(vVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i9 != 1) {
            return false;
        }
        synchronized (((y) this.f6459b).f6462a) {
            try {
                v vVar2 = (v) message.obj;
                w wVar2 = (w) ((y) this.f6459b).f6462a.get(vVar2);
                if (wVar2 != null && wVar2.f6452b == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback ".concat(String.valueOf(vVar2)), new Exception());
                    ComponentName componentName = wVar2.f6456f;
                    if (componentName == null) {
                        vVar2.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = vVar2.f6449b;
                        q4.a.v(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    wVar2.onServiceDisconnected(componentName);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f6458a) {
            case 0:
                return a(message);
            default:
                if (message.what != 0) {
                    return false;
                }
                h.h hVar = (h.h) this.f6459b;
                a2.a.v(message.obj);
                synchronized (hVar.f4733a) {
                    a2.a.v(hVar.f4735c);
                    throw null;
                }
        }
    }

    public /* synthetic */ x(y yVar) {
        this.f6459b = yVar;
    }
}
