package j$.time.temporal;

import j$.time.format.ResolverStyle;
import j$.time.format.c0;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface o {
    r D(TemporalAccessor temporalAccessor);

    r K();

    long S(TemporalAccessor temporalAccessor);

    Temporal Z(Temporal temporal, long j11);

    boolean isDateBased();

    boolean y(TemporalAccessor temporalAccessor);

    default TemporalAccessor I(Map map, c0 c0Var, ResolverStyle resolverStyle) {
        return null;
    }
}
