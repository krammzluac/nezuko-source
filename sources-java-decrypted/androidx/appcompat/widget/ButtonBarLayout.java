package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.nezukosamp.game.R;
import java.util.WeakHashMap;
import r2.h0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public class ButtonBarLayout extends LinearLayout {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f642s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f643t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f644u;

    public ButtonBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f644u = -1;
        int[] iArr = c.a.f2363k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        y0.o(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0);
        this.f642s = typedArrayObtainStyledAttributes.getBoolean(0, true);
        typedArrayObtainStyledAttributes.recycle();
        if (getOrientation() == 1) {
            setStacked(this.f642s);
        }
    }

    private void setStacked(boolean z) {
        if (this.f643t != z) {
            if (!z || this.f642s) {
                this.f643t = z;
                setOrientation(z ? 1 : 0);
                setGravity(z ? 8388613 : 80);
                View viewFindViewById = findViewById(R.id.spacer);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(z ? 8 : 4);
                }
                for (int childCount = getChildCount() - 2; childCount >= 0; childCount--) {
                    bringChildToFront(getChildAt(childCount));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f A[LOOP:0: B:26:0x0051->B:31:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0082  */
    /* JADX WARN: Code duplicated, block: B:38:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x0095 A[LOOP:1: B:37:0x0087->B:41:0x0095, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x009a  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:52:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0063 A[EDGE_INSN: B:53:0x0063->B:33:0x0063 BREAK  A[LOOP:0: B:26:0x0051->B:31:0x005f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        int iMakeMeasureSpec;
        boolean z;
        int childCount;
        int i11;
        int i12;
        int measuredHeight;
        int i13;
        int childCount2;
        int size = View.MeasureSpec.getSize(i9);
        int paddingBottom = 0;
        if (this.f642s) {
            if (size > this.f644u && this.f643t) {
                setStacked(false);
            }
            this.f644u = size;
        }
        if (this.f643t || View.MeasureSpec.getMode(i9) != 1073741824) {
            iMakeMeasureSpec = i9;
            z = false;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE);
            z = true;
        }
        super.onMeasure(iMakeMeasureSpec, i10);
        if (!this.f642s || this.f643t || (getMeasuredWidthAndState() & (-16777216)) != 16777216) {
            if (z) {
            }
            childCount = getChildCount();
            i11 = 0;
            while (true) {
                i12 = -1;
                if (i11 < childCount) {
                    i11 = -1;
                    break;
                } else if (getChildAt(i11).getVisibility() == 0) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 >= 0) {
                View childAt = getChildAt(i11);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + getPaddingTop() + layoutParams.topMargin + layoutParams.bottomMargin;
                if (this.f643t) {
                    childCount2 = getChildCount();
                    for (i13 = i11 + 1; i13 < childCount2; i13++) {
                        if (getChildAt(i13).getVisibility() == 0) {
                            i12 = i13;
                            break;
                        }
                    }
                    if (i12 >= 0) {
                        paddingBottom = getChildAt(i12).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f)) + measuredHeight;
                    } else {
                        paddingBottom = measuredHeight;
                    }
                } else {
                    paddingBottom = getPaddingBottom() + measuredHeight;
                }
            }
            WeakHashMap weakHashMap = y0.f7923a;
            if (h0.d(this) != paddingBottom) {
                setMinimumHeight(paddingBottom);
                if (i10 == 0) {
                    super.onMeasure(i9, i10);
                }
            }
        }
        setStacked(true);
        super.onMeasure(i9, i10);
        childCount = getChildCount();
        i11 = 0;
        while (true) {
            i12 = -1;
            if (i11 < childCount) {
                i11 = -1;
                break;
            } else {
                if (getChildAt(i11).getVisibility() == 0) {
                    break;
                    break;
                }
                i11++;
            }
        }
        if (i11 >= 0) {
            View childAt2 = getChildAt(i11);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) childAt2.getLayoutParams();
            measuredHeight = childAt2.getMeasuredHeight() + getPaddingTop() + layoutParams2.topMargin + layoutParams2.bottomMargin;
            if (this.f643t) {
                childCount2 = getChildCount();
                while (i13 < childCount2) {
                    if (getChildAt(i13).getVisibility() == 0) {
                        i12 = i13;
                        break;
                    }
                }
                if (i12 >= 0) {
                    paddingBottom = getChildAt(i12).getPaddingTop() + ((int) (getResources().getDisplayMetrics().density * 16.0f)) + measuredHeight;
                } else {
                    paddingBottom = measuredHeight;
                }
            } else {
                paddingBottom = getPaddingBottom() + measuredHeight;
            }
        }
        WeakHashMap weakHashMap2 = y0.f7923a;
        if (h0.d(this) != paddingBottom) {
            setMinimumHeight(paddingBottom);
            if (i10 == 0) {
                super.onMeasure(i9, i10);
            }
        }
    }

    public void setAllowStacking(boolean z) {
        if (this.f642s != z) {
            this.f642s = z;
            if (!z && this.f643t) {
                setStacked(false);
            }
            requestLayout();
        }
    }
}
