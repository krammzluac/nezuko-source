package h5;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import com.nezukosamp.game.R;
import java.util.ArrayList;
import s2.i;
import s2.k;

/* JADX INFO: loaded from: classes.dex */
public final class c extends z2.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Chip f4834q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Chip chip, Chip chip2) {
        super(chip2);
        this.f4834q = chip;
    }

    @Override // z2.b
    public final void l(ArrayList arrayList) {
        boolean z = false;
        arrayList.add(0);
        Rect rect = Chip.O;
        Chip chip = this.f4834q;
        if (chip.c()) {
            e eVar = chip.f3318w;
            if (eVar != null && eVar.f4837c0) {
                z = true;
            }
            if (!z || chip.z == null) {
                return;
            }
            arrayList.add(1);
        }
    }

    @Override // z2.b
    public final void o(int i9, k kVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = kVar.f8467a;
        if (i9 != 1) {
            accessibilityNodeInfo.setContentDescription("");
            accessibilityNodeInfo.setBoundsInParent(Chip.O);
            return;
        }
        Chip chip = this.f4834q;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            accessibilityNodeInfo.setContentDescription(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            Context context = chip.getContext();
            Object[] objArr = new Object[1];
            objArr[0] = TextUtils.isEmpty(text) ? "" : text;
            accessibilityNodeInfo.setContentDescription(context.getString(R.string.mtrl_chip_close_icon_content_description, objArr).trim());
        }
        accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
        kVar.b(i.f8449e);
        accessibilityNodeInfo.setEnabled(chip.isEnabled());
    }
}
