package t6;

import com.nezukosamp.game.ui.UI;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8814s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ UI f8815t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f8816u;

    public /* synthetic */ c(UI ui, int i9, int i10) {
        this.f8814s = i10;
        this.f8815t = ui;
        this.f8816u = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f8814s;
        int i10 = this.f8816u;
        UI ui = this.f8815t;
        switch (i9) {
            case 0:
                ui.lambda$setCaretPosition$9(i10);
                break;
            case 1:
                ui.lambda$setWantedLevel$7(i10);
                break;
            default:
                ui.lambda$setCursorSize$13(i10);
                break;
        }
    }
}
