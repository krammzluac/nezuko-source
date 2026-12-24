package j;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: loaded from: classes.dex */
public final class p2 extends x1 {
    public final int F;
    public final int G;
    public l2 H;
    public i.q I;

    public p2(Context context, boolean z) {
        super(context, z);
        if (1 == o2.a(context.getResources().getConfiguration())) {
            this.F = 21;
            this.G = 22;
        } else {
            this.F = 22;
            this.G = 21;
        }
    }

    @Override // j.x1, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        i.l lVar;
        int headersCount;
        int iPointToPosition;
        int i9;
        if (this.H != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                lVar = (i.l) headerViewListAdapter.getWrappedAdapter();
            } else {
                lVar = (i.l) adapter;
                headersCount = 0;
            }
            i.q qVarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i9 = iPointToPosition - headersCount) < 0 || i9 >= lVar.getCount()) ? null : lVar.getItem(i9);
            i.q qVar = this.I;
            if (qVar != qVarB) {
                i.o oVar = lVar.f5070s;
                if (qVar != null) {
                    this.H.l(oVar, qVar);
                }
                this.I = qVarB;
                if (qVarB != null) {
                    this.H.e(oVar, qVarB);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i9, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i9 == this.F) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i9 != this.G) {
            return super.onKeyDown(i9, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        if (adapter instanceof HeaderViewListAdapter) {
            adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
        }
        ((i.l) adapter).f5070s.c(false);
        return true;
    }

    public void setHoverListener(l2 l2Var) {
        this.H = l2Var;
    }

    @Override // j.x1, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
