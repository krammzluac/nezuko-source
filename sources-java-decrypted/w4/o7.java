package w4;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class o7 extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f10073f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o7(int i9, o5 o5Var, Object obj) {
        super(o5Var);
        this.f10072e = i9;
        this.f10073f = obj;
    }

    @Override // w4.o
    public final void c() {
        int i9 = this.f10072e;
        Object obj = this.f10073f;
        switch (i9) {
            case 0:
                n7 n7Var = (n7) obj;
                n7Var.f10031d.o();
                j7 j7Var = n7Var.f10031d;
                ((p4.b) j7Var.g()).getClass();
                n7Var.a(false, false, SystemClock.elapsedRealtime());
                b bVarN = ((o5) j7Var.f7062a).n();
                ((p4.b) j7Var.g()).getClass();
                bVarN.v(SystemClock.elapsedRealtime());
                break;
            default:
                r7 r7Var = (r7) obj;
                r7Var.v();
                r7Var.e().f10090n.d("Starting upload from DelayedRunnable");
                r7Var.f10203b.Y();
                break;
        }
    }
}
