// [reconstructed] Original obfuscated name: androidx.recyclerview.widget.g0
// [reconstructed] Recovered name: androidx.recyclerview.widget.RecyclerView_Adapter (confidence: Tinggi)
// [reconstructed] Evidence: method `onCreateViewHolder/onBindViewHolder/getItemCount/notifyItemInserted...`, string `RV OnBindView`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.recyclerview.widget;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class RecyclerView_Adapter {
    private final h0 mObservable = new h0();
    private boolean mHasStableIds = false;

    public final void bindViewHolder(h1 h1Var, int i9) {
        h1Var.mPosition = i9;
        if (hasStableIds()) {
            h1Var.mItemId = getItemId(i9);
        }
        h1Vaandroidx.compose.foundation.BorderStrokeetFlags(1, 519);
        int i10 = n2.g.f6682a;
        n2.f.a("RV OnBindView");
        onBindViewHolder(h1Var, i9, h1Var.getUnmodifiedPayloads());
        h1Var.clearPayload();
        ViewGroup.LayoutParams layoutParams = h1Var.itemView.getLayoutParams();
        if (layoutParams instanceof s0) {
            ((s0) layoutParams).f1907c = true;
        }
        n2.f.b();
    }

    public final h1 createViewHolder(ViewGroup viewGroup, int i9) {
        try {
            int i10 = n2.g.f6682a;
            n2.f.a("RV CreateView");
            h1 h1VarOnCreateViewHolder = onCreateViewHolder(viewGroup, i9);
            if (h1VarOnCreateViewHolder.itemView.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            h1VarOnCreateViewHolder.mItemViewType = i9;
            n2.f.b();
            return h1VarOnCreateViewHolder;
        } catch (Throwable th) {
            int i11 = n2.g.f6682a;
            n2.f.b();
            throw th;
        }
    }

    public abstract int getItemCount();

    public long getItemId(int i9) {
        return -1L;
    }

    public int getItemViewType(int i9) {
        return 0;
    }

    public final boolean hasObservers() {
        return this.mObservable.a();
    }

    public final boolean hasStableIds() {
        return this.mHasStableIds;
    }

    public final void notifyDataSetChanged() {
        this.mObservable.b();
    }

    public final void notifyItemChanged(int i9) {
        this.mObservable.d(i9, 1, null);
    }

    public final void notifyItemInserted(int i9) {
        this.mObservable.e(i9, 1);
    }

    public final void notifyItemMoved(int i9, int i10) {
        this.mObservable.c(i9, i10);
    }

    public final void notifyItemRangeChanged(int i9, int i10) {
        this.mObservable.d(i9, i10, null);
    }

    public final void notifyItemRangeInserted(int i9, int i10) {
        this.mObservable.e(i9, i10);
    }

    public final void notifyItemRangeRemoved(int i9, int i10) {
        this.mObservable.f(i9, i10);
    }

    public final void notifyItemRemoved(int i9) {
        this.mObservable.f(i9, 1);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public abstract void onBindViewHolder(h1 h1Var, int i9);

    public void onBindViewHolder(h1 h1Var, int i9, List<Object> list) {
        onBindViewHolder(h1Var, i9);
    }

    public abstract h1 onCreateViewHolder(ViewGroup viewGroup, int i9);

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public boolean onFailedToRecycleView(h1 h1Var) {
        return false;
    }

    public void onViewAttachedToWindow(h1 h1Var) {
    }

    public void onViewDetachedFromWindow(h1 h1Var) {
    }

    public void onViewRecycled(h1 h1Var) {
    }

    public void registerAdapterDataObserver(i0 i0Var) {
        this.mObservable.registerObserver(i0Var);
    }

    public void setHasStableIds(boolean z) {
        if (hasObservers()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.mHasStableIds = z;
    }

    public void unregisterAdapterDataObserver(i0 i0Var) {
        this.mObservable.unregisterObserver(i0Var);
    }

    public final void notifyItemChanged(int i9, Object obj) {
        this.mObservable.d(i9, 1, obj);
    }

    public final void notifyItemRangeChanged(int i9, int i10, Object obj) {
        this.mObservable.d(i9, i10, obj);
    }
}
