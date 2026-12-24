package h;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class f extends ContextWrapper {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Configuration f4721f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f4723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f4724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Configuration f4725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f4726e;

    public f(Context context, int i9) {
        super(context);
        this.f4722a = i9;
    }

    public final void a(Configuration configuration) {
        if (this.f4726e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f4725d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f4725d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f4723b == null) {
            this.f4723b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f4723b.setTo(theme);
            }
        }
        this.f4723b.applyStyle(this.f4722a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources resources;
        if (this.f4726e == null) {
            Configuration configuration = this.f4725d;
            if (configuration == null) {
                resources = super.getResources();
            } else {
                if (Build.VERSION.SDK_INT >= 26) {
                    if (f4721f == null) {
                        Configuration configuration2 = new Configuration();
                        configuration2.fontScale = 0.0f;
                        f4721f = configuration2;
                    }
                    if (configuration.equals(f4721f)) {
                        resources = super.getResources();
                    }
                }
                resources = e.a(this, this.f4725d).getResources();
            }
            this.f4726e = resources;
        }
        return this.f4726e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f4724c == null) {
            this.f4724c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f4724c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f4723b;
        if (theme != null) {
            return theme;
        }
        if (this.f4722a == 0) {
            this.f4722a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f4723b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i9) {
        if (this.f4722a != i9) {
            this.f4722a = i9;
            b();
        }
    }
}
