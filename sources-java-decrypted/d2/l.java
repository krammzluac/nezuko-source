package d2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final SparseIntArray f3947n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f3948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f3949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f3951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3956i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3958k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3959l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f3960m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f3947n = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.f3975i);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i9 = 0; i9 < indexCount; i9++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i9);
            switch (f3947n.get(index)) {
                case 1:
                    this.f3948a = typedArrayObtainStyledAttributes.getFloat(index, this.f3948a);
                    break;
                case 2:
                    this.f3949b = typedArrayObtainStyledAttributes.getFloat(index, this.f3949b);
                    break;
                case 3:
                    this.f3950c = typedArrayObtainStyledAttributes.getFloat(index, this.f3950c);
                    break;
                case 4:
                    this.f3951d = typedArrayObtainStyledAttributes.getFloat(index, this.f3951d);
                    break;
                case 5:
                    this.f3952e = typedArrayObtainStyledAttributes.getFloat(index, this.f3952e);
                    break;
                case 6:
                    this.f3953f = typedArrayObtainStyledAttributes.getDimension(index, this.f3953f);
                    break;
                case 7:
                    this.f3954g = typedArrayObtainStyledAttributes.getDimension(index, this.f3954g);
                    break;
                case NezukoMenu.$stable /* 8 */:
                    this.f3956i = typedArrayObtainStyledAttributes.getDimension(index, this.f3956i);
                    break;
                case 9:
                    this.f3957j = typedArrayObtainStyledAttributes.getDimension(index, this.f3957j);
                    break;
                case 10:
                    this.f3958k = typedArrayObtainStyledAttributes.getDimension(index, this.f3958k);
                    break;
                case 11:
                    this.f3959l = true;
                    this.f3960m = typedArrayObtainStyledAttributes.getDimension(index, this.f3960m);
                    break;
                case 12:
                    this.f3955h = m.f(typedArrayObtainStyledAttributes, index, this.f3955h);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
