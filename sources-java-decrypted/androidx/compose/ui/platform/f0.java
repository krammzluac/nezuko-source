package androidx.compose.ui.platform;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.util.Comparator;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class f0 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f968b;

    public /* synthetic */ f0(int i9, Object obj) {
        this.f967a = i9;
        this.f968b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i9 = this.f967a;
        Object obj3 = this.f968b;
        switch (i9) {
            case 0:
                int iCompare = ((Comparator) obj3).compare(obj, obj2);
                return iCompare != 0 ? iCompare : c6.d(Integer.valueOf(((i1.k) obj).f5186g), Integer.valueOf(((i1.k) obj2).f5186g));
            case 1:
                return ((y1.g) obj).f10736t - ((y1.g) obj2).f10736t;
            default:
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                if (iCompareTo2 != 0) {
                    return iCompareTo2;
                }
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj3;
                return Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton2)));
        }
    }
}
