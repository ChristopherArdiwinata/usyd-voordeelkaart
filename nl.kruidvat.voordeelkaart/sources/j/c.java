package j;

import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;

/* JADX INFO: loaded from: classes.dex */
public class c implements OTCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OTCallback f40819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f40820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ OTPublishersHeadlessSDK f40821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f40822d;

    public c(d dVar, OTCallback oTCallback, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        this.f40822d = dVar;
        this.f40819a = oTCallback;
        this.f40820b = str;
        this.f40821c = oTPublishersHeadlessSDK;
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTCallback
    public void onFailure(@NonNull OTResponse oTResponse) {
        this.f40822d.c(this.f40820b, this.f40821c, this.f40819a);
    }

    @Override // com.onetrust.otpublishers.headless.Public.OTCallback
    public void onSuccess(@NonNull OTResponse oTResponse) {
        OTLogger.a(3, "MultiprofileConsent", "Switch profile with data download successful, returning app callback.");
        OTCallback oTCallback = this.f40819a;
        if (oTCallback != null) {
            oTCallback.onSuccess(oTResponse);
        }
    }
}
