package t6;

import com.nezukosamp.game.ui.UI;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8829s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ UI f8830t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ String f8831u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f8832v;

    public /* synthetic */ g(UI ui, String str, int i9, int i10) {
        this.f8829s = i10;
        this.f8830t = ui;
        this.f8831u = str;
        this.f8832v = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f8829s;
        UI ui = this.f8830t;
        int i10 = this.f8832v;
        String str = this.f8831u;
        switch (i9) {
            case 0:
                ui.lambda$setInputText$10(str, i10);
                break;
            default:
                ui.lambda$setScoreboardStats$4(str, i10);
                break;
        }
    }
}
