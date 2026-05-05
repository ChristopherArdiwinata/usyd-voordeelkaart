package atd.ag;

import atd.ae.ChallengeResultCancelled;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BuildConfig extends atd.ad.AuthenticationRequestParameters {
    BuildConfig() {
    }

    public abstract atd.ah.AuthenticationRequestParameters AuthenticationRequestParameters(ChallengeResultCancelled challengeResultCancelled, atd.af.getSDKReferenceNumber getsdkreferencenumber) throws JSONException;
}
