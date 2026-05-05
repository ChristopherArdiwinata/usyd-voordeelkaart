package ab;

import android.net.NetworkRequest;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: NetworkRequestCompat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lab/n;", "", "<init>", "()V", "", "capabilities", "transports", "Landroid/net/NetworkRequest;", "a", "([I[I)Landroid/net/NetworkRequest;", "request", "", "capability", "", "c", "(Landroid/net/NetworkRequest;I)Z", "transport", "d", "Lab/p;", "b", "([I[I)Lab/p;", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f1348a = new n();

    private n() {
    }

    public static final NetworkRequest a(int[] capabilities, int[] transports) {
        kotlin.jvm.internal.s.i(capabilities, "capabilities");
        kotlin.jvm.internal.s.i(transports, "transports");
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i11 : capabilities) {
            try {
                builder.addCapability(i11);
            } catch (IllegalArgumentException e11) {
                ra.w.e().l(NetworkRequestCompat.INSTANCE.a(), "Ignoring adding capability '" + i11 + '\'', e11);
            }
        }
        for (int i12 : q.f1353a) {
            if (!kotlin.collections.n.b0(capabilities, i12)) {
                try {
                    builder.removeCapability(i12);
                } catch (IllegalArgumentException e12) {
                    ra.w.e().l(NetworkRequestCompat.INSTANCE.a(), "Ignoring removing default capability '" + i12 + '\'', e12);
                }
            }
        }
        for (int i13 : transports) {
            builder.addTransportType(i13);
        }
        NetworkRequest networkRequestBuild = builder.build();
        kotlin.jvm.internal.s.h(networkRequestBuild, "build(...)");
        return networkRequestBuild;
    }

    public final NetworkRequestCompat b(int[] capabilities, int[] transports) {
        kotlin.jvm.internal.s.i(capabilities, "capabilities");
        kotlin.jvm.internal.s.i(transports, "transports");
        return new NetworkRequestCompat(a(capabilities, transports));
    }

    public final boolean c(NetworkRequest request, int capability) {
        kotlin.jvm.internal.s.i(request, "request");
        return request.hasCapability(capability);
    }

    public final boolean d(NetworkRequest request, int transport) {
        kotlin.jvm.internal.s.i(request, "request");
        return request.hasTransport(transport);
    }
}
