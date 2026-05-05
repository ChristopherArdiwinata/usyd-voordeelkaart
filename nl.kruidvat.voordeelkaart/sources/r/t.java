package r;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class t implements gk0.f<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f64215a;

    public t(x xVar) {
        this.f64215a = xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(gk0.y yVar) {
        try {
            if (yVar.a() != null) {
                JSONObject jSONObjectW = this.f64215a.w(q.e.a(), new JSONObject((String) yVar.a()));
                x xVar = this.f64215a;
                xVar.C.f59211d = jSONObjectW;
                xVar.N = 1;
            }
        } catch (Exception e11) {
            OTLogger.a(6, "TV Vendor", "Error while fetching IAB Vendor Disclosure details:  " + e11.getMessage());
        }
    }

    @Override // gk0.f
    public void a(@NonNull gk0.d<String> dVar, @NonNull Throwable th2) {
        OTLogger.a(6, "TV Vendor", "IAB Vendor Disclosure API Failed :  " + th2.getMessage());
    }

    @Override // gk0.f
    public void b(@NonNull gk0.d<String> dVar, @NonNull final gk0.y<String> yVar) {
        OTLogger.a(4, "TV Vendor", "IAB Vendor Disclosure API Success");
        new Thread(new Runnable() { // from class: r.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f64213a.d(yVar);
            }
        }).start();
    }
}
