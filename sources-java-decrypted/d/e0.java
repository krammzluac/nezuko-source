package d;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements View.OnClickListener {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View f3642s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f3643t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Method f3644u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Context f3645v;

    public e0(View view, String str) {
        this.f3642s = view;
        this.f3643t = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        if (this.f3644u != null) {
            break;
        }
        View view2 = this.f3642s;
        Context context = view2.getContext();
        while (true) {
            String str2 = this.f3643t;
            if (context == null) {
                int id = view2.getId();
                if (id == -1) {
                    str = "";
                } else {
                    str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                }
                throw new IllegalStateException("Could not find method " + str2 + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + view2.getClass() + str);
            }
            try {
                if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                    this.f3644u = method;
                    this.f3645v = context;
                    break;
                }
            } catch (NoSuchMethodException unused) {
            }
            context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
        }
        try {
            this.f3644u.invoke(this.f3645v, view);
        } catch (IllegalAccessException e9) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e9);
        } catch (InvocationTargetException e10) {
            throw new IllegalStateException("Could not execute method for android:onClick", e10);
        }
    }
}
