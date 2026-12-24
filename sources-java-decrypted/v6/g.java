package v6;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.StrictMode;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.u;
import androidx.recyclerview.widget.g0;
import androidx.recyclerview.widget.h1;
import androidx.recyclerview.widget.p0;
import com.arizona.game.GTASA;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.textview.MaterialTextView;
import com.nezukosamp.game.R;
import d.i;
import j2.m;
import java.net.DatagramSocket;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class g extends g0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Activity f9283s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public List f9284t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f9285u;

    public g(u uVar, List list, boolean z) {
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
        this.f9283s = uVar;
        this.f9284t = list;
        this.f9285u = z;
    }

    public final boolean a(int i9, String str) {
        try {
            String str2 = str.split(r6.":")[0];
            String str3 = str.split(r6.":")[1];
            x6.b bVar = new x6.b(Integer.parseInt(str3), str2);
            if (!bVar.d()) {
                return false;
            }
            String[] strArrB = bVar.b();
            String str4 = strArrB[0];
            String str5 = strArrB[1];
            int i10 = 2;
            String str6 = strArrB[2];
            String str7 = strArrB[3];
            String str8 = strArrB[4];
            String str9 = strArrB[5];
            if (str7.replace(r6." ", r6."").equals(r6."")) {
                return false;
            }
            this.f9284t.set(i9, new x6.c(str7, str2, str3, str4, str8, str5, str6, str9));
            this.f9283s.runOnUiThread(new m(i9, i10, this));
            DatagramSocket datagramSocket = bVar.f10605a;
            if (datagramSocket != null) {
                datagramSocket.close();
            }
        } catch (Exception e9) {
            Log.e(r6."SAMPQuery", e9.toString());
        }
        return true;
    }

    public final void b() {
        this.f9284t.clear();
        try {
            JSONArray jSONArray = new JSONObject(this.f9285u ? x6.e.g(x6.e.f10631h) : x6.e.i(x6.e.f10632i)).getJSONArray(r6."servers");
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i9);
                this.f9284t.add(new x6.c(r6."Loading...", jSONObject.getString(r6."host"), jSONObject.getString(r6."port"), r6."0", r6."Mobile / PC", r6."0", r6."0", r6."English"));
            }
        } catch (Exception e9) {
            e9.printStackTrace();
        }
        notifyDataSetChanged();
        for (int i10 = 0; i10 < this.f9284t.size(); i10++) {
            new e(this, i10, ((x6.c) this.f9284t.get(i10)).f10612b + r6.":" + ((x6.c) this.f9284t.get(i10)).f10613c).start();
        }
    }

    @Override // androidx.recyclerview.widget.g0
    public final int getItemCount() {
        return this.f9284t.size();
    }

    @Override // androidx.recyclerview.widget.g0
    public final void onBindViewHolder(h1 h1Var, final int i9) {
        f fVar = (f) h1Var;
        fVar.f9278b.setText(((x6.c) this.f9284t.get(i9)).f10611a);
        fVar.f9279c.setText(r6."Address: " + ((x6.c) this.f9284t.get(i9)).f10612b + r6.":" + ((x6.c) this.f9284t.get(i9)).f10613c);
        boolean zEquals = ((x6.c) this.f9284t.get(i9)).f10614d.equals(r6."0");
        Activity activity = this.f9283s;
        ShapeableImageView shapeableImageView = fVar.f9280d;
        if (zEquals) {
            shapeableImageView.setImageDrawable(activity.getResources().getDrawable(R.drawable.ic_unlocked));
        }
        if (((x6.c) this.f9284t.get(i9)).f10614d.equals(r6."1")) {
            shapeableImageView.setImageDrawable(activity.getResources().getDrawable(R.drawable.ic_locked));
        }
        fVar.f9281e.setText(r6."Gamemode: " + ((x6.c) this.f9284t.get(i9)).f10615e);
        fVar.f9282f.setText(r6."Players: " + ((x6.c) this.f9284t.get(i9)).f10616f + r6." / " + ((x6.c) this.f9284t.get(i9)).f10617g);
        fVar.f9277a.setOnClickListener(new View.OnClickListener() { // from class: v6.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i10;
                final boolean z;
                final int i11 = i9;
                final g gVar = this.f9258s;
                Activity activity2 = gVar.f9283s;
                View viewInflate = activity2.getLayoutInflater().inflate(R.layout.layout_server_info, (ViewGroup) null);
                p0 p0Var = new p0(activity2);
                ((i) p0Var.f1840t).f3679o = viewInflate;
                final d.m mVarA = p0Var.a();
                MaterialTextView materialTextView = (MaterialTextView) viewInflate.findViewById(R.id.server_name);
                MaterialTextView materialTextView2 = (MaterialTextView) viewInflate.findViewById(R.id.server_address);
                MaterialTextView materialTextView3 = (MaterialTextView) viewInflate.findViewById(R.id.server_players);
                MaterialTextView materialTextView4 = (MaterialTextView) viewInflate.findViewById(R.id.server_gamemode);
                MaterialTextView materialTextView5 = (MaterialTextView) viewInflate.findViewById(R.id.server_language);
                final TextInputEditText textInputEditText = (TextInputEditText) viewInflate.findViewById(R.id.nickname_input_text);
                final TextInputEditText textInputEditText2 = (TextInputEditText) viewInflate.findViewById(R.id.password_input_text);
                TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(R.id.password_input);
                MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(R.id.delete_button);
                MaterialButton materialButton2 = (MaterialButton) viewInflate.findViewById(R.id.connect_button);
                textInputEditText.setOnEditorActionListener(new b(0));
                textInputEditText2.setOnEditorActionListener(new b(1));
                String string = activity2.getSharedPreferences(r6."samp_settings", 0).getString(r6."nick_name", r6."");
                String string2 = activity2.getSharedPreferences(r6."samp_server", 0).getString(r6."password", r6."");
                textInputEditText.setText(string);
                textInputEditText2.setText(string2);
                materialTextView.setText(((x6.c) gVar.f9284t.get(i11)).f10611a);
                materialTextView2.setText(r6."Address: " + ((x6.c) gVar.f9284t.get(i11)).f10612b + r6.":" + ((x6.c) gVar.f9284t.get(i11)).f10613c);
                materialTextView3.setText(r6."Players: " + ((x6.c) gVar.f9284t.get(i11)).f10616f + r6." / " + ((x6.c) gVar.f9284t.get(i11)).f10617g);
                StringBuilder sb = new StringBuilder();
                sb.append(r6."Gamemode: ");
                sb.append(((x6.c) gVar.f9284t.get(i11)).f10615e);
                materialTextView4.setText(sb.toString());
                materialTextView5.setText(r6."Language: " + ((x6.c) gVar.f9284t.get(i11)).f10618h);
                if (((x6.c) gVar.f9284t.get(i11)).f10614d.equals(r6."0")) {
                    textInputLayout.setVisibility(8);
                    i10 = 0;
                    z = false;
                } else {
                    i10 = 0;
                    textInputLayout.setVisibility(0);
                    z = true;
                }
                if (gVar.f9285u) {
                    materialButton.setVisibility(8);
                } else {
                    materialButton.setVisibility(i10);
                }
                materialButton.setText(r6."Delete");
                materialButton.setIcon(activity2.getResources().getDrawable(R.drawable.ic_delete));
                materialButton.setOnClickListener(new View.OnClickListener() { // from class: v6.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i12 = i11;
                        d.m mVar = mVarA;
                        g gVar2 = gVar;
                        gVar2.getClass();
                        try {
                            x6.e.c(((x6.c) gVar2.f9284t.get(i12)).f10612b + r6.":" + ((x6.c) gVar2.f9284t.get(i12)).f10613c);
                            Toast.makeText(gVar2.f9283s, r6."Successfully removed server from favorites.", 1).show();
                            mVar.dismiss();
                            gVar2.f9284t.remove(i12);
                            gVar2.notifyItemRemoved(i12);
                        } catch (Exception e9) {
                            e9.printStackTrace();
                        }
                    }
                });
                materialButton2.setOnClickListener(new View.OnClickListener() { // from class: v6.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        g gVar2 = gVar;
                        gVar2.getClass();
                        TextInputEditText textInputEditText3 = textInputEditText;
                        boolean zMatches = textInputEditText3.getText().toString().matches(r6."");
                        Activity activity3 = gVar2.f9283s;
                        if (zMatches) {
                            Toast.makeText(activity3, r6."Please set nickname.", 1).show();
                            return;
                        }
                        mVarA.dismiss();
                        activity3.getSharedPreferences(r6."samp_settings", 0).edit().putString(r6."nick_name", textInputEditText3.getText().toString()).apply();
                        SharedPreferences.Editor editorEdit = activity3.getSharedPreferences(r6."samp_server", 0).edit();
                        String strA = r6."host";
                        List list = gVar2.f9284t;
                        int i12 = i11;
                        editorEdit.putString(strA, ((x6.c) list.get(i12)).f10612b);
                        editorEdit.putString(r6."port", ((x6.c) gVar2.f9284t.get(i12)).f10613c);
                        editorEdit.putString(r6."password", z ? textInputEditText2.getText().toString() : r6."");
                        editorEdit.apply();
                        x6.e.j(activity3);
                        try {
                            Intent intent = new Intent(activity3, (Class<?>) GTASA.class);
                            intent.putExtra(r6."ahahahahadog", r6."getrektkid");
                            activity3.startActivity(intent);
                        } catch (Exception e9) {
                            e9.printStackTrace();
                        }
                    }
                });
                mVarA.show();
            }
        });
    }

    @Override // androidx.recyclerview.widget.g0
    public final h1 onCreateViewHolder(ViewGroup viewGroup, int i9) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_server_item, viewGroup, false);
        f fVar = new f(viewInflate);
        fVar.f9277a = (ConstraintLayout) viewInflate.findViewById(R.id.server_item);
        fVar.f9278b = (MaterialTextView) viewInflate.findViewById(R.id.server_name);
        fVar.f9279c = (MaterialTextView) viewInflate.findViewById(R.id.server_address);
        fVar.f9280d = (ShapeableImageView) viewInflate.findViewById(R.id.server_password);
        fVar.f9281e = (MaterialTextView) viewInflate.findViewById(R.id.server_gamemode);
        fVar.f9282f = (MaterialTextView) viewInflate.findViewById(R.id.server_players);
        return fVar;
    }
}
