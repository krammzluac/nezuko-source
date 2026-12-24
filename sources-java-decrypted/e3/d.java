package e3;

import android.view.ViewGroup;
import androidx.fragment.app.r;

/* JADX INFO: loaded from: classes.dex */
public final class d extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(r rVar, ViewGroup viewGroup, int i9) {
        super(rVar, "Attempting to use <fragment> tag to add fragment " + rVar + " to container " + viewGroup);
        if (i9 != 1) {
            return;
        }
        v4.d.m(viewGroup, "container");
        super(rVar, "Attempting to add fragment " + rVar + " to container " + viewGroup + " which is not a FragmentContainerView");
    }
}
