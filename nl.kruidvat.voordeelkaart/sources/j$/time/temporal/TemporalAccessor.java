package j$.time.temporal;

import j$.time.DateTimeException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public interface TemporalAccessor {
    boolean i(o oVar);

    long j(o oVar);

    default r l(o oVar) {
        if (!(oVar instanceof a)) {
            Objects.requireNonNull(oVar, "field");
            return oVar.D(this);
        }
        if (i(oVar)) {
            return ((a) oVar).f40727b;
        }
        throw new q(j$.time.c.a("Unsupported field: ", oVar));
    }

    default int h(o oVar) {
        r rVarL = l(oVar);
        if (!rVarL.d()) {
            throw new q("Invalid field " + oVar + " for get() method, use getLong() instead");
        }
        long j11 = j(oVar);
        if (rVarL.e(j11)) {
            return (int) j11;
        }
        throw new DateTimeException("Invalid value for " + oVar + " (valid values " + rVarL + "): " + j11);
    }

    default Object e(j$.time.f fVar) {
        if (fVar == p.f40744a || fVar == p.f40745b || fVar == p.f40746c) {
            return null;
        }
        return fVar.l(this);
    }
}
