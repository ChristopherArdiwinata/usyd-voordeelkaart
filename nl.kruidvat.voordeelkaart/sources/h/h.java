package h;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import f.t;
import gk0.y;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class h implements gk0.f<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OTCallback f33099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OTResponse f33100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f33101c;

    public h(e eVar, OTCallback oTCallback, OTResponse oTResponse) {
        this.f33101c = eVar;
        this.f33099a = oTCallback;
        this.f33100b = oTResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(y yVar, final OTCallback oTCallback, Handler handler, final OTResponse oTResponse) {
        OTLogger.a(4, "NetworkRequestHandler", "Parsing IAB data in BG thread.");
        Context context = this.f33101c.f33084a;
        new t(context).j(context, (String) yVar.a());
        if (oTCallback != null) {
            OTLogger.a(3, "NetworkRequestHandler", "Parsing IAB data complete, sending app callback.");
            handler.post(new Runnable() { // from class: h.g
                @Override // java.lang.Runnable
                public final void run() {
                    oTCallback.onSuccess(oTResponse);
                }
            });
        }
    }

    @Override // gk0.f
    public void a(gk0.d<String> dVar, Throwable th2) {
        OTLogger.a(6, "NetworkRequestHandler", " IAB Vendorlist Api Failed  :  " + th2.getMessage());
        OTCallback oTCallback = this.f33099a;
        if (oTCallback != null) {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 102, " IAB Vendorlist Api Failed ", ""));
        }
    }

    @Override // gk0.f
    public void b(gk0.d<String> dVar, final y<String> yVar) {
        OTLogger.a(4, "NetworkRequestHandler", " IAB Vendorlist Api Success : " + yVar.a());
        if (yVar.i() != null) {
            long receivedResponseAtMillis = yVar.i().getReceivedResponseAtMillis() - yVar.i().getSentRequestAtMillis();
            OTLogger.a(3, "OneTrust", String.format("%s %d.%d s", "Time taken for IAB Vendor data fetch: ", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(receivedResponseAtMillis)), Long.valueOf(receivedResponseAtMillis % 1000)));
        }
        final Handler handler = new Handler(Looper.getMainLooper());
        final OTCallback oTCallback = this.f33099a;
        final OTResponse oTResponse = this.f33100b;
        new Thread(new Runnable() { // from class: h.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f33092a.e(yVar, oTCallback, handler, oTResponse);
            }
        }).start();
    }
}
