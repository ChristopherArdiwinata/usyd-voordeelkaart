package mf;

import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import lf.Analytics;
import lf.Authentication;
import lf.SdkData;
import org.json.JSONException;
import org.json.JSONObject;
import sf.b;
import w30.a;
import x60.r;

/* JADX INFO: compiled from: DefaultSdkDataProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\u000bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Lmf/b;", "Lmf/d;", "Lff/b;", "analyticsManager", "<init>", "(Lff/b;)V", "", "threeDS2SdkVersion", "Llf/c;", "b", "(Ljava/lang/String;)Llf/c;", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Lff/b;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    public b(ff.b analyticsManager) {
        s.i(analyticsManager, "analyticsManager");
        this.analyticsManager = analyticsManager;
    }

    private final SdkData b(String threeDS2SdkVersion) {
        return new SdkData(1, new Analytics(this.analyticsManager.a()), threeDS2SdkVersion != null ? new Authentication(threeDS2SdkVersion) : null, Long.valueOf(new Date().getTime()), Boolean.TRUE);
    }

    @Override // mf.d
    public String a(String threeDS2SdkVersion) {
        try {
            JSONObject jSONObjectA = b(threeDS2SdkVersion).a();
            a.Companion companion = w30.a.INSTANCE;
            String string = jSONObjectA.toString();
            s.h(string, "toString(...)");
            byte[] bytes = string.getBytes(x60.d.UTF_8);
            s.h(bytes, "getBytes(...)");
            return w30.a.m(companion, bytes, 0, 0, 6, null);
        } catch (JSONException e11) {
            sf.a aVar = sf.a.ERROR;
            b.Companion companion2 = sf.b.INSTANCE;
            if (companion2.a().b(aVar)) {
                String name = b.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion2.a().a(aVar, "CO." + name, "Unable to serialize SdkData", e11);
            }
            return null;
        }
    }
}
