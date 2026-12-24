package k3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
@m0("activity")
public class c extends n0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f5951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Activity f5952d;

    public c(Context context) {
        v4.d.m(context, "context");
        this.f5951c = context;
        for (Object obj : q7.j.y(context, b.f5941t)) {
            if (((Context) obj) instanceof Activity) {
                this.f5952d = (Activity) obj;
            }
        }
        obj = null;
        this.f5952d = (Activity) obj;
    }

    @Override // k3.n0
    public final w a() {
        return new a(this);
    }

    @Override // k3.n0
    public final w c(w wVar, Bundle bundle, c0 c0Var) {
        Intent intent;
        int intExtra;
        a aVar = (a) wVar;
        if (aVar.C == null) {
            throw new IllegalStateException(("Destination " + aVar.z + " does not have an Intent set.").toString());
        }
        Intent intent2 = new Intent(aVar.C);
        if (bundle != null) {
            intent2.putExtras(bundle);
            String str = aVar.D;
            if (str != null && str.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(str);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    if (!bundle.containsKey(strGroup)) {
                        throw new IllegalArgumentException("Could not find " + strGroup + " in " + bundle + " to fill data pattern " + str);
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    stringBuffer.append(Uri.encode(String.valueOf(bundle.get(strGroup))));
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        Activity activity = this.f5952d;
        if (activity == null) {
            intent2.addFlags(268435456);
        }
        if (c0Var != null && c0Var.f5953a) {
            intent2.addFlags(536870912);
        }
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", aVar.z);
        Context context = this.f5951c;
        Resources resources = context.getResources();
        if (c0Var != null) {
            int i9 = c0Var.f5960h;
            int i10 = c0Var.f5961i;
            if ((i9 <= 0 || !v4.d.c(resources.getResourceTypeName(i9), "animator")) && (i10 <= 0 || !v4.d.c(resources.getResourceTypeName(i10), "animator"))) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", i9);
                intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", i10);
            } else {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring popEnter resource " + resources.getResourceName(i9) + " and popExit resource " + resources.getResourceName(i10) + " when launching " + aVar);
            }
        }
        context.startActivity(intent2);
        if (c0Var == null || activity == null) {
            return null;
        }
        int i11 = c0Var.f5958f;
        int i12 = c0Var.f5959g;
        if ((i11 <= 0 || !v4.d.c(resources.getResourceTypeName(i11), "animator")) && (i12 <= 0 || !v4.d.c(resources.getResourceTypeName(i12), "animator"))) {
            if (i11 < 0 && i12 < 0) {
                return null;
            }
            if (i11 < 0) {
                i11 = 0;
            }
            activity.overridePendingTransition(i11, i12 >= 0 ? i12 : 0);
            return null;
        }
        Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring enter resource " + resources.getResourceName(i11) + " and exit resource " + resources.getResourceName(i12) + "when launching " + aVar);
        return null;
    }

    @Override // k3.n0
    public final boolean i() {
        Activity activity = this.f5952d;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
