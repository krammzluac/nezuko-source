package z2;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.p0;
import com.google.android.material.chip.Chip;
import java.util.WeakHashMap;
import r2.h0;
import r2.y0;
import s2.k;

/* JADX INFO: loaded from: classes.dex */
public final class a extends p0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ b f10950u;

    public a(b bVar) {
        this.f10950u = bVar;
    }

    @Override // androidx.recyclerview.widget.p0
    public final k c(int i9) {
        return new k(AccessibilityNodeInfo.obtain(this.f10950u.n(i9).f8467a));
    }

    @Override // androidx.recyclerview.widget.p0
    public final k d(int i9) {
        b bVar = this.f10950u;
        int i10 = i9 == 2 ? bVar.f10961k : bVar.f10962l;
        if (i10 == Integer.MIN_VALUE) {
            return null;
        }
        return c(i10);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    @Override // androidx.recyclerview.widget.p0
    public final boolean j(int i9, int i10, Bundle bundle) {
        int i11;
        b bVar = this.f10950u;
        View view = bVar.f10959i;
        if (i9 == -1) {
            WeakHashMap weakHashMap = y0.f7923a;
            return h0.j(view, i10, bundle);
        }
        boolean z = true;
        if (i10 == 1) {
            return bVar.p(i9);
        }
        if (i10 == 2) {
            return bVar.j(i9);
        }
        boolean z8 = false;
        if (i10 == 64) {
            AccessibilityManager accessibilityManager = bVar.f10958h;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i11 = bVar.f10961k) != i9) {
                if (i11 != Integer.MIN_VALUE) {
                    bVar.f10961k = Integer.MIN_VALUE;
                    bVar.f10959i.invalidate();
                    bVar.q(i11, 65536);
                }
                bVar.f10961k = i9;
                view.invalidate();
                bVar.q(i9, 32768);
            } else {
                z = false;
            }
        } else {
            if (i10 != 128) {
                h5.c cVar = (h5.c) bVar;
                if (i10 != 16) {
                    return false;
                }
                Chip chip = cVar.f4834q;
                if (i9 == 0) {
                    return chip.performClick();
                }
                if (i9 != 1) {
                    return false;
                }
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.z;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z8 = true;
                }
                if (!chip.K) {
                    return z8;
                }
                chip.J.q(1, 1);
                return z8;
            }
            if (bVar.f10961k == i9) {
                bVar.f10961k = Integer.MIN_VALUE;
                view.invalidate();
                bVar.q(i9, 65536);
            } else {
                z = false;
            }
        }
        return z;
    }
}
