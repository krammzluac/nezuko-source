// [reconstructed] Original obfuscated name: androidx.recyclerview.widget.h1
// [reconstructed] Recovered name: recovered.androidx.recyclerview.widget.RecyclerViewViewHolder (confidence: Tinggi)
// [reconstructed] Evidence: field `itemView`, string `itemView may not be null`, `isRecyclable decremented below 0`
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class RecyclerViewViewHolder {
    static final int FLAG_ADAPTER_FULLUPDATE = 1024;
    static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
    static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
    static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
    static final int FLAG_BOUND = 1;
    static final int FLAG_IGNORE = 128;
    static final int FLAG_INVALID = 4;
    static final int FLAG_MOVED = 2048;
    static final int FLAG_NOT_RECYCLABLE = 16;
    static final int FLAG_REMOVED = 8;
    static final int FLAG_RETURNED_FROM_SCRAP = 32;
    static final int FLAG_TMP_DETACHED = 256;
    static final int FLAG_UPDATE = 2;
    private static final List<Object> FULLUPDATE_PAYLOADS = Collections.emptyList();
    static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;
    public final View itemView;
    int mFlags;
    WeakReference<RecyclerView> mNestedRecyclerView;
    RecyclerView mOwnerRecyclerView;
    int mPosition = PENDING_ACCESSIBILITY_STATE_NOT_SET;
    int mOldPosition = PENDING_ACCESSIBILITY_STATE_NOT_SET;
    long mItemId = -1;
    int mItemViewType = PENDING_ACCESSIBILITY_STATE_NOT_SET;
    int mPreLayoutPosition = PENDING_ACCESSIBILITY_STATE_NOT_SET;
    h1 mShadowedHolder = null;
    h1 mShadowingHolder = null;
    List<Object> mPayloads = null;
    List<Object> mUnmodifiedPayloads = null;
    private int mIsRecyclableCount = 0;
    y0 mScrapContainer = null;
    boolean mInChangeScrap = false;
    private int mWasImportantForAccessibilityBeforeHidden = 0;
    int mPendingAccessibilityState = PENDING_ACCESSIBILITY_STATE_NOT_SET;

    public RecyclerViewViewHolder(View view) {
        if (view == null) {
            throw new IllegalArgumentException("itemView may not be null");
        }
        this.itemView = view;
    }

    public void addChangePayload(Object obj) {
        if (obj == null) {
            addFlags(FLAG_ADAPTER_FULLUPDATE);
            return;
        }
        if ((FLAG_ADAPTER_FULLUPDATE & this.mFlags) == 0) {
            if (this.mPayloads == null) {
                ArrayList arrayList = new ArrayList();
                this.mPayloads = arrayList;
                this.mUnmodifiedPayloads = Collectionrecovered.s.CoroutineGestureSlider2nmodifiableList(arrayList);
            }
            this.mPayloads.add(obj);
        }
    }

    public void addFlags(int i9) {
        this.mFlags = i9 | this.mFlags;
    }

    public void clearOldPosition() {
        this.mOldPosition = PENDING_ACCESSIBILITY_STATE_NOT_SET;
        this.mPreLayoutPosition = PENDING_ACCESSIBILITY_STATE_NOT_SET;
    }

    public void clearPayload() {
        List<Object> list = this.mPayloads;
        if (list != null) {
            list.clear();
        }
        this.mFlags &= -1025;
    }

    public void clearReturnedFromScrapFlag() {
        this.mFlags &= -33;
    }

    public void clearTmpDetachFlag() {
        this.mFlags &= -257;
    }

    public boolean doesTransientStatePreventRecycling() {
        if ((this.mFlags & FLAG_NOT_RECYCLABLE) == 0) {
            View view = this.itemView;
            WeakHashMap weakHashMap = r2.y0.f7923a;
            if (r2.h0.i(view)) {
                return true;
            }
        }
        return false;
    }

    public void flagRemovedAndOffsetPosition(int i9, int i10, boolean z) {
        addFlags(8);
        offsetPosition(i10, z);
        this.mPosition = i9;
    }

    public final int getAdapterPosition() {
        RecyclerView recyclerView = this.mOwnerRecyclerView;
        return recyclerView == null ? PENDING_ACCESSIBILITY_STATE_NOT_SET : recyclerView.F(this);
    }

    public final long getItemId() {
        return this.mItemId;
    }

    public final int getItemViewType() {
        return this.mItemViewType;
    }

    public final int getLayoutPosition() {
        int i9 = this.mPreLayoutPosition;
        return i9 == PENDING_ACCESSIBILITY_STATE_NOT_SET ? this.mPosition : i9;
    }

    public final int getOldPosition() {
        return this.mOldPosition;
    }

    @Deprecated
    public final int getPosition() {
        int i9 = this.mPreLayoutPosition;
        return i9 == PENDING_ACCESSIBILITY_STATE_NOT_SET ? this.mPosition : i9;
    }

    public List<Object> getUnmodifiedPayloads() {
        if ((this.mFlags & FLAG_ADAPTER_FULLUPDATE) != 0) {
            return FULLUPDATE_PAYLOADS;
        }
        List<Object> list = this.mPayloads;
        return (list == null || list.size() == 0) ? FULLUPDATE_PAYLOADS : this.mUnmodifiedPayloads;
    }

    public boolean hasAnyOfTheFlags(int i9) {
        return (i9 & this.mFlags) != 0;
    }

    public boolean isAdapterPositionUnknown() {
        return (this.mFlags & FLAG_ADAPTER_POSITION_UNKNOWN) != 0 || isInvalid();
    }

    public boolean isAttachedToTransitionOverlay() {
        return (this.itemView.getParent() == null || this.itemView.getParent() == this.mOwnerRecyclerView) ? false : true;
    }

    public boolean isBound() {
        return (this.mFlags & FLAG_BOUND) != 0;
    }

    public boolean isInvalid() {
        return (this.mFlags & FLAG_INVALID) != 0;
    }

    public final boolean isRecyclable() {
        if ((this.mFlags & FLAG_NOT_RECYCLABLE) == 0) {
            View view = this.itemView;
            WeakHashMap weakHashMap = r2.y0.f7923a;
            if (!r2.h0.i(view)) {
                return true;
            }
        }
        return false;
    }

    public boolean isRemoved() {
        return (this.mFlags & 8) != 0;
    }

    public boolean isScrap() {
        return this.mScrapContainer != null;
    }

    public boolean isTmpDetached() {
        return (this.mFlags & FLAG_TMP_DETACHED) != 0;
    }

    public boolean isUpdated() {
        return (this.mFlags & FLAG_UPDATE) != 0;
    }

    public boolean needsUpdate() {
        return (this.mFlags & FLAG_UPDATE) != 0;
    }

    public void offsetPosition(int i9, boolean z) {
        if (this.mOldPosition == PENDING_ACCESSIBILITY_STATE_NOT_SET) {
            this.mOldPosition = this.mPosition;
        }
        if (this.mPreLayoutPosition == PENDING_ACCESSIBILITY_STATE_NOT_SET) {
            this.mPreLayoutPosition = this.mPosition;
        }
        if (z) {
            this.mPreLayoutPosition += i9;
        }
        this.mPosition += i9;
        if (this.itemView.getLayoutParams() != null) {
            ((s0) this.itemView.getLayoutParams()).f1907c = true;
        }
    }

    public void onEnteredHiddenState(RecyclerView recyclerView) {
        int i9 = this.mPendingAccessibilityState;
        if (i9 != PENDING_ACCESSIBILITY_STATE_NOT_SET) {
            this.mWasImportantForAccessibilityBeforeHidden = i9;
        } else {
            View view = this.itemView;
            WeakHashMap weakHashMap = r2.y0.f7923a;
            this.mWasImportantForAccessibilityBeforeHidden = r2.h0.c(view);
        }
        if (recyclerView.M()) {
            this.mPendingAccessibilityState = FLAG_INVALID;
            recyclerView.J0.add(this);
        } else {
            View view2 = this.itemView;
            WeakHashMap weakHashMap2 = r2.y0.f7923a;
            r2.h0.s(view2, FLAG_INVALID);
        }
    }

    public void onLeftHiddenState(RecyclerView recyclerView) {
        int i9 = this.mWasImportantForAccessibilityBeforeHidden;
        if (recyclerView.M()) {
            this.mPendingAccessibilityState = i9;
            recyclerView.J0.add(this);
        } else {
            View view = this.itemView;
            WeakHashMap weakHashMap = r2.y0.f7923a;
            r2.h0.s(view, i9);
        }
        this.mWasImportantForAccessibilityBeforeHidden = 0;
    }

    public void resetInternal() {
        this.mFlags = 0;
        this.mPosition = PENDING_ACCESSIBILITY_STATE_NOT_SET;
        this.mOldPosition = PENDING_ACCESSIBILITY_STATE_NOT_SET;
        this.mItemId = -1L;
        this.mPreLayoutPosition = PENDING_ACCESSIBILITY_STATE_NOT_SET;
        this.mIsRecyclableCount = 0;
        this.mShadowedHolder = null;
        this.mShadowingHolder = null;
        clearPayload();
        this.mWasImportantForAccessibilityBeforeHidden = 0;
        this.mPendingAccessibilityState = PENDING_ACCESSIBILITY_STATE_NOT_SET;
        RecyclerView.j(this);
    }

    public void saveOldPosition() {
        if (this.mOldPosition == PENDING_ACCESSIBILITY_STATE_NOT_SET) {
            this.mOldPosition = this.mPosition;
        }
    }

    public void setFlags(int i9, int i10) {
        this.mFlags = (i9 & i10) | (this.mFlags & (~i10));
    }

    public final void setIsRecyclable(boolean z) {
        int i9;
        int i10 = this.mIsRecyclableCount;
        int i11 = z ? i10 - FLAG_BOUND : i10 + FLAG_BOUND;
        this.mIsRecyclableCount = i11;
        if (i11 < 0) {
            this.mIsRecyclableCount = 0;
            Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            return;
        }
        if (!z && i11 == FLAG_BOUND) {
            i9 = this.mFlags | FLAG_NOT_RECYCLABLE;
        } else if (!z || i11 != 0) {
            return;
        } else {
            i9 = this.mFlags & (-17);
        }
        this.mFlags = i9;
    }

    public void setScrapContainer(y0 y0Var, boolean z) {
        this.mScrapContainer = y0Var;
        this.mInChangeScrap = z;
    }

    public boolean shouldBeKeptAsChild() {
        return (this.mFlags & FLAG_NOT_RECYCLABLE) != 0;
    }

    public boolean shouldIgnore() {
        return (this.mFlags & FLAG_IGNORE) != 0;
    }

    public void stopIgnoring() {
        this.mFlags &= -129;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
        if (isScrap()) {
            sb.append(" scrap ");
            sb.append(this.mInChangeScrap ? "[changeScrap]" : "[attachedScrap]");
        }
        if (isInvalid()) {
            sb.append(" invalid");
        }
        if (!isBound()) {
            sb.append(" unbound");
        }
        if (needsUpdate()) {
            sb.append(" update");
        }
        if (isRemoved()) {
            sb.append(" removed");
        }
        if (shouldIgnore()) {
            sb.append(" ignored");
        }
        if (isTmpDetached()) {
            sb.append(" tmpDetached");
        }
        if (!isRecyclable()) {
            sb.append(" not recyclable(" + this.mIsRecyclableCount + ")");
        }
        if (isAdapterPositionUnknown()) {
            sb.append(" undefined adapter position");
        }
        if (this.itemView.getParent() == null) {
            sb.append(" no parent");
        }
        sb.append("}");
        return sb.toString();
    }

    public void unScrap() {
        this.mScrapContainer.j(this);
    }

    public boolean wasReturnedFromScrap() {
        return (this.mFlags & FLAG_RETURNED_FROM_SCRAP) != 0;
    }
}
