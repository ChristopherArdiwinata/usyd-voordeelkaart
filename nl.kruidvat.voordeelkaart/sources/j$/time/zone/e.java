package j$.time.zone;

import androidx.datastore.preferences.protobuf.DescriptorProtos;
import j$.time.ZoneOffset;
import j$.time.j;
import j$.time.l;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f40790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f40791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j$.time.d f40792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f40793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f40794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f40795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ZoneOffset f40796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ZoneOffset f40797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ZoneOffset f40798i;

    public e(l lVar, int i11, j$.time.d dVar, j jVar, boolean z11, d dVar2, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.f40790a = lVar;
        this.f40791b = (byte) i11;
        this.f40792c = dVar;
        this.f40793d = jVar;
        this.f40794e = z11;
        this.f40795f = dVar2;
        this.f40796g = zoneOffset;
        this.f40797h = zoneOffset2;
        this.f40798i = zoneOffset3;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 3, this);
    }

    public final void b(DataOutput dataOutput) {
        int iJ0 = this.f40794e ? 86400 : this.f40793d.j0();
        int i11 = this.f40796g.f40516b;
        int i12 = this.f40797h.f40516b - i11;
        int i13 = this.f40798i.f40516b - i11;
        byte b11 = iJ0 % 3600 == 0 ? this.f40794e ? (byte) 24 : this.f40793d.f40701a : (byte) 31;
        int i14 = i11 % DescriptorProtos.Edition.EDITION_LEGACY_VALUE == 0 ? (i11 / DescriptorProtos.Edition.EDITION_LEGACY_VALUE) + 128 : 255;
        int i15 = (i12 == 0 || i12 == 1800 || i12 == 3600) ? i12 / 1800 : 3;
        int i16 = (i13 == 0 || i13 == 1800 || i13 == 3600) ? i13 / 1800 : 3;
        j$.time.d dVar = this.f40792c;
        dataOutput.writeInt((this.f40790a.getValue() << 28) + ((this.f40791b + 32) << 22) + ((dVar == null ? 0 : dVar.getValue()) << 19) + (b11 << 14) + (this.f40795f.ordinal() << 12) + (i14 << 4) + (i15 << 2) + i16);
        if (b11 == 31) {
            dataOutput.writeInt(iJ0);
        }
        if (i14 == 255) {
            dataOutput.writeInt(i11);
        }
        if (i15 == 3) {
            dataOutput.writeInt(this.f40797h.f40516b);
        }
        if (i16 == 3) {
            dataOutput.writeInt(this.f40798i.f40516b);
        }
    }

    public static e a(DataInput dataInput) {
        d dVar;
        j jVarD;
        int i11;
        int i12;
        int i13 = dataInput.readInt();
        l lVarK = l.K(i13 >>> 28);
        int i14 = ((264241152 & i13) >>> 22) - 32;
        int i15 = (3670016 & i13) >>> 19;
        j$.time.d dVarY = i15 == 0 ? null : j$.time.d.y(i15);
        int i16 = (507904 & i13) >>> 14;
        d dVar2 = d.values()[(i13 & 12288) >>> 12];
        int i17 = (i13 & 4080) >>> 4;
        int i18 = (i13 & 12) >>> 2;
        int i19 = i13 & 3;
        if (i16 == 31) {
            long j11 = dataInput.readInt();
            j jVar = j.f40697e;
            j$.time.temporal.a.SECOND_OF_DAY.c0(j11);
            int i21 = (int) (j11 / 3600);
            long j12 = j11 - ((long) (i21 * 3600));
            int i22 = (int) (j12 / 60);
            dVar = dVar2;
            jVarD = j.D(i21, i22, (int) (j12 - ((long) (i22 * 60))), 0);
        } else {
            dVar = dVar2;
            int i23 = i16 % 24;
            j jVar2 = j.f40697e;
            j$.time.temporal.a.HOUR_OF_DAY.c0(i23);
            jVarD = j.f40700h[i23];
        }
        ZoneOffset zoneOffsetF0 = ZoneOffset.f0(i17 == 255 ? dataInput.readInt() : (i17 - 128) * DescriptorProtos.Edition.EDITION_LEGACY_VALUE);
        if (i18 == 3) {
            i11 = dataInput.readInt();
        } else {
            i11 = (i18 * 1800) + zoneOffsetF0.f40516b;
        }
        ZoneOffset zoneOffsetF02 = ZoneOffset.f0(i11);
        if (i19 == 3) {
            i12 = dataInput.readInt();
        } else {
            i12 = (i19 * 1800) + zoneOffsetF0.f40516b;
        }
        ZoneOffset zoneOffsetF03 = ZoneOffset.f0(i12);
        boolean z11 = i16 == 24;
        Objects.requireNonNull(lVarK, "month");
        Objects.requireNonNull(jVarD, "time");
        d dVar3 = dVar;
        Objects.requireNonNull(dVar3, "timeDefnition");
        if (i14 < -28 || i14 > 31 || i14 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if (z11 && !jVarD.equals(j.f40699g)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if (jVarD.f40704d != 0) {
            throw new IllegalArgumentException("Time's nano-of-second must be zero");
        }
        return new e(lVarK, i14, dVarY, jVarD, z11, dVar3, zoneOffsetF0, zoneOffsetF02, zoneOffsetF03);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f40790a == eVar.f40790a && this.f40791b == eVar.f40791b && this.f40792c == eVar.f40792c && this.f40795f == eVar.f40795f && this.f40793d.equals(eVar.f40793d) && this.f40794e == eVar.f40794e && this.f40796g.equals(eVar.f40796g) && this.f40797h.equals(eVar.f40797h) && this.f40798i.equals(eVar.f40798i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iJ0 = ((this.f40793d.j0() + (this.f40794e ? 1 : 0)) << 15) + (this.f40790a.ordinal() << 11) + ((this.f40791b + 32) << 5);
        j$.time.d dVar = this.f40792c;
        return ((this.f40796g.f40516b ^ (this.f40795f.ordinal() + (iJ0 + ((dVar == null ? 7 : dVar.ordinal()) << 2)))) ^ this.f40797h.f40516b) ^ this.f40798i.f40516b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TransitionRule[");
        sb2.append(this.f40798i.f40516b - this.f40797h.f40516b > 0 ? "Gap " : "Overlap ");
        sb2.append(this.f40797h);
        sb2.append(" to ");
        sb2.append(this.f40798i);
        sb2.append(", ");
        j$.time.d dVar = this.f40792c;
        if (dVar != null) {
            byte b11 = this.f40791b;
            if (b11 == -1) {
                sb2.append(dVar.name());
                sb2.append(" on or before last day of ");
                sb2.append(this.f40790a.name());
            } else if (b11 < 0) {
                sb2.append(dVar.name());
                sb2.append(" on or before last day minus ");
                sb2.append((-this.f40791b) - 1);
                sb2.append(" of ");
                sb2.append(this.f40790a.name());
            } else {
                sb2.append(dVar.name());
                sb2.append(" on or after ");
                sb2.append(this.f40790a.name());
                sb2.append(' ');
                sb2.append((int) this.f40791b);
            }
        } else {
            sb2.append(this.f40790a.name());
            sb2.append(' ');
            sb2.append((int) this.f40791b);
        }
        sb2.append(" at ");
        sb2.append(this.f40794e ? "24:00" : this.f40793d.toString());
        sb2.append(" ");
        sb2.append(this.f40795f);
        sb2.append(", standard offset ");
        sb2.append(this.f40796g);
        sb2.append(']');
        return sb2.toString();
    }
}
