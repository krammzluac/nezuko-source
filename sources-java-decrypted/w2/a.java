package w2;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.compose.ui.platform.a3;
import j.h2;
import j.m3;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f9623s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f9624t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Cursor f9625u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f9626v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public a3 f9627w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public h2 f9628x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public c f9629y;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.f9625u;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                a3 a3Var = this.f9627w;
                if (a3Var != null) {
                    cursor2.unregisterContentObserver(a3Var);
                }
                h2 h2Var = this.f9628x;
                if (h2Var != null) {
                    cursor2.unregisterDataSetObserver(h2Var);
                }
            }
            this.f9625u = cursor;
            if (cursor != null) {
                a3 a3Var2 = this.f9627w;
                if (a3Var2 != null) {
                    cursor.registerContentObserver(a3Var2);
                }
                h2 h2Var2 = this.f9628x;
                if (h2Var2 != null) {
                    cursor.registerDataSetObserver(h2Var2);
                }
                this.f9626v = cursor.getColumnIndexOrThrow("_id");
                this.f9623s = true;
                notifyDataSetChanged();
            } else {
                this.f9626v = -1;
                this.f9623s = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    public abstract View d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f9623s || (cursor = this.f9625u) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i9, View view, ViewGroup viewGroup) {
        if (!this.f9623s) {
            return null;
        }
        this.f9625u.moveToPosition(i9);
        if (view == null) {
            m3 m3Var = (m3) this;
            view = m3Var.B.inflate(m3Var.A, viewGroup, false);
        }
        a(view, this.f9625u);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f9629y == null) {
            c cVar = new c();
            cVar.f9630a = this;
            this.f9629y = cVar;
        }
        return this.f9629y;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i9) {
        Cursor cursor;
        if (!this.f9623s || (cursor = this.f9625u) == null) {
            return null;
        }
        cursor.moveToPosition(i9);
        return this.f9625u;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i9) {
        Cursor cursor;
        if (this.f9623s && (cursor = this.f9625u) != null && cursor.moveToPosition(i9)) {
            return this.f9625u.getLong(this.f9626v);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i9, View view, ViewGroup viewGroup) {
        if (!this.f9623s) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f9625u.moveToPosition(i9)) {
            throw new IllegalStateException(a2.a.k("couldn't move cursor to position ", i9));
        }
        if (view == null) {
            view = d(viewGroup);
        }
        a(view, this.f9625u);
        return view;
    }
}
