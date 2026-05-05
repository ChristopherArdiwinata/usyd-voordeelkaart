package t;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class g0 extends RecyclerView.h<a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OTConfiguration f70121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONArray f70122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f70123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s.c0 f70124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f70125h;

    public static class a extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f70126u;

        public a(View view) {
            super(view);
            this.f70126u = (TextView) view.findViewById(ry.d.f66558n6);
        }
    }

    public g0(@NonNull JSONArray jSONArray, @NonNull String str, s.c0 c0Var, OTConfiguration oTConfiguration, @NonNull String str2) {
        this.f70122e = jSONArray;
        this.f70123f = str;
        this.f70124g = c0Var;
        this.f70121d = oTConfiguration;
        this.f70125h = str2;
    }

    public final void B(@NonNull a aVar) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        if (!c.b.n(this.f70124g.f66740g.f66728a.f66789b)) {
            aVar.f70126u.setTextSize(Float.parseFloat(this.f70124g.f66740g.f66728a.f66789b));
        }
        if (!c.b.n(this.f70124g.f66740g.f66729b)) {
            aVar.f70126u.setTextAlignment(Integer.parseInt(this.f70124g.f66740g.f66729b));
        }
        s.m mVar = this.f70124g.f66740g.f66728a;
        TextView textView = aVar.f70126u;
        OTConfiguration oTConfiguration = this.f70121d;
        String str = mVar.f66791d;
        if (!c.b.n(str) && oTConfiguration != null && (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) != null) {
            textView.setTypeface(otTypeFaceMap);
            return;
        }
        int style = mVar.f66790c;
        if (style == -1 && (typeface = textView.getTypeface()) != null) {
            style = typeface.getStyle();
        }
        textView.setTypeface(!c.b.n(mVar.f66788a) ? Typeface.create(mVar.f66788a, style) : Typeface.create(textView.getTypeface(), style));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f70122e.length();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void q(@NonNull RecyclerView.g0 g0Var, int i11) {
        a aVar = (a) g0Var;
        aVar.I(false);
        try {
            aVar.f70126u.setText(this.f70122e.getJSONObject(aVar.k()).getString(OTVendorListMode.GENERAL.equalsIgnoreCase(this.f70125h) ? "Name" : "name"));
            aVar.f70126u.setTextColor(Color.parseColor(this.f70123f));
            TextView textView = aVar.f70126u;
            String str = this.f70123f;
            for (Drawable drawable : textView.getCompoundDrawablesRelative()) {
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN));
                }
            }
            if (this.f70124g != null) {
                B(aVar);
            }
        } catch (Exception e11) {
            OTLogger.a(6, "OneTrust", "error while rendering purpose items in Vendor detail screen " + e11.getMessage());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(@NonNull ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.M, viewGroup, false));
    }
}
