package mw;

import android.content.Context;
import androidx.annotation.NonNull;
import com.adjust.sdk.Constants;
import com.google.firebase.perf.util.m;
import java.net.URI;
import qw.h;

/* JADX INFO: compiled from: FirebasePerfNetworkValidator.java */
/* JADX INFO: loaded from: classes4.dex */
final class c extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final kw.a f50105d = kw.a.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f50106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f50107c;

    c(h hVar, Context context) {
        this.f50107c = context;
        this.f50106b = hVar;
    }

    private URI g(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URI.create(str);
        } catch (IllegalArgumentException | IllegalStateException e11) {
            f50105d.k("getResultUrl throws exception %s", e11.getMessage());
            return null;
        }
    }

    private boolean h(URI uri, @NonNull Context context) {
        if (uri == null) {
            return false;
        }
        return m.a(uri, context);
    }

    private boolean i(String str) {
        if (str == null) {
            return true;
        }
        return str.trim().isEmpty();
    }

    private boolean j(String str) {
        return i(str);
    }

    private boolean k(String str) {
        return (str == null || i(str) || str.length() > 255) ? false : true;
    }

    private boolean m(int i11) {
        return i11 > 0;
    }

    private boolean n(long j11) {
        return j11 >= 0;
    }

    private boolean o(int i11) {
        return i11 == -1 || i11 > 0;
    }

    private boolean p(String str) {
        if (str == null) {
            return false;
        }
        return "http".equalsIgnoreCase(str) || Constants.SCHEME.equalsIgnoreCase(str);
    }

    private boolean q(long j11) {
        return j11 >= 0;
    }

    private boolean r(String str) {
        return str == null;
    }

    @Override // mw.e
    public boolean c() {
        if (j(this.f50106b.B0())) {
            f50105d.j("URL is missing:" + this.f50106b.B0());
            return false;
        }
        URI uriG = g(this.f50106b.B0());
        if (uriG == null) {
            f50105d.j("URL cannot be parsed");
            return false;
        }
        if (!h(uriG, this.f50107c)) {
            f50105d.j("URL fails allowlist rule: " + uriG);
            return false;
        }
        if (!k(uriG.getHost())) {
            f50105d.j("URL host is null or invalid");
            return false;
        }
        if (!p(uriG.getScheme())) {
            f50105d.j("URL scheme is null or invalid");
            return false;
        }
        if (!r(uriG.getUserInfo())) {
            f50105d.j("URL user info is null");
            return false;
        }
        if (!o(uriG.getPort())) {
            f50105d.j("URL port is less than or equal to 0");
            return false;
        }
        if (!l(this.f50106b.D0() ? this.f50106b.s0() : null)) {
            f50105d.j("HTTP Method is null or invalid: " + this.f50106b.s0());
            return false;
        }
        if (this.f50106b.E0() && !m(this.f50106b.t0())) {
            f50105d.j("HTTP ResponseCode is a negative value:" + this.f50106b.t0());
            return false;
        }
        if (this.f50106b.F0() && !n(this.f50106b.v0())) {
            f50105d.j("Request Payload is a negative value:" + this.f50106b.v0());
            return false;
        }
        if (this.f50106b.G0() && !n(this.f50106b.x0())) {
            f50105d.j("Response Payload is a negative value:" + this.f50106b.x0());
            return false;
        }
        if (!this.f50106b.C0() || this.f50106b.q0() <= 0) {
            f50105d.j("Start time of the request is null, or zero, or a negative value:" + this.f50106b.q0());
            return false;
        }
        if (this.f50106b.H0() && !q(this.f50106b.y0())) {
            f50105d.j("Time to complete the request is a negative value:" + this.f50106b.y0());
            return false;
        }
        if (this.f50106b.J0() && !q(this.f50106b.A0())) {
            f50105d.j("Time from the start of the request to the start of the response is null or a negative value:" + this.f50106b.A0());
            return false;
        }
        if (this.f50106b.I0() && this.f50106b.z0() > 0) {
            if (this.f50106b.E0()) {
                return true;
            }
            f50105d.j("Did not receive a HTTP Response Code");
            return false;
        }
        f50105d.j("Time from the start of the request to the end of the response is null, negative or zero:" + this.f50106b.z0());
        return false;
    }

    boolean l(h.d dVar) {
        return (dVar == null || dVar == h.d.HTTP_METHOD_UNKNOWN) ? false : true;
    }
}
