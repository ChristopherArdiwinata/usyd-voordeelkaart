package f;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class r implements gk0.f<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f26798a;

    public r(s sVar) {
        this.f26798a = sVar;
    }

    @Override // gk0.f
    public void a(gk0.d<String> dVar, Throwable th2) {
        OTLogger.a(6, "GoogleVendorHelper", "Google Vendor list Api Failed :  " + th2.getMessage());
    }

    @Override // gk0.f
    public void b(@NonNull gk0.d<String> dVar, @NonNull gk0.y<String> yVar) {
        OTLogger.a(4, "GoogleVendorHelper", "Google Vendor list Api Success : " + yVar.a());
        s sVar = this.f26798a;
        long receivedResponseAtMillis = yVar.i().getReceivedResponseAtMillis();
        long sentRequestAtMillis = yVar.i().getSentRequestAtMillis();
        sVar.getClass();
        OTLogger.a(2, "GoogleVendorHelper", "Google vendor api response time : " + receivedResponseAtMillis + "," + sentRequestAtMillis);
        long j11 = receivedResponseAtMillis - sentRequestAtMillis;
        OTLogger.a(3, "OneTrust", String.format("%s %d.%d s", "Time taken for Google Vendor data fetch: ", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j11)), Long.valueOf(j11 % 1000)));
        s sVar2 = this.f26798a;
        sVar2.d(sVar2.f26799a, yVar.a());
    }
}
