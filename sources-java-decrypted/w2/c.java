package w2;

import android.database.Cursor;
import android.util.Log;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;
import j.m3;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Filter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f9630a;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return ((m3) this.f9630a).c((Cursor) obj);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        String string;
        Cursor cursorG;
        m3 m3Var = (m3) this.f9630a;
        if (charSequence == null) {
            string = "";
        } else {
            m3Var.getClass();
            string = charSequence.toString();
        }
        SearchView searchView = m3Var.C;
        if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
            try {
                cursorG = m3Var.g(m3Var.D, string);
                if (cursorG != null) {
                    cursorG.getCount();
                } else {
                    cursorG = null;
                }
            } catch (RuntimeException e9) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e9);
            }
        } else {
            cursorG = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorG != null) {
            filterResults.count = cursorG.getCount();
            filterResults.values = cursorG;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        b bVar = this.f9630a;
        Cursor cursor = ((a) bVar).f9625u;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((m3) bVar).b((Cursor) obj);
    }
}
