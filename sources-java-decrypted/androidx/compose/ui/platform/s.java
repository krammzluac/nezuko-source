package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class s extends j7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f1080s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f1081t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s(AndroidComposeView androidComposeView, int i9) {
        super(1);
        this.f1080s = i9;
        this.f1081t = androidComposeView;
    }

    public final void a(i7.a aVar) {
        int i9 = this.f1080s;
        AndroidComposeView androidComposeView = this.f1081t;
        switch (i9) {
            case 1:
                v4.d.m(aVar, "it");
                androidComposeView.B(aVar);
                break;
            default:
                v4.d.m(aVar, "command");
                Handler handler = androidComposeView.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = androidComposeView.getHandler();
                    if (handler2 != null) {
                        handler2.post(new androidx.activity.b(7, aVar));
                    }
                } else {
                    aVar.invoke();
                }
                break;
        }
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        q0.b bVar;
        y6.l lVar = y6.l.f10897a;
        int i9 = this.f1080s;
        boolean zRequestFocusFromTouch = true;
        AndroidComposeView androidComposeView = this.f1081t;
        switch (i9) {
            case 0:
                int i10 = ((y0.a) obj).f10694a;
                if (i10 == 1) {
                    zRequestFocusFromTouch = androidComposeView.isInTouchMode();
                } else if (i10 != 2) {
                    zRequestFocusFromTouch = false;
                } else if (androidComposeView.isInTouchMode()) {
                    zRequestFocusFromTouch = androidComposeView.requestFocusFromTouch();
                }
                return Boolean.valueOf(zRequestFocusFromTouch);
            case 1:
                a((i7.a) obj);
                return lVar;
            case 2:
                KeyEvent keyEvent = ((z0.b) obj).f10948a;
                v4.d.m(keyEvent, "it");
                androidComposeView.getClass();
                long jF = q4.a.f(keyEvent.getKeyCode());
                if (z0.a.a(jF, z0.a.f10942h)) {
                    bVar = new q0.b(keyEvent.isShiftPressed() ? 2 : 1);
                } else if (z0.a.a(jF, z0.a.f10940f)) {
                    bVar = new q0.b(4);
                } else if (z0.a.a(jF, z0.a.f10939e)) {
                    bVar = new q0.b(3);
                } else if (z0.a.a(jF, z0.a.f10937c)) {
                    bVar = new q0.b(5);
                } else if (z0.a.a(jF, z0.a.f10938d)) {
                    bVar = new q0.b(6);
                } else if (z0.a.a(jF, z0.a.f10941g) || z0.a.a(jF, z0.a.f10943i) || z0.a.a(jF, z0.a.f10945k)) {
                    bVar = new q0.b(7);
                } else {
                    bVar = (z0.a.a(jF, z0.a.f10936b) || z0.a.a(jF, z0.a.f10944j)) ? new q0.b(8) : null;
                }
                return (bVar == null || j7.h.o(keyEvent) != 2) ? Boolean.FALSE : Boolean.valueOf(((q0.g) androidComposeView.getFocusOwner()).b(bVar.f7338a));
            default:
                a((i7.a) obj);
                return lVar;
        }
    }
}
