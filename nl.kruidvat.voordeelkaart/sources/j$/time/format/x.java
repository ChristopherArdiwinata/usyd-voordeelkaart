package j$.time.format;

import j$.time.DateTimeException;
import j$.time.temporal.TemporalAccessor;

/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TemporalAccessor f40687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DateTimeFormatter f40688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40689c;

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public x(j$.time.temporal.TemporalAccessor r10, j$.time.format.DateTimeFormatter r11) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.x.<init>(j$.time.temporal.TemporalAccessor, j$.time.format.DateTimeFormatter):void");
    }

    public final Object b(j$.time.f fVar) {
        TemporalAccessor temporalAccessor = this.f40687a;
        Object objE = temporalAccessor.e(fVar);
        if (objE != null || this.f40689c != 0) {
            return objE;
        }
        throw new DateTimeException("Unable to extract " + fVar + " from temporal " + temporalAccessor);
    }

    public final Long a(j$.time.temporal.o oVar) {
        int i11 = this.f40689c;
        TemporalAccessor temporalAccessor = this.f40687a;
        if (i11 <= 0 || temporalAccessor.i(oVar)) {
            return Long.valueOf(temporalAccessor.j(oVar));
        }
        return null;
    }

    public final String toString() {
        return this.f40687a.toString();
    }
}
