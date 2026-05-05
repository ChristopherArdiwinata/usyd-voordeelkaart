package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.format.ResolverStyle;
import j$.time.temporal.TemporalAccessor;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public interface j extends Comparable {
    j$.time.temporal.r B(j$.time.temporal.a aVar);

    List C();

    k E(int i11);

    int F(k kVar, int i11);

    ChronoLocalDate J(TemporalAccessor temporalAccessor);

    ChronoLocalDate O();

    ChronoLocalDate T(int i11, int i12, int i13);

    ChronoLocalDate V(Map map, ResolverStyle resolverStyle);

    ChronoZonedDateTime W(Instant instant, ZoneId zoneId);

    boolean a0(long j11);

    boolean equals(Object obj);

    int hashCode();

    ChronoLocalDate q(long j11);

    String r();

    String toString();

    String u();

    ChronoLocalDate w(int i11, int i12);

    static j s(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        j jVar = (j) temporalAccessor.e(j$.time.temporal.p.f40745b);
        q qVar = q.f40565c;
        if (jVar != null) {
            return jVar;
        }
        Objects.requireNonNull(qVar, "defaultObj");
        return qVar;
    }

    static j of(String str) {
        ConcurrentHashMap concurrentHashMap = a.f40523a;
        Objects.requireNonNull(str, "id");
        while (true) {
            ConcurrentHashMap concurrentHashMap2 = a.f40523a;
            j jVar = (j) concurrentHashMap2.get(str);
            if (jVar == null) {
                jVar = (j) a.f40524b.get(str);
            }
            if (jVar != null) {
                return jVar;
            }
            if (concurrentHashMap2.get("ISO") != null) {
                for (j jVar2 : ServiceLoader.load(j.class)) {
                    if (str.equals(jVar2.r()) || str.equals(jVar2.u())) {
                        return jVar2;
                    }
                }
                throw new DateTimeException("Unknown chronology: ".concat(str));
            }
            m mVar = m.f40549l;
            mVar.getClass();
            a.D(mVar, "Hijrah-umalqura");
            t tVar = t.f40568c;
            tVar.getClass();
            a.D(tVar, "Japanese");
            y yVar = y.f40580c;
            yVar.getClass();
            a.D(yVar, "Minguo");
            e0 e0Var = e0.f40534c;
            e0Var.getClass();
            a.D(e0Var, "ThaiBuddhist");
            try {
                for (a aVar : Arrays.asList(new a[0])) {
                    if (!aVar.r().equals("ISO")) {
                        a.D(aVar, aVar.r());
                    }
                }
                q qVar = q.f40565c;
                qVar.getClass();
                a.D(qVar, "ISO");
            } catch (Throwable th2) {
                throw new ServiceConfigurationError(th2.getMessage(), th2);
            }
        }
    }

    default ChronoLocalDateTime P(TemporalAccessor temporalAccessor) {
        try {
            return J(temporalAccessor).N(j$.time.j.I(temporalAccessor));
        } catch (DateTimeException e11) {
            throw new DateTimeException("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + temporalAccessor.getClass(), e11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [j$.time.chrono.ChronoZonedDateTime] */
    default ChronoZonedDateTime v(TemporalAccessor temporalAccessor) {
        try {
            ZoneId zoneIdY = ZoneId.y(temporalAccessor);
            try {
                temporalAccessor = W(Instant.D(temporalAccessor), zoneIdY);
                return temporalAccessor;
            } catch (DateTimeException unused) {
                return i.D(zoneIdY, null, e.y(this, P(temporalAccessor)));
            }
        } catch (DateTimeException e11) {
            throw new DateTimeException("Unable to obtain ChronoZonedDateTime from TemporalAccessor: " + temporalAccessor.getClass(), e11);
        }
    }
}
