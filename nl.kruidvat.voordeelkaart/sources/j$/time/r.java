package j$.time;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f40717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f40718b;

    public r() {
    }

    public r(byte b11, Object obj) {
        this.f40717a = b11;
        this.f40718b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b11 = this.f40717a;
        Object obj = this.f40718b;
        objectOutput.writeByte(b11);
        switch (b11) {
            case 1:
                Duration duration = (Duration) obj;
                objectOutput.writeLong(duration.f40490a);
                objectOutput.writeInt(duration.f40491b);
                return;
            case 2:
                Instant instant = (Instant) obj;
                objectOutput.writeLong(instant.f40493a);
                objectOutput.writeInt(instant.f40494b);
                return;
            case 3:
                LocalDate localDate = (LocalDate) obj;
                objectOutput.writeInt(localDate.f40497a);
                objectOutput.writeByte(localDate.f40498b);
                objectOutput.writeByte(localDate.f40499c);
                return;
            case 4:
                ((j) obj).m0(objectOutput);
                return;
            case 5:
                LocalDateTime localDateTime = (LocalDateTime) obj;
                LocalDate localDate2 = localDateTime.f40502a;
                objectOutput.writeInt(localDate2.f40497a);
                objectOutput.writeByte(localDate2.f40498b);
                objectOutput.writeByte(localDate2.f40499c);
                localDateTime.f40503b.m0(objectOutput);
                return;
            case 6:
                ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
                LocalDateTime localDateTime2 = zonedDateTime.f40518a;
                LocalDate localDate3 = localDateTime2.f40502a;
                objectOutput.writeInt(localDate3.f40497a);
                objectOutput.writeByte(localDate3.f40498b);
                objectOutput.writeByte(localDate3.f40499c);
                localDateTime2.f40503b.m0(objectOutput);
                zonedDateTime.f40519b.i0(objectOutput);
                zonedDateTime.f40520c.Z(objectOutput);
                return;
            case 7:
                objectOutput.writeUTF(((w) obj).f40778b);
                return;
            case 8:
                ((ZoneOffset) obj).i0(objectOutput);
                return;
            case 9:
                q qVar = (q) obj;
                qVar.f40715a.m0(objectOutput);
                qVar.f40716b.i0(objectOutput);
                return;
            case 10:
                OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
                LocalDateTime localDateTime3 = offsetDateTime.f40505a;
                LocalDate localDate4 = localDateTime3.f40502a;
                objectOutput.writeInt(localDate4.f40497a);
                objectOutput.writeByte(localDate4.f40498b);
                objectOutput.writeByte(localDate4.f40499c);
                localDateTime3.f40503b.m0(objectOutput);
                offsetDateTime.f40506b.i0(objectOutput);
                return;
            case 11:
                objectOutput.writeInt(((t) obj).f40722a);
                return;
            case 12:
                v vVar = (v) obj;
                objectOutput.writeInt(vVar.f40775a);
                objectOutput.writeByte(vVar.f40776b);
                return;
            case 13:
                n nVar = (n) obj;
                objectOutput.writeByte(nVar.f40710a);
                objectOutput.writeByte(nVar.f40711b);
                return;
            case 14:
                Period period = (Period) obj;
                objectOutput.writeInt(period.f40508a);
                objectOutput.writeInt(period.f40509b);
                objectOutput.writeInt(period.f40510c);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        byte b11 = objectInput.readByte();
        this.f40717a = b11;
        this.f40718b = a(b11, objectInput);
    }

    public static Object a(byte b11, ObjectInput objectInput) throws IOException {
        switch (b11) {
            case 1:
                Duration duration = Duration.f40489c;
                long j11 = objectInput.readLong();
                long j12 = objectInput.readInt();
                return Duration.D(Math.addExact(j11, Math.floorDiv(j12, 1000000000L)), (int) Math.floorMod(j12, 1000000000L));
            case 2:
                Instant instant = Instant.f40492c;
                return Instant.ofEpochSecond(objectInput.readLong(), objectInput.readInt());
            case 3:
                LocalDate localDate = LocalDate.f40495d;
                return LocalDate.g0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case 4:
                return j.h0(objectInput);
            case 5:
                LocalDateTime localDateTime = LocalDateTime.f40500c;
                LocalDate localDate2 = LocalDate.f40495d;
                return LocalDateTime.I(LocalDate.g0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), j.h0(objectInput));
            case 6:
                LocalDateTime localDateTime2 = LocalDateTime.f40500c;
                LocalDate localDate3 = LocalDate.f40495d;
                LocalDateTime localDateTimeI = LocalDateTime.I(LocalDate.g0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), j.h0(objectInput));
                ZoneOffset zoneOffsetH0 = ZoneOffset.h0(objectInput);
                ZoneId zoneId = (ZoneId) a(objectInput.readByte(), objectInput);
                Objects.requireNonNull(zoneId, "zone");
                if (!(zoneId instanceof ZoneOffset) || zoneOffsetH0.equals(zoneId)) {
                    return new ZonedDateTime(localDateTimeI, zoneId, zoneOffsetH0);
                }
                throw new IllegalArgumentException("ZoneId must match ZoneOffset");
            case 7:
                int i11 = w.f40777d;
                return ZoneId.I(objectInput.readUTF(), false);
            case 8:
                return ZoneOffset.h0(objectInput);
            case 9:
                int i12 = q.f40714c;
                return new q(j.h0(objectInput), ZoneOffset.h0(objectInput));
            case 10:
                int i13 = OffsetDateTime.f40504c;
                LocalDate localDate4 = LocalDate.f40495d;
                return new OffsetDateTime(LocalDateTime.I(LocalDate.g0(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), j.h0(objectInput)), ZoneOffset.h0(objectInput));
            case 11:
                int i14 = t.f40721b;
                return t.y(objectInput.readInt());
            case 12:
                int i15 = v.f40774c;
                int i16 = objectInput.readInt();
                byte b12 = objectInput.readByte();
                j$.time.temporal.a.YEAR.c0(i16);
                j$.time.temporal.a.MONTH_OF_YEAR.c0(b12);
                return new v(i16, b12);
            case 13:
                int i17 = n.f40709c;
                byte b13 = objectInput.readByte();
                byte b14 = objectInput.readByte();
                l lVarK = l.K(b13);
                Objects.requireNonNull(lVarK, "month");
                j$.time.temporal.a.DAY_OF_MONTH.c0(b14);
                if (b14 <= lVarK.I()) {
                    return new n(lVarK.getValue(), b14);
                }
                throw new DateTimeException("Illegal value for DayOfMonth field, value " + ((int) b14) + " is not valid for month " + lVarK.name());
            case 14:
                Period period = Period.f40507d;
                return Period.a(objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.f40718b;
    }
}
