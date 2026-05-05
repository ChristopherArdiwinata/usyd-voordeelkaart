package j$.time;

import androidx.datastore.preferences.protobuf.DescriptorProtos;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ZoneOffset extends ZoneId implements TemporalAccessor, j$.time.temporal.l, Comparable<ZoneOffset>, Serializable {
    private static final long serialVersionUID = 2357656521762053153L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient String f40517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentMap f40512d = new ConcurrentHashMap(16, 0.75f, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentMap f40513e = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ZoneOffset UTC = f0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ZoneOffset f40514f = f0(-64800);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ZoneOffset f40515g = f0(64800);

    @Override // java.lang.Comparable
    public final int compareTo(ZoneOffset zoneOffset) {
        return zoneOffset.f40516b - this.f40516b;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static j$.time.ZoneOffset d0(java.lang.String r7) {
        /*
            java.lang.String r0 = "offsetId"
            java.util.Objects.requireNonNull(r7, r0)
            java.util.concurrent.ConcurrentMap r0 = j$.time.ZoneOffset.f40513e
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r0 = r0.get(r7)
            j$.time.ZoneOffset r0 = (j$.time.ZoneOffset) r0
            if (r0 == 0) goto L12
            return r0
        L12:
            int r0 = r7.length()
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L65
            r1 = 3
            if (r0 == r1) goto L81
            r4 = 5
            if (r0 == r4) goto L5c
            r5 = 6
            r6 = 4
            if (r0 == r5) goto L52
            r5 = 7
            if (r0 == r5) goto L45
            r1 = 9
            if (r0 != r1) goto L39
            int r0 = g0(r7, r2, r3)
            int r1 = g0(r7, r6, r2)
            int r2 = g0(r7, r5, r2)
            goto L87
        L39:
            j$.time.DateTimeException r0 = new j$.time.DateTimeException
            java.lang.String r1 = "Invalid ID for ZoneOffset, invalid format: "
            java.lang.String r7 = r1.concat(r7)
            r0.<init>(r7)
            throw r0
        L45:
            int r0 = g0(r7, r2, r3)
            int r1 = g0(r7, r1, r3)
            int r2 = g0(r7, r4, r3)
            goto L87
        L52:
            int r0 = g0(r7, r2, r3)
            int r1 = g0(r7, r6, r2)
        L5a:
            r2 = r3
            goto L87
        L5c:
            int r0 = g0(r7, r2, r3)
            int r1 = g0(r7, r1, r3)
            goto L5a
        L65:
            char r0 = r7.charAt(r3)
            char r7 = r7.charAt(r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = "0"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
        L81:
            int r0 = g0(r7, r2, r3)
            r1 = r3
            r2 = r1
        L87:
            char r3 = r7.charAt(r3)
            r4 = 43
            r5 = 45
            if (r3 == r4) goto La0
            if (r3 != r5) goto L94
            goto La0
        L94:
            j$.time.DateTimeException r0 = new j$.time.DateTimeException
            java.lang.String r1 = "Invalid ID for ZoneOffset, plus/minus not found when expected: "
            java.lang.String r7 = r1.concat(r7)
            r0.<init>(r7)
            throw r0
        La0:
            if (r3 != r5) goto Laa
            int r7 = -r0
            int r0 = -r1
            int r1 = -r2
            j$.time.ZoneOffset r7 = e0(r7, r0, r1)
            return r7
        Laa:
            j$.time.ZoneOffset r7 = e0(r0, r1, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.ZoneOffset.d0(java.lang.String):j$.time.ZoneOffset");
    }

    @Override // j$.time.ZoneId
    public final j$.time.zone.f D() {
        return new j$.time.zone.f(this);
    }

    public static int g0(CharSequence charSequence, int i11, boolean z11) {
        if (z11) {
            String str = (String) charSequence;
            if (str.charAt(i11 - 1) != ':') {
                throw new DateTimeException("Invalid ID for ZoneOffset, colon not found when expected: " + ((Object) str));
            }
        }
        String str2 = (String) charSequence;
        char cCharAt = str2.charAt(i11);
        char cCharAt2 = str2.charAt(i11 + 1);
        if (cCharAt >= '0' && cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9') {
            return (cCharAt2 - '0') + ((cCharAt - '0') * 10);
        }
        throw new DateTimeException("Invalid ID for ZoneOffset, non numeric characters found: " + ((Object) str2));
    }

    public static ZoneOffset c0(Temporal temporal) {
        Objects.requireNonNull(temporal, "temporal");
        ZoneOffset zoneOffset = (ZoneOffset) temporal.e(j$.time.temporal.p.f40747d);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        throw new DateTimeException("Unable to obtain ZoneOffset from TemporalAccessor: " + temporal + " of type " + temporal.getClass().getName());
    }

    public static ZoneOffset e0(int i11, int i12, int i13) {
        if (i11 < -18 || i11 > 18) {
            throw new DateTimeException("Zone offset hours not in valid range: value " + i11 + " is not in the range -18 to 18");
        }
        if (i11 > 0) {
            if (i12 < 0 || i13 < 0) {
                throw new DateTimeException("Zone offset minutes and seconds must be positive because hours is positive");
            }
        } else if (i11 < 0) {
            if (i12 > 0 || i13 > 0) {
                throw new DateTimeException("Zone offset minutes and seconds must be negative because hours is negative");
            }
        } else if ((i12 > 0 && i13 < 0) || (i12 < 0 && i13 > 0)) {
            throw new DateTimeException("Zone offset minutes and seconds must have the same sign");
        }
        if (i12 < -59 || i12 > 59) {
            throw new DateTimeException("Zone offset minutes not in valid range: value " + i12 + " is not in the range -59 to 59");
        }
        if (i13 < -59 || i13 > 59) {
            throw new DateTimeException("Zone offset seconds not in valid range: value " + i13 + " is not in the range -59 to 59");
        }
        if (Math.abs(i11) == 18 && (i12 | i13) != 0) {
            throw new DateTimeException("Zone offset not in valid range: -18:00 to +18:00");
        }
        return f0((i12 * 60) + (i11 * 3600) + i13);
    }

    public static ZoneOffset f0(int i11) {
        if (i11 < -64800 || i11 > 64800) {
            throw new DateTimeException("Zone offset not in valid range: -18:00 to +18:00");
        }
        if (i11 % DescriptorProtos.Edition.EDITION_LEGACY_VALUE == 0) {
            Integer numValueOf = Integer.valueOf(i11);
            ConcurrentMap concurrentMap = f40512d;
            ZoneOffset zoneOffset = (ZoneOffset) concurrentMap.get(numValueOf);
            if (zoneOffset != null) {
                return zoneOffset;
            }
            concurrentMap.putIfAbsent(numValueOf, new ZoneOffset(i11));
            ZoneOffset zoneOffset2 = (ZoneOffset) concurrentMap.get(numValueOf);
            f40513e.putIfAbsent(zoneOffset2.f40517c, zoneOffset2);
            return zoneOffset2;
        }
        return new ZoneOffset(i11);
    }

    public ZoneOffset(int i11) {
        String string;
        this.f40516b = i11;
        if (i11 == 0) {
            string = "Z";
        } else {
            int iAbs = Math.abs(i11);
            StringBuilder sb2 = new StringBuilder();
            int i12 = iAbs / 3600;
            int i13 = (iAbs / 60) % 60;
            sb2.append(i11 < 0 ? "-" : "+");
            sb2.append(i12 < 10 ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : "");
            sb2.append(i12);
            sb2.append(i13 < 10 ? ":0" : ":");
            sb2.append(i13);
            int i14 = iAbs % 60;
            if (i14 != 0) {
                sb2.append(i14 < 10 ? ":0" : ":");
                sb2.append(i14);
            }
            string = sb2.toString();
        }
        this.f40517c = string;
    }

    @Override // j$.time.ZoneId
    public final String r() {
        return this.f40517c;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        return oVar instanceof j$.time.temporal.a ? oVar == j$.time.temporal.a.OFFSET_SECONDS : oVar != null && oVar.y(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.o oVar) {
        if (oVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.f40516b;
        }
        if (oVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.q(c.a("Unsupported field: ", oVar));
        }
        return super.l(oVar).a(j(oVar), oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (oVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.f40516b;
        }
        if (oVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.q(c.a("Unsupported field: ", oVar));
        }
        return oVar.S(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object e(f fVar) {
        return (fVar == j$.time.temporal.p.f40747d || fVar == j$.time.temporal.p.f40748e) ? this : super.e(fVar);
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        return temporal.a(this.f40516b, j$.time.temporal.a.OFFSET_SECONDS);
    }

    @Override // j$.time.ZoneId
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZoneOffset) && this.f40516b == ((ZoneOffset) obj).f40516b;
    }

    @Override // j$.time.ZoneId
    public final int hashCode() {
        return this.f40516b;
    }

    @Override // j$.time.ZoneId
    public final String toString() {
        return this.f40517c;
    }

    private Object writeReplace() {
        return new r((byte) 8, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.ZoneId
    public final void Z(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(8);
        i0(dataOutput);
    }

    public final void i0(DataOutput dataOutput) throws IOException {
        int i11 = this.f40516b;
        int i12 = i11 % DescriptorProtos.Edition.EDITION_LEGACY_VALUE == 0 ? i11 / DescriptorProtos.Edition.EDITION_LEGACY_VALUE : 127;
        dataOutput.writeByte(i12);
        if (i12 == 127) {
            dataOutput.writeInt(i11);
        }
    }

    public static ZoneOffset h0(DataInput dataInput) throws IOException {
        byte b11 = dataInput.readByte();
        return b11 == 127 ? f0(dataInput.readInt()) : f0(b11 * 900);
    }
}
