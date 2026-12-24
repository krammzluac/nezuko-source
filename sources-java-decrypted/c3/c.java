package c3;

import android.text.Editable;
import androidx.emoji2.text.z;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f2694a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile c f2695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class f2696c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f2696c;
        return cls != null ? new z(cls, charSequence) : super.newEditable(charSequence);
    }
}
