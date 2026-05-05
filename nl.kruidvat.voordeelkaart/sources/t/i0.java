package t;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i0 extends RecyclerView.h<a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f70134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OTPublishersHeadlessSDK f70135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s.c0 f70136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public JSONObject f70137g;

    public static class a extends RecyclerView.g0 {
        public TextView A;
        public TextView B;
        public TextView C;
        public RecyclerView D;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public TextView f70138u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public TextView f70139v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public TextView f70140w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public TextView f70141x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public TextView f70142y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public TextView f70143z;

        public a(View view) {
            super(view);
            this.f70139v = (TextView) view.findViewById(ry.d.f66473d1);
            this.f70142y = (TextView) view.findViewById(ry.d.f66545m1);
            this.f70140w = (TextView) view.findViewById(ry.d.f66497g1);
            this.f70141x = (TextView) view.findViewById(ry.d.f66449a1);
            this.f70138u = (TextView) view.findViewById(ry.d.f66521j1);
            this.f70143z = (TextView) view.findViewById(ry.d.f66489f1);
            this.A = (TextView) view.findViewById(ry.d.f66561o1);
            this.B = (TextView) view.findViewById(ry.d.f66513i1);
            this.C = (TextView) view.findViewById(ry.d.f66465c1);
            this.D = (RecyclerView) view.findViewById(ry.d.f66529k1);
        }
    }

    public i0(@NonNull JSONObject jSONObject, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull s.c0 c0Var, JSONObject jSONObject2) {
        this.f70134d = jSONObject;
        this.f70135e = oTPublishersHeadlessSDK;
        this.f70136f = c0Var;
        this.f70137g = jSONObject2;
    }

    public static void D(@NonNull a aVar, s.c0 c0Var) {
        if (c.b.n(c0Var.f66740g.f66729b)) {
            return;
        }
        int i11 = Integer.parseInt(c0Var.f66740g.f66729b);
        aVar.f70139v.setTextAlignment(i11);
        aVar.f70143z.setTextAlignment(i11);
        aVar.f70142y.setTextAlignment(i11);
        aVar.A.setTextAlignment(i11);
        aVar.f70141x.setTextAlignment(i11);
        aVar.C.setTextAlignment(i11);
        aVar.f70140w.setTextAlignment(i11);
        aVar.B.setTextAlignment(i11);
        aVar.f70138u.setTextAlignment(i11);
    }

    public final void B(@NonNull JSONObject jSONObject, @NonNull a aVar) {
        String strOptString;
        try {
            s.c0 c0Var = this.f70136f;
            if (c0Var != null) {
                s.c cVar = c0Var.f66740g;
                strOptString = !c.b.n(cVar.f66730c) ? cVar.f66730c : jSONObject.optString("PcTextColor");
                if (!c.b.n(this.f70136f.f66740g.f66728a.f66789b)) {
                    float f11 = Float.parseFloat(this.f70136f.f66740g.f66728a.f66789b);
                    aVar.f70139v.setTextSize(f11);
                    aVar.f70143z.setTextSize(f11);
                    aVar.f70142y.setTextSize(f11);
                    aVar.A.setTextSize(f11);
                    aVar.f70141x.setTextSize(f11);
                    aVar.C.setTextSize(f11);
                    aVar.f70140w.setTextSize(f11);
                    aVar.B.setTextSize(f11);
                    aVar.f70138u.setTextSize(f11);
                }
                D(aVar, this.f70136f);
                o.j jVar = new o.j();
                s.m mVar = this.f70136f.f66740g.f66728a;
                jVar.r(aVar.f70139v, mVar, null);
                jVar.r(aVar.f70143z, mVar, null);
                jVar.r(aVar.f70142y, mVar, null);
                jVar.r(aVar.A, mVar, null);
                jVar.r(aVar.f70141x, mVar, null);
                jVar.r(aVar.C, mVar, null);
                jVar.r(aVar.f70140w, mVar, null);
                jVar.r(aVar.B, mVar, null);
                jVar.r(aVar.f70138u, mVar, null);
            } else {
                strOptString = jSONObject.optString("PcTextColor");
            }
            aVar.f70139v.setTextColor(Color.parseColor(strOptString));
            aVar.f70143z.setTextColor(Color.parseColor(strOptString));
            aVar.f70142y.setTextColor(Color.parseColor(strOptString));
            aVar.A.setTextColor(Color.parseColor(strOptString));
            aVar.f70141x.setTextColor(Color.parseColor(strOptString));
            aVar.C.setTextColor(Color.parseColor(strOptString));
            aVar.f70140w.setTextColor(Color.parseColor(strOptString));
            aVar.B.setTextColor(Color.parseColor(strOptString));
            aVar.f70138u.setTextColor(Color.parseColor(strOptString));
        } catch (Exception e11) {
            OTLogger.a(6, "OneTrust", "Error while applying styles to Vendor disclosures, err : " + e11.getMessage());
        }
    }

    public final void C(@NonNull a aVar, JSONObject jSONObject, JSONArray jSONArray) {
        if (c.a.c(jSONArray) || c.a.d(this.f70137g)) {
            aVar.f70138u.setVisibility(8);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject2 = this.f70137g;
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            if (jSONArray.getInt(i11) <= 10) {
                jSONArray2.put(jSONObject2.getJSONObject(jSONArray.get(i11).toString()));
            }
        }
        s.c cVar = this.f70136f.f66740g;
        g0 g0Var = new g0(jSONArray2, !c.b.n(cVar.f66730c) ? cVar.f66730c : jSONObject.optString("PcTextColor"), this.f70136f, null, OTVendorListMode.IAB);
        RecyclerView recyclerView = aVar.D;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        aVar.D.setAdapter(g0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        try {
            return this.f70134d.getJSONArray("disclosures").length();
        } catch (JSONException unused) {
            OTLogger.a(6, "OneTrust", "Error on populating disclosures");
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0088 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:3:0x000a, B:5:0x001a, B:7:0x0038, B:13:0x0061, B:15:0x006f, B:17:0x0088, B:19:0x00a0, B:21:0x00b5, B:23:0x00cd, B:22:0x00c3, B:18:0x0096, B:10:0x0046, B:12:0x0054, B:14:0x0065), top: B:27:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0096 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:3:0x000a, B:5:0x001a, B:7:0x0038, B:13:0x0061, B:15:0x006f, B:17:0x0088, B:19:0x00a0, B:21:0x00b5, B:23:0x00cd, B:22:0x00c3, B:18:0x0096, B:10:0x0046, B:12:0x0054, B:14:0x0065), top: B:27:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b5 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:3:0x000a, B:5:0x001a, B:7:0x0038, B:13:0x0061, B:15:0x006f, B:17:0x0088, B:19:0x00a0, B:21:0x00b5, B:23:0x00cd, B:22:0x00c3, B:18:0x0096, B:10:0x0046, B:12:0x0054, B:14:0x0065), top: B:27:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3 A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:3:0x000a, B:5:0x001a, B:7:0x0038, B:13:0x0061, B:15:0x006f, B:17:0x0088, B:19:0x00a0, B:21:0x00b5, B:23:0x00cd, B:22:0x00c3, B:18:0x0096, B:10:0x0046, B:12:0x0054, B:14:0x0065), top: B:27:0x000a }] */
    @Override // androidx.recyclerview.widget.RecyclerView.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void q(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView.g0 r10, int r11) {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t.i0.q(androidx.recyclerview.widget.RecyclerView$g0, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @NonNull
    public RecyclerView.g0 s(@NonNull ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(ry.e.O, viewGroup, false));
    }
}
