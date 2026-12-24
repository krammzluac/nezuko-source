package b1;

import android.view.MotionEvent;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2200b;

    public i(List list) {
        this(list, null);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:29:0x004a  */
    public i(List list, d dVar) {
        this.f2199a = list;
        MotionEvent motionEvent = dVar != null ? ((t) dVar.f2162u).f2231b : null;
        int i9 = 0;
        if (motionEvent != null) {
            motionEvent.getButtonState();
        }
        MotionEvent motionEvent2 = dVar != null ? ((t) dVar.f2162u).f2231b : null;
        if (motionEvent2 != null) {
            motionEvent2.getMetaState();
        }
        MotionEvent motionEvent3 = dVar != null ? ((t) dVar.f2162u).f2231b : null;
        int i10 = 1;
        if (motionEvent3 != null) {
            int actionMasked = motionEvent3.getActionMasked();
            if (actionMasked == 0) {
                i9 = 1;
            } else if (actionMasked == 1) {
                i9 = 2;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case 5:
                        i9 = 1;
                        break;
                    case 6:
                        i9 = 2;
                        break;
                    case 7:
                        i9 = 3;
                        break;
                    case NezukoMenu.$stable /* 8 */:
                        i9 = 6;
                        break;
                    case 9:
                        i9 = 4;
                        break;
                    case 10:
                        i9 = 5;
                        break;
                }
            } else {
                i9 = 3;
            }
            i10 = i9;
        } else {
            int size = list.size();
            while (i9 < size) {
                q qVar = (q) list.get(i9);
                if (s4.h.k(qVar)) {
                    i10 = 2;
                } else if (!s4.h.j(qVar)) {
                    i9++;
                }
            }
            i10 = 3;
        }
        this.f2200b = i10;
    }
}
