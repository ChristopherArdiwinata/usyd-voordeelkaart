package h;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import gk0.y;
import org.json.JSONException;
import org.json.JSONObject;
import v.p2;

/* JADX INFO: loaded from: classes.dex */
public class i implements gk0.f<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject[] f33102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p2.a f33103b;

    public i(e eVar, JSONObject[] jSONObjectArr, p2.a aVar) {
        this.f33102a = jSONObjectArr;
        this.f33103b = aVar;
    }

    @Override // gk0.f
    public void a(gk0.d<String> dVar, Throwable th2) {
        OTLogger.a(6, "NetworkRequestHandler", "IAB Vendor Disclosure API Failed :  " + th2.getMessage());
        this.f33103b.a(new JSONObject());
    }

    @Override // gk0.f
    public void b(gk0.d<String> dVar, y<String> yVar) {
        this.f33102a[0] = new JSONObject();
        OTLogger.a(4, "NetworkRequestHandler", "IAB Vendor Disclosure API Success : " + yVar.a());
        try {
            if (yVar.a() != null) {
                this.f33102a[0] = new JSONObject(yVar.a());
                this.f33103b.a(this.f33102a[0]);
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "NetworkRequestHandler", "Error while fetching IAB Vendor Disclosure details:  " + e11.getMessage());
            this.f33103b.a(new JSONObject());
        }
    }
}
