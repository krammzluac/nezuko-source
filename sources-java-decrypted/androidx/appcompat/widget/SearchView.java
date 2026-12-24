package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import com.nezukosamp.game.R;
import d.e;
import j.a3;
import j.b3;
import j.c2;
import j.c3;
import j.d3;
import j.e2;
import j.e3;
import j.f3;
import j.g3;
import j.h3;
import j.j3;
import j.k3;
import j.m3;
import j.q;
import j.y2;
import j.z2;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import r2.h0;
import r2.y0;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends c2 implements h.d {

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final h3 f654y0;
    public final SearchAutoComplete H;
    public final View I;
    public final View J;
    public final View K;
    public final ImageView L;
    public final ImageView M;
    public final ImageView N;
    public final ImageView O;
    public final View P;
    public k3 Q;
    public final Rect R;
    public final Rect S;
    public final int[] T;
    public final int[] U;
    public final ImageView V;
    public final Drawable W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f655a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f656b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Intent f657c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Intent f658d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final CharSequence f659e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public View.OnFocusChangeListener f660f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public View.OnClickListener f661g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f662h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f663i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public w2.a f664j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f665k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public CharSequence f666l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f667m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f668n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f669o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f670p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public CharSequence f671q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f672r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f673s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public SearchableInfo f674t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public Bundle f675u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final z2 f676v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final z2 f677w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final WeakHashMap f678x0;

    public static class SearchAutoComplete extends q {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f679w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public SearchView f680x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f681y;
        public final d z;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.z = new d(this);
            this.f679w = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i9 = configuration.screenWidthDp;
            int i10 = configuration.screenHeightDp;
            if (i9 >= 960 && i10 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i9 < 600) {
                return (i9 < 640 || i10 < 480) ? 160 : 192;
            }
            return 192;
        }

        public final void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                c.b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            h3 h3Var = SearchView.f654y0;
            h3Var.getClass();
            h3.a();
            Method method = h3Var.f5369c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.f679w <= 0 || super.enoughToFilter();
        }

        @Override // j.q, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f681y) {
                d dVar = this.z;
                removeCallbacks(dVar);
                post(dVar);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z, int i9, Rect rect) {
            super.onFocusChanged(z, i9, rect);
            SearchView searchView = this.f680x;
            searchView.y(searchView.f663i0);
            searchView.post(searchView.f676v0);
            if (searchView.H.hasFocus()) {
                searchView.n();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i9, KeyEvent keyEvent) {
            if (i9 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f680x.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i9, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (z && this.f680x.hasFocus() && getVisibility() == 0) {
                this.f681y = true;
                Context context = getContext();
                h3 h3Var = SearchView.f654y0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            d dVar = this.z;
            if (!z) {
                this.f681y = false;
                removeCallbacks(dVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f681y = true;
                    return;
                }
                this.f681y = false;
                removeCallbacks(dVar);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f680x = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i9) {
            super.setThreshold(i9);
            this.f679w = i9;
        }
    }

    static {
        h3 h3Var = null;
        if (Build.VERSION.SDK_INT < 29) {
            h3 h3Var2 = new h3();
            h3Var2.f5367a = null;
            h3Var2.f5368b = null;
            h3Var2.f5369c = null;
            h3.a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                h3Var2.f5367a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                h3Var2.f5368b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                h3Var2.f5369c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
            h3Var = h3Var2;
        }
        f654y0 = h3Var;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.H;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // h.d
    public final void b() {
        if (this.f672r0) {
            return;
        }
        this.f672r0 = true;
        SearchAutoComplete searchAutoComplete = this.H;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.f673s0 = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f668n0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.H;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.f668n0 = false;
    }

    @Override // h.d
    public final void d() {
        SearchAutoComplete searchAutoComplete = this.H;
        searchAutoComplete.setText("");
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.f671q0 = "";
        clearFocus();
        y(true);
        searchAutoComplete.setImeOptions(this.f673s0);
        this.f672r0 = false;
    }

    public int getImeOptions() {
        return this.H.getImeOptions();
    }

    public int getInputType() {
        return this.H.getInputType();
    }

    public int getMaxWidth() {
        return this.f669o0;
    }

    public CharSequence getQuery() {
        return this.H.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f666l0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f674t0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f659e0 : getContext().getText(this.f674t0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f656b0;
    }

    public int getSuggestionRowLayout() {
        return this.f655a0;
    }

    public w2.a getSuggestionsAdapter() {
        return this.f664j0;
    }

    public final Intent l(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f671q0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f675u0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f674t0.getSearchActivity());
        return intent;
    }

    public final Intent m(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f675u0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void n() {
        int i9 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.H;
        if (i9 >= 29) {
            c.a(searchAutoComplete);
            return;
        }
        h3 h3Var = f654y0;
        h3Var.getClass();
        h3.a();
        Method method = h3Var.f5367a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused) {
            }
        }
        h3Var.getClass();
        h3.a();
        Method method2 = h3Var.f5368b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused2) {
            }
        }
    }

    public final void o() {
        SearchAutoComplete searchAutoComplete = this.H;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.f662h0) {
            clearFocus();
            y(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f676v0);
        post(this.f677w0);
        super.onDetachedFromWindow();
    }

    @Override // j.c2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i9, int i10, int i11, int i12) {
        super.onLayout(z, i9, i10, i11, i12);
        if (z) {
            int[] iArr = this.T;
            SearchAutoComplete searchAutoComplete = this.H;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.U;
            getLocationInWindow(iArr2);
            int i13 = iArr[1] - iArr2[1];
            int i14 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i14;
            int height = searchAutoComplete.getHeight() + i13;
            Rect rect = this.R;
            rect.set(i14, i13, width, height);
            int i15 = rect.left;
            int i16 = rect.right;
            int i17 = i12 - i10;
            Rect rect2 = this.S;
            rect2.set(i15, 0, i16, i17);
            k3 k3Var = this.Q;
            if (k3Var == null) {
                k3 k3Var2 = new k3(rect2, rect, searchAutoComplete);
                this.Q = k3Var2;
                setTouchDelegate(k3Var2);
            } else {
                k3Var.f5388b.set(rect2);
                Rect rect3 = k3Var.f5390d;
                rect3.set(rect2);
                int i18 = -k3Var.f5391e;
                rect3.inset(i18, i18);
                k3Var.f5389c.set(rect);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    @Override // j.c2, android.view.View
    public final void onMeasure(int i9, int i10) {
        int preferredWidth;
        int mode;
        int size;
        if (this.f663i0) {
            super.onMeasure(i9, i10);
            return;
        }
        int mode2 = View.MeasureSpec.getMode(i9);
        int size2 = View.MeasureSpec.getSize(i9);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                size2 = this.f669o0;
                if (size2 <= 0) {
                    size2 = getPreferredWidth();
                }
            } else if (mode2 == 1073741824 && (preferredWidth = this.f669o0) > 0) {
            }
            mode = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
            if (mode != Integer.MIN_VALUE) {
                size = Math.min(getPreferredHeight(), size);
            } else if (mode == 0) {
                size = getPreferredHeight();
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        }
        preferredWidth = this.f669o0;
        if (preferredWidth <= 0) {
            preferredWidth = getPreferredWidth();
        }
        size2 = Math.min(preferredWidth, size2);
        mode = View.MeasureSpec.getMode(i10);
        size = View.MeasureSpec.getSize(i10);
        if (mode != Integer.MIN_VALUE) {
            size = Math.min(getPreferredHeight(), size);
        } else if (mode == 0) {
            size = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof j3)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        j3 j3Var = (j3) parcelable;
        super.onRestoreInstanceState(j3Var.f10743s);
        y(j3Var.f5378u);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        j3 j3Var = new j3(super.onSaveInstanceState());
        j3Var.f5378u = this.f663i0;
        return j3Var;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        post(this.f676v0);
    }

    public final void p(int i9) {
        int position;
        String strH;
        Cursor cursor = this.f664j0.f9625u;
        if (cursor != null && cursor.moveToPosition(i9)) {
            Intent intentL = null;
            try {
                int i10 = m3.P;
                String strH2 = m3.h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strH2 == null) {
                    strH2 = this.f674t0.getSuggestIntentAction();
                }
                if (strH2 == null) {
                    strH2 = "android.intent.action.SEARCH";
                }
                String strH3 = m3.h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strH3 == null) {
                    strH3 = this.f674t0.getSuggestIntentData();
                }
                if (strH3 != null && (strH = m3.h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strH3 = strH3 + "/" + Uri.encode(strH);
                }
                intentL = l(strH2, strH3 == null ? null : Uri.parse(strH3), m3.h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), m3.h(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e9) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e9);
            }
            if (intentL != null) {
                try {
                    getContext().startActivity(intentL);
                } catch (RuntimeException e10) {
                    Log.e("SearchView", "Failed launch activity: " + intentL, e10);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.H;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void q(int i9) {
        String strC;
        Editable text = this.H.getText();
        Cursor cursor = this.f664j0.f9625u;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i9) || (strC = this.f664j0.c(cursor)) == null) {
            setQuery(text);
        } else {
            setQuery(strC);
        }
    }

    public final void r(CharSequence charSequence) {
        setQuery(charSequence);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i9, Rect rect) {
        if (this.f668n0 || !isFocusable()) {
            return false;
        }
        if (this.f663i0) {
            return super.requestFocus(i9, rect);
        }
        boolean zRequestFocus = this.H.requestFocus(i9, rect);
        if (zRequestFocus) {
            y(false);
        }
        return zRequestFocus;
    }

    public final void s() {
        SearchAutoComplete searchAutoComplete = this.H;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f674t0 != null) {
            getContext().startActivity(l("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public void setAppSearchData(Bundle bundle) {
        this.f675u0 = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            o();
            return;
        }
        y(false);
        SearchAutoComplete searchAutoComplete = this.H;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f661g0;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.f662h0 == z) {
            return;
        }
        this.f662h0 = z;
        y(z);
        v();
    }

    public void setImeOptions(int i9) {
        this.H.setImeOptions(i9);
    }

    public void setInputType(int i9) {
        this.H.setInputType(i9);
    }

    public void setMaxWidth(int i9) {
        this.f669o0 = i9;
        requestLayout();
    }

    public void setOnCloseListener(e3 e3Var) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f660f0 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(f3 f3Var) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f661g0 = onClickListener;
    }

    public void setOnSuggestionListener(g3 g3Var) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f666l0 = charSequence;
        v();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.f667m0 = z;
        w2.a aVar = this.f664j0;
        if (aVar instanceof m3) {
            ((m3) aVar).H = z ? 2 : 1;
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f674t0 = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.H;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.f674t0.getImeOptions());
            int inputType = this.f674t0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f674t0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            w2.a aVar = this.f664j0;
            if (aVar != null) {
                aVar.b(null);
            }
            if (this.f674t0.getSuggestAuthority() != null) {
                m3 m3Var = new m3(getContext(), this, this.f674t0, this.f678x0);
                this.f664j0 = m3Var;
                searchAutoComplete.setAdapter(m3Var);
                ((m3) this.f664j0).H = this.f667m0 ? 2 : 1;
            }
            v();
        }
        SearchableInfo searchableInfo2 = this.f674t0;
        boolean z = false;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f674t0.getVoiceSearchLaunchWebSearch()) {
                intent = this.f657c0;
            } else if (this.f674t0.getVoiceSearchLaunchRecognizer()) {
                intent = this.f658d0;
            }
            if (intent != null) {
                z = getContext().getPackageManager().resolveActivity(intent, 65536) != null;
            }
        }
        this.f670p0 = z;
        if (z) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        y(this.f663i0);
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.f665k0 = z;
        y(this.f663i0);
    }

    public void setSuggestionsAdapter(w2.a aVar) {
        this.f664j0 = aVar;
        this.H.setAdapter(aVar);
    }

    public final void t() {
        boolean z = true;
        boolean z8 = !TextUtils.isEmpty(this.H.getText());
        if (!z8 && (!this.f662h0 || this.f672r0)) {
            z = false;
        }
        int i9 = z ? 0 : 8;
        ImageView imageView = this.N;
        imageView.setVisibility(i9);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(z8 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public final void u() {
        int[] iArr = this.H.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.J.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.K.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void v() {
        Drawable drawable;
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z = this.f662h0;
        SearchAutoComplete searchAutoComplete = this.H;
        CharSequence charSequence2 = charSequence;
        if (z && (drawable = this.W) != null) {
            charSequence2 = charSequence;
            int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(charSequence);
            charSequence2 = spannableStringBuilder;
        }
        charSequence2 = charSequence;
        searchAutoComplete.setHint(charSequence2);
    }

    public final void w() {
        this.K.setVisibility(((this.f665k0 || this.f670p0) && !this.f663i0 && (this.M.getVisibility() == 0 || this.O.getVisibility() == 0)) ? 0 : 8);
    }

    public final void x(boolean z) {
        boolean z8 = this.f665k0;
        this.M.setVisibility((!z8 || !(z8 || this.f670p0) || this.f663i0 || !hasFocus() || (!z && this.f670p0)) ? 8 : 0);
    }

    public final void y(boolean z) {
        this.f663i0 = z;
        int i9 = 8;
        int i10 = z ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.H.getText());
        this.L.setVisibility(i10);
        x(!zIsEmpty);
        this.I.setVisibility(z ? 8 : 0);
        ImageView imageView = this.V;
        imageView.setVisibility((imageView.getDrawable() == null || this.f662h0) ? 8 : 0);
        t();
        if (this.f670p0 && !this.f663i0 && zIsEmpty) {
            this.M.setVisibility(8);
            i9 = 0;
        }
        this.O.setVisibility(i9);
        w();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.R = new Rect();
        this.S = new Rect();
        this.T = new int[2];
        this.U = new int[2];
        int i10 = 0;
        this.f676v0 = new z2(this, i10);
        this.f677w0 = new z2(this, 1);
        this.f678x0 = new WeakHashMap();
        a aVar = new a(this);
        b bVar = new b(this);
        c3 c3Var = new c3(this);
        d3 d3Var = new d3(this, i10);
        e2 e2Var = new e2(1, this);
        y2 y2Var = new y2(this, 0);
        int[] iArr = c.a.f2373u;
        e eVar = new e(context, context.obtainStyledAttributes(attributeSet, iArr, i9, 0));
        y0.o(this, context, iArr, attributeSet, (TypedArray) eVar.f3640u, i9);
        LayoutInflater.from(context).inflate(eVar.s(17, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.H = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.I = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.J = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.K = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.L = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.M = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.N = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.O = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.V = imageView5;
        h0.q(viewFindViewById, eVar.m(18));
        h0.q(viewFindViewById2, eVar.m(23));
        imageView.setImageDrawable(eVar.m(21));
        imageView2.setImageDrawable(eVar.m(13));
        imageView3.setImageDrawable(eVar.m(10));
        imageView4.setImageDrawable(eVar.m(26));
        imageView5.setImageDrawable(eVar.m(21));
        this.W = eVar.m(20);
        q4.a.A0(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.f655a0 = eVar.s(24, R.layout.abc_search_dropdown_item_icons_2line);
        this.f656b0 = eVar.s(11, 0);
        imageView.setOnClickListener(aVar);
        imageView3.setOnClickListener(aVar);
        imageView2.setOnClickListener(aVar);
        imageView4.setOnClickListener(aVar);
        searchAutoComplete.setOnClickListener(aVar);
        searchAutoComplete.addTextChangedListener(y2Var);
        searchAutoComplete.setOnEditorActionListener(c3Var);
        searchAutoComplete.setOnItemClickListener(d3Var);
        searchAutoComplete.setOnItemSelectedListener(e2Var);
        searchAutoComplete.setOnKeyListener(bVar);
        searchAutoComplete.setOnFocusChangeListener(new a3(this));
        setIconifiedByDefault(eVar.i(16, true));
        int iL = eVar.l(2, -1);
        if (iL != -1) {
            setMaxWidth(iL);
        }
        this.f659e0 = eVar.u(12);
        this.f666l0 = eVar.u(19);
        int iQ = eVar.q(6, -1);
        if (iQ != -1) {
            setImeOptions(iQ);
        }
        int iQ2 = eVar.q(5, -1);
        if (iQ2 != -1) {
            setInputType(iQ2);
        }
        setFocusable(eVar.i(1, true));
        eVar.z();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f657c0 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f658d0 = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.P = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new b3(0, this));
        }
        y(this.f662h0);
        v();
    }
}
