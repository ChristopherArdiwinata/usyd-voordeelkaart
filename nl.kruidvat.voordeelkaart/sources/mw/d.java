package mw;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import qw.m;

/* JADX INFO: compiled from: FirebasePerfTraceValidator.java */
/* JADX INFO: loaded from: classes4.dex */
final class d extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final kw.a f50108c = kw.a.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f50109b;

    d(@NonNull m mVar) {
        this.f50109b = mVar;
    }

    private boolean g(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                e.d(entry.getKey(), entry.getValue());
            } catch (IllegalArgumentException e11) {
                f50108c.j(e11.getLocalizedMessage());
                return false;
            }
        }
        return true;
    }

    private boolean h(@NonNull m mVar) {
        return i(mVar, 0);
    }

    private boolean i(m mVar, int i11) {
        if (mVar == null) {
            return false;
        }
        if (i11 > 1) {
            f50108c.j("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        for (Map.Entry<String, Long> entry : mVar.r0().entrySet()) {
            if (!l(entry.getKey())) {
                f50108c.j("invalid CounterId:" + entry.getKey());
                return false;
            }
            if (!m(entry.getValue())) {
                f50108c.j("invalid CounterValue:" + entry.getValue());
                return false;
            }
        }
        Iterator<m> it = mVar.z0().iterator();
        while (it.hasNext()) {
            if (!i(it.next(), i11 + 1)) {
                return false;
            }
        }
        return true;
    }

    private boolean j(@NonNull m mVar) {
        if (mVar.q0() > 0) {
            return true;
        }
        Iterator<m> it = mVar.z0().iterator();
        while (it.hasNext()) {
            if (it.next().q0() > 0) {
                return true;
            }
        }
        return false;
    }

    private boolean k(@NonNull m mVar) {
        return mVar.x0().startsWith("_st_");
    }

    private boolean l(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            f50108c.j("counterId is empty");
            return false;
        }
        if (strTrim.length() <= 100) {
            return true;
        }
        f50108c.j("counterId exceeded max length 100");
        return false;
    }

    private boolean m(Long l11) {
        return l11 != null;
    }

    private boolean n(@NonNull m mVar) {
        Long l11 = mVar.r0().get(com.google.firebase.perf.util.b.FRAMES_TOTAL.toString());
        return l11 != null && l11.compareTo((Long) 0L) > 0;
    }

    private boolean o(m mVar, int i11) {
        if (mVar == null) {
            f50108c.j("TraceMetric is null");
            return false;
        }
        if (i11 > 1) {
            f50108c.j("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        if (!q(mVar.x0())) {
            f50108c.j("invalid TraceId:" + mVar.x0());
            return false;
        }
        if (!p(mVar)) {
            f50108c.j("invalid TraceDuration:" + mVar.u0());
            return false;
        }
        if (!mVar.A0()) {
            f50108c.j("clientStartTimeUs is null.");
            return false;
        }
        if (!k(mVar) || n(mVar)) {
            Iterator<m> it = mVar.z0().iterator();
            while (it.hasNext()) {
                if (!o(it.next(), i11 + 1)) {
                    return false;
                }
            }
            return g(mVar.s0());
        }
        f50108c.j("non-positive totalFrames in screen trace " + mVar.x0());
        return false;
    }

    private boolean p(m mVar) {
        return mVar != null && mVar.u0() > 0;
    }

    private boolean q(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        return !strTrim.isEmpty() && strTrim.length() <= 100;
    }

    @Override // mw.e
    public boolean c() {
        if (!o(this.f50109b, 0)) {
            f50108c.j("Invalid Trace:" + this.f50109b.x0());
            return false;
        }
        if (!j(this.f50109b) || h(this.f50109b)) {
            return true;
        }
        f50108c.j("Invalid Counters for Trace:" + this.f50109b.x0());
        return false;
    }
}
