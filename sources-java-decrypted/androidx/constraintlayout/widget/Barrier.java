package androidx.constraintlayout.widget;

import a2.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import d2.b;
import d2.p;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends b {
    public int A;
    public a2.b B;
    public int z;

    public Barrier(Context context) {
        super(context);
        this.f3820s = new int[32];
        this.f3826y = new HashMap();
        this.f3822u = context;
        g(null);
        super.setVisibility(8);
    }

    @Override // d2.b
    public final void g(AttributeSet attributeSet) {
        super.g(attributeSet);
        a2.b bVar = new a2.b();
        bVar.f137r0 = 0;
        bVar.f138s0 = true;
        bVar.f139t0 = 0;
        bVar.f140u0 = false;
        this.B = bVar;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p.f3968b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index == 26) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == 25) {
                    this.B.f138s0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == 27) {
                    this.B.f139t0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f3823v = this.B;
        i();
    }

    public boolean getAllowsGoneWidget() {
        return this.B.f138s0;
    }

    public int getMargin() {
        return this.B.f139t0;
    }

    public int getType() {
        return this.z;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0011  */
    @Override // d2.b
    public final void h(e eVar, boolean z) {
        int i9 = this.z;
        this.A = i9;
        if (z) {
            if (i9 == 5) {
                this.A = 1;
            } else if (i9 == 6) {
                this.A = 0;
            }
        } else if (i9 == 5) {
            this.A = 0;
        } else if (i9 == 6) {
            this.A = 1;
        }
        if (eVar instanceof a2.b) {
            ((a2.b) eVar).f137r0 = this.A;
        }
    }

    public void setAllowsGoneWidget(boolean z) {
        this.B.f138s0 = z;
    }

    public void setDpMargin(int i9) {
        this.B.f139t0 = (int) ((i9 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i9) {
        this.B.f139t0 = i9;
    }

    public void setType(int i9) {
        this.z = i9;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
