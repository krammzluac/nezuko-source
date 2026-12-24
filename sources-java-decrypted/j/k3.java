package j;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: loaded from: classes.dex */
public final class k3 extends TouchDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f5387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f5388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f5389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f5390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5392f;

    public k3(Rect rect, Rect rect2, SearchView.SearchAutoComplete searchAutoComplete) {
        super(rect, searchAutoComplete);
        int scaledTouchSlop = ViewConfiguration.get(searchAutoComplete.getContext()).getScaledTouchSlop();
        this.f5391e = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.f5388b = rect3;
        Rect rect4 = new Rect();
        this.f5390d = rect4;
        Rect rect5 = new Rect();
        this.f5389c = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i9 = -scaledTouchSlop;
        rect4.inset(i9, i9);
        rect5.set(rect2);
        this.f5387a = searchAutoComplete;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        float width;
        int height;
        boolean z8;
        int x8 = (int) motionEvent.getX();
        int y8 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z9 = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                z8 = this.f5392f;
                if (z8 && !this.f5390d.contains(x8, y8)) {
                    z9 = z8;
                    z = false;
                }
            } else if (action != 3) {
                z = true;
                z9 = false;
            } else {
                z8 = this.f5392f;
                this.f5392f = false;
            }
            z9 = z8;
            z = true;
        } else if (this.f5388b.contains(x8, y8)) {
            this.f5392f = true;
            z = true;
        } else {
            z = true;
            z9 = false;
        }
        if (!z9) {
            return false;
        }
        Rect rect = this.f5389c;
        View view = this.f5387a;
        if (!z || rect.contains(x8, y8)) {
            width = x8 - rect.left;
            height = y8 - rect.top;
        } else {
            width = view.getWidth() / 2;
            height = view.getHeight() / 2;
        }
        motionEvent.setLocation(width, height);
        return view.dispatchTouchEvent(motionEvent);
    }
}
