package v;

import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "id", "", "isChecked", "Ll30/j0;", "invoke", "(Ljava/lang/String;Z)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
public final class y0 extends kotlin.jvm.internal.u implements z30.p<String, Boolean, l30.j0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0 f76983b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(x0 x0Var) {
        super(2);
        this.f76983b = x0Var;
    }

    @Override // z30.p
    public l30.j0 invoke(String str, Boolean bool) {
        String id2 = str;
        boolean zBooleanValue = bool.booleanValue();
        kotlin.jvm.internal.s.i(id2, "id");
        x.b bVarT = this.f76983b.T();
        bVarT.getClass();
        kotlin.jvm.internal.s.i(id2, "id");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = bVarT.f85052d;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateSDKConsentStatus(id2, zBooleanValue);
        }
        bVarT.f85062n.add(id2);
        String strC = bVarT.f85060l.c(id2);
        if (strC != null) {
            bVarT.f85063o.put(strC, bVarT.f85062n);
        }
        bVarT.y();
        if (zBooleanValue) {
            bVarT.B();
        } else {
            bVarT.f85068y.n(Boolean.FALSE);
        }
        return l30.j0.f45804a;
    }
}
