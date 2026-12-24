package v6;

import android.view.KeyEvent;
import android.widget.TextView;
import com.nezukosamp.launcher.ui.fragment.FavoriteServersFragment;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9260a;

    public /* synthetic */ b(int i9) {
        this.f9260a = i9;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i9, KeyEvent keyEvent) {
        switch (this.f9260a) {
            case 0:
                return i9 == 6 || i9 == 5 || i9 == 0;
            case 1:
                return i9 == 6 || i9 == 5 || i9 == 0;
            default:
                int i10 = FavoriteServersFragment.f3557p0;
                return i9 == 6 || i9 == 5 || i9 == 0;
        }
    }
}
