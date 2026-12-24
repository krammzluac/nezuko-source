package h5;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;
import i8.l;
import m5.h;
import m5.i;

/* JADX INFO: loaded from: classes.dex */
public final class a extends l {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int z;

    public /* synthetic */ a(int i9, Object obj) {
        this.z = i9;
        this.A = obj;
    }

    @Override // i8.l
    public final void r(int i9) {
        switch (this.z) {
            case 0:
                break;
            default:
                i iVar = (i) this.A;
                iVar.f6522d = true;
                h hVar = (h) iVar.f6523e.get();
                if (hVar != null) {
                    e eVar = (e) hVar;
                    eVar.z();
                    eVar.invalidateSelf();
                }
                break;
        }
    }

    @Override // i8.l
    public final void s(Typeface typeface, boolean z) {
        int i9 = this.z;
        Object obj = this.A;
        switch (i9) {
            case 0:
                Chip chip = (Chip) obj;
                e eVar = chip.f3318w;
                chip.setText(eVar.V0 ? eVar.W : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z) {
                    i iVar = (i) obj;
                    iVar.f6522d = true;
                    h hVar = (h) iVar.f6523e.get();
                    if (hVar != null) {
                        e eVar2 = (e) hVar;
                        eVar2.z();
                        eVar2.invalidateSelf();
                    }
                    break;
                }
                break;
        }
    }
}
