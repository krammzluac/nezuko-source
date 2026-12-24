package j;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.nezukosamp.game.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class x1 extends ListView {
    public boolean A;
    public final boolean B;
    public boolean C;
    public v2.h D;
    public androidx.activity.f E;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Rect f5567s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5568t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5569u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5570v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5571w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f5572x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Field f5573y;
    public w1 z;

    public x1(Context context, boolean z) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f5567s = new Rect();
        this.f5568t = 0;
        this.f5569u = 0;
        this.f5570v = 0;
        this.f5571w = 0;
        this.B = z;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f5573y = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e9) {
            e9.printStackTrace();
        }
    }

    public final int a(int i9, int i10) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (adapter == null) {
            return measuredHeight;
        }
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i11 = 0;
        for (int i12 = 0; i12 < count; i12++) {
            int itemViewType = adapter.getItemViewType(i12);
            if (itemViewType != i11) {
                view = null;
                i11 = itemViewType;
            }
            view = adapter.getView(i12, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i13 = layoutParams.height;
            view.measure(i9, i13 > 0 ? View.MeasureSpec.makeMeasureSpec(i13, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i12 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i10) {
                return i10;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0129  */
    /* JADX WARN: Code duplicated, block: B:71:0x013f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0144  */
    /* JADX WARN: Code duplicated, block: B:75:0x0148  */
    /* JADX WARN: Code duplicated, block: B:77:0x0159  */
    /* JADX WARN: Code duplicated, block: B:79:0x015d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0161  */
    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public final boolean b(MotionEvent motionEvent, int i9) {
        boolean z;
        View childAt;
        View childAt2;
        v2.h hVar;
        int actionMasked = motionEvent.getActionMasked();
        boolean z8 = false;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z = true;
            } else if (actionMasked != 3) {
                z = true;
            } else {
                z = false;
            }
            if (z || z8) {
                this.C = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f5572x - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            if (z) {
                if (this.D == null) {
                    this.D = new v2.h(this);
                }
                v2.h hVar2 = this.D;
                boolean z9 = hVar2.H;
                hVar2.H = true;
                hVar2.d(this, motionEvent);
            } else {
                hVar = this.D;
                if (hVar != null) {
                    if (hVar.H) {
                        hVar.e();
                    }
                    hVar.H = false;
                }
            }
            return z;
        }
        z = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i9);
        if (iFindPointerIndex < 0) {
            z = false;
        } else {
            int x8 = (int) motionEvent.getX(iFindPointerIndex);
            int y8 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x8, y8);
            if (iPointToPosition == -1) {
                z8 = true;
            } else {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f9 = x8;
                float f10 = y8;
                this.C = true;
                u1.a(this, f9, f10);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i10 = this.f5572x;
                if (i10 != -1 && (childAt = getChildAt(i10 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f5572x = iPointToPosition;
                u1.a(childAt3, f9 - childAt3.getLeft(), f10 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z10 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z10) {
                    selector.setVisible(false, false);
                }
                Field field = this.f5573y;
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f5567s;
                rect.set(left, top, right, bottom);
                rect.left -= this.f5568t;
                rect.top -= this.f5569u;
                rect.right += this.f5570v;
                rect.bottom += this.f5571w;
                try {
                    boolean z11 = field.getBoolean(this);
                    if (childAt3.isEnabled() != z11) {
                        field.set(this, Boolean.valueOf(!z11));
                        if (iPointToPosition != -1) {
                            refreshDrawableState();
                        }
                    }
                } catch (IllegalAccessException e9) {
                    e9.printStackTrace();
                }
                if (z10) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    l2.b.e(selector, fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    l2.b.e(selector2, f9, f10);
                }
                w1 w1Var = this.z;
                if (w1Var != null) {
                    w1Var.f5550t = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z = true;
                z8 = false;
            }
        }
        if (z) {
            this.C = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f5572x - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.C = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f5572x - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        if (z) {
            if (this.D == null) {
                this.D = new v2.h(this);
            }
            v2.h hVar3 = this.D;
            boolean z12 = hVar3.H;
            hVar3.H = true;
            hVar3.d(this, motionEvent);
        } else {
            hVar = this.D;
            if (hVar != null) {
                if (hVar.H) {
                    hVar.e();
                }
                hVar.H = false;
            }
        }
        return z;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f5567s;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.E != null) {
            return;
        }
        super.drawableStateChanged();
        w1 w1Var = this.z;
        if (w1Var != null) {
            w1Var.f5550t = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.C && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.B || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.B || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.B || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.B && this.A) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.E = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        int i10 = 3;
        if (actionMasked == 10 && this.E == null) {
            androidx.activity.f fVar = new androidx.activity.f(i10, this);
            this.E = fVar;
            post(fVar);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i9 < 30 || !v1.f5538d) {
                        setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                    } else {
                        try {
                            v1.f5535a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                            v1.f5536b.invoke(this, Integer.valueOf(iPointToPosition));
                            v1.f5537c.invoke(this, Integer.valueOf(iPointToPosition));
                        } catch (IllegalAccessException | InvocationTargetException e9) {
                            e9.printStackTrace();
                        }
                    }
                }
                Drawable selector = getSelector();
                if (selector != null && this.C && isPressed()) {
                    selector.setState(getDrawableState());
                }
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f5572x = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        androidx.activity.f fVar = this.E;
        if (fVar != null) {
            x1 x1Var = (x1) fVar.f544t;
            x1Var.E = null;
            x1Var.removeCallbacks(fVar);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z) {
        this.A = z;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        w1 w1Var = null;
        if (drawable != null) {
            w1 w1Var2 = new w1();
            Drawable drawable2 = w1Var2.f5549s;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            w1Var2.f5549s = drawable;
            drawable.setCallback(w1Var2);
            w1Var2.f5550t = true;
            w1Var = w1Var2;
        }
        this.z = w1Var;
        super.setSelector(w1Var);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f5568t = rect.left;
        this.f5569u = rect.top;
        this.f5570v = rect.right;
        this.f5571w = rect.bottom;
    }
}
