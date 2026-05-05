package w;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONException;
import org.json.JSONObject;
import s.d0;
import s.l;
import s.m;
import s.y;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f82116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d0 f82117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y f82118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s.c f82119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s.c f82120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s.a f82121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s.f f82122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f82123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f82124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f82125j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f82126k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f82127l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f82128m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f82129n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f82130o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f82131p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Context f82132q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f82133r = "";

    @NonNull
    public static String a(@NonNull String str, String str2, JSONObject jSONObject) {
        return (c.b.n(str2) || str2 == null) ? !c.b.n(str) ? jSONObject.optString(str) : "" : str2;
    }

    @NonNull
    public static String b(@NonNull JSONObject jSONObject, String str, @NonNull String str2) {
        if (!c.b.n(str) && str != null) {
            return str;
        }
        try {
            return jSONObject.getString(str2);
        } catch (JSONException e11) {
            OTLogger.a(6, "VLDataConfig", "error while applying header text color" + e11.getMessage());
            return "";
        }
    }

    @NonNull
    public s.a c(@NonNull s.a aVar, String str) {
        s.a aVar2 = new s.a();
        if (!c.b.n(aVar.f66705b)) {
            aVar2.f66705b = aVar.f66705b;
        }
        if (!c.b.n(aVar.f66712i)) {
            aVar2.f66712i = aVar.f66712i;
        }
        if (!c.b.n(aVar.f66706c)) {
            aVar2.f66706c = aVar.f66706c;
        }
        if (!c.b.n(aVar.f66707d)) {
            aVar2.f66707d = aVar.f66707d;
        }
        if (!c.b.n(aVar.f66709f)) {
            aVar2.f66709f = aVar.f66709f;
        }
        aVar2.f66710g = c.b.n(aVar.f66710g) ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : aVar.f66710g;
        if (!c.b.n(aVar.f66708e)) {
            str = aVar.f66708e;
        }
        if (!c.b.n(str)) {
            aVar2.f66708e = str;
        }
        aVar2.f66704a = c.b.n(aVar.f66704a) ? "#2D6B6767" : aVar.f66704a;
        aVar2.f66711h = c.b.n(aVar.f66711h) ? "20" : aVar.f66711h;
        return aVar2;
    }

    @NonNull
    public s.c d(@NonNull JSONObject jSONObject, @NonNull s.c cVar, @NonNull String str, boolean z11) {
        s.c cVar2 = new s.c();
        m mVar = cVar.f66728a;
        cVar2.f66728a = mVar;
        cVar2.f66730c = b(jSONObject, cVar.f66730c, "PcTextColor");
        if (!c.b.n(mVar.f66789b)) {
            cVar2.f66728a.f66789b = mVar.f66789b;
        }
        if (!c.b.n(cVar.f66729b)) {
            cVar2.f66729b = cVar.f66729b;
        }
        if (!z11) {
            cVar2.f66732e = a(str, cVar.f66732e, jSONObject);
        }
        return cVar2;
    }

    @NonNull
    public s.f e(@NonNull s.f fVar, @NonNull String str) {
        s.f fVar2 = new s.f();
        m mVar = fVar.f66766a;
        fVar2.f66766a = mVar;
        fVar2.f66772g = a(str, fVar.a(), this.f82116a);
        if (!c.b.n(mVar.f66789b)) {
            fVar2.f66766a.f66789b = mVar.f66789b;
        }
        fVar2.f66768c = b(this.f82116a, fVar.c(), "PcButtonTextColor");
        fVar2.f66767b = b(this.f82116a, fVar.f66767b, "PcButtonColor");
        if (!c.b.n(fVar.f66769d)) {
            fVar2.f66769d = fVar.f66769d;
        }
        if (!c.b.n(fVar.f66771f)) {
            fVar2.f66771f = fVar.f66771f;
        }
        if (!c.b.n(fVar.f66770e)) {
            fVar2.f66770e = fVar.f66770e;
        }
        return fVar2;
    }

    public final void f() {
        l lVar = this.f82117b.f66765t;
        if (this.f82116a.has("PCenterVendorListFilterAria")) {
            lVar.f66785a = this.f82116a.optString("PCenterVendorListFilterAria");
        }
        if (this.f82116a.has("PCVendorListFilterUnselectedAriaLabel")) {
            lVar.f66787c = this.f82116a.optString("PCVendorListFilterUnselectedAriaLabel");
        }
        if (this.f82116a.has("PCVendorListFilterSelectedAriaLabel")) {
            lVar.f66786b = this.f82116a.optString("PCVendorListFilterSelectedAriaLabel");
        }
        if (this.f82116a.has("PCenterVendorListSearch")) {
            this.f82117b.f66759n.f66712i = this.f82116a.optString("PCenterVendorListSearch");
        }
    }
}
