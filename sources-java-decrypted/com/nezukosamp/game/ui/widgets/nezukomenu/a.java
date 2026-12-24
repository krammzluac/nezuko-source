package com.nezukosamp.game.ui.widgets.nezukomenu;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3525s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ NezukoMenu f3526t;

    public /* synthetic */ a(NezukoMenu nezukoMenu, int i9) {
        this.f3525s = i9;
        this.f3526t = nezukoMenu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f3525s;
        NezukoMenu nezukoMenu = this.f3526t;
        switch (i9) {
            case 0:
                NezukoMenu.show$lambda$2(nezukoMenu);
                break;
            case 1:
                NezukoMenu.toggle$lambda$4(nezukoMenu);
                break;
            case 2:
                NezukoMenu._init_$lambda$1(nezukoMenu);
                break;
            default:
                NezukoMenu.hide$lambda$3(nezukoMenu);
                break;
        }
    }
}
