package t6;

import android.text.SpannableString;
import com.nezukosamp.game.ui.UI;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8817s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ UI f8818t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ SpannableString f8819u;

    public /* synthetic */ d(UI ui, SpannableString spannableString, int i9) {
        this.f8817s = i9;
        this.f8818t = ui;
        this.f8819u = spannableString;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f8817s;
        SpannableString spannableString = this.f8819u;
        UI ui = this.f8818t;
        switch (i9) {
            case 0:
                ui.lambda$addDebugMessage$17(spannableString);
                break;
            case 1:
                ui.lambda$addInfoMessage$16(spannableString);
                break;
            case 2:
                ui.lambda$addChatMessage$15(spannableString);
                break;
            default:
                ui.lambda$addClientMessage$18(spannableString);
                break;
        }
    }
}
