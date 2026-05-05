package zu;

import android.content.Context;
import androidx.annotation.NonNull;
import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import np.h;
import pp.u;
import su.a0;
import su.n0;
import vu.f0;
import wu.j;

/* JADX INFO: compiled from: DataTransportCrashlyticsReportSender.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final j f93588c = new j();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f93589d = d("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f93590e = d("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h<f0, byte[]> f93591f = new h() { // from class: zu.a
        @Override // np.h
        public final Object apply(Object obj) {
            return b.f93588c.M((f0) obj).getBytes(Charset.forName(Constants.ENCODING));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f93592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h<f0, byte[]> f93593b;

    b(e eVar, h<f0, byte[]> hVar) {
        this.f93592a = eVar;
        this.f93593b = hVar;
    }

    public static b b(Context context, av.j jVar, n0 n0Var) {
        u.f(context);
        np.j jVarG = u.c().g(new com.google.android.datatransport.cct.a(f93589d, f93590e));
        np.c cVarB = np.c.b("json");
        h<f0, byte[]> hVar = f93591f;
        return new b(new e(jVarG.a("FIREBASE_CRASHLYTICS_REPORT", f0.class, cVarB, hVar), jVar.b(), n0Var), hVar);
    }

    private static String d(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb2 = new StringBuilder(str.length() + str2.length());
        for (int i11 = 0; i11 < str.length(); i11++) {
            sb2.append(str.charAt(i11));
            if (str2.length() > i11) {
                sb2.append(str2.charAt(i11));
            }
        }
        return sb2.toString();
    }

    @NonNull
    public sr.j<a0> c(@NonNull a0 a0Var, boolean z11) {
        return this.f93592a.i(a0Var, z11).a();
    }
}
