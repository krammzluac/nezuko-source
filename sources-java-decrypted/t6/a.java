package t6;

import com.nezukosamp.game.ui.UI;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8805s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ UI f8806t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f8807u;

    public /* synthetic */ a(UI ui, boolean z, int i9) {
        this.f8805s = i9;
        this.f8806t = ui;
        this.f8807u = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f8805s;
        boolean z = this.f8807u;
        UI ui = this.f8806t;
        switch (i9) {
            case 0:
                ui.lambda$showWantedLevel$6(z);
                break;
            case 1:
                ui.lambda$showButtonPanel$0(z);
                break;
            case 2:
                ui.lambda$showDialogWithoutReset$2(z);
                break;
            case 3:
                ui.lambda$showKeyboard$8(z);
                break;
            case 4:
                ui.lambda$showScoreboard$3(z);
                break;
            default:
                ui.lambda$setDialogMode$11(z);
                break;
        }
    }
}
