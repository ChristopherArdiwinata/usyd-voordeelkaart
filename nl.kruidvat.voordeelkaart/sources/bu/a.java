package bu;

import androidx.annotation.NonNull;
import com.adyen.threeds2.R;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.c;
import com.google.firebase.l;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/google/firebase/c;", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "a", "(Lcom/google/firebase/c;)Lcom/google/firebase/analytics/FirebaseAnalytics;", "analytics", "java.com.google.android.gmscore.integ.client.measurement_api_measurement_api"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile FirebaseAnalytics f11411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f11412b = new Object();

    public static final FirebaseAnalytics a(@NonNull c cVar) {
        s.i(cVar, "<this>");
        if (f11411a == null) {
            synchronized (f11412b) {
                try {
                    if (f11411a == null) {
                        f11411a = FirebaseAnalytics.getInstance(l.a(c.f18974a).k());
                    }
                    j0 j0Var = j0.f45804a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        FirebaseAnalytics firebaseAnalytics = f11411a;
        s.f(firebaseAnalytics);
        return firebaseAnalytics;
    }
}
