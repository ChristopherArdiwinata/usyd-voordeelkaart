package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements Externalizable {
    private static final long serialVersionUID = -6103370247208168577L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f40528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f40529b;

    public c0() {
    }

    public c0(byte b11, Object obj) {
        this.f40528a = b11;
        this.f40529b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b11 = this.f40528a;
        Object obj = this.f40529b;
        objectOutput.writeByte(b11);
        switch (b11) {
            case 1:
                objectOutput.writeUTF(((a) obj).r());
                return;
            case 2:
                e eVar = (e) obj;
                objectOutput.writeObject(eVar.f40532a);
                objectOutput.writeObject(eVar.f40533b);
                return;
            case 3:
                i iVar = (i) obj;
                objectOutput.writeObject(iVar.f40545a);
                objectOutput.writeObject(iVar.f40546b);
                objectOutput.writeObject(iVar.f40547c);
                return;
            case 4:
                v vVar = (v) obj;
                vVar.getClass();
                objectOutput.writeInt(vVar.h(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(vVar.h(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(vVar.h(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 5:
                objectOutput.writeByte(((w) obj).f40576a);
                return;
            case 6:
                o oVar = (o) obj;
                objectOutput.writeObject(oVar.f40560a);
                objectOutput.writeInt(oVar.h(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(oVar.h(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(oVar.h(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 7:
                a0 a0Var = (a0) obj;
                a0Var.getClass();
                objectOutput.writeInt(a0Var.h(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(a0Var.h(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(a0Var.h(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 8:
                g0 g0Var = (g0) obj;
                g0Var.getClass();
                objectOutput.writeInt(g0Var.h(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(g0Var.h(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(g0Var.h(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 9:
                f fVar = (f) obj;
                objectOutput.writeUTF(fVar.f40536a.r());
                objectOutput.writeInt(fVar.f40537b);
                objectOutput.writeInt(fVar.f40538c);
                objectOutput.writeInt(fVar.f40539d);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Object objOf;
        byte b11 = objectInput.readByte();
        this.f40528a = b11;
        switch (b11) {
            case 1:
                ConcurrentHashMap concurrentHashMap = a.f40523a;
                objOf = j.of(objectInput.readUTF());
                break;
            case 2:
                objOf = ((ChronoLocalDate) objectInput.readObject()).N((j$.time.j) objectInput.readObject());
                break;
            case 3:
                objOf = ((ChronoLocalDateTime) objectInput.readObject()).H((ZoneOffset) objectInput.readObject()).G((ZoneId) objectInput.readObject());
                break;
            case 4:
                LocalDate localDate = v.f40570d;
                int i11 = objectInput.readInt();
                byte b12 = objectInput.readByte();
                byte b13 = objectInput.readByte();
                t.f40568c.getClass();
                objOf = new v(LocalDate.g0(i11, b12, b13));
                break;
            case 5:
                w wVar = w.f40574d;
                objOf = w.s(objectInput.readByte());
                break;
            case 6:
                m mVar = (m) objectInput.readObject();
                int i12 = objectInput.readInt();
                byte b14 = objectInput.readByte();
                byte b15 = objectInput.readByte();
                mVar.getClass();
                objOf = new o(mVar, i12, b14, b15);
                break;
            case 7:
                int i13 = objectInput.readInt();
                byte b16 = objectInput.readByte();
                byte b17 = objectInput.readByte();
                y.f40580c.getClass();
                objOf = new a0(LocalDate.g0(i13 + 1911, b16, b17));
                break;
            case 8:
                int i14 = objectInput.readInt();
                byte b18 = objectInput.readByte();
                byte b19 = objectInput.readByte();
                e0.f40534c.getClass();
                objOf = new g0(LocalDate.g0(i14 - 543, b18, b19));
                break;
            case 9:
                int i15 = f.f40535e;
                objOf = new f(j.of(objectInput.readUTF()), objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
                break;
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
        this.f40529b = objOf;
    }

    private Object readResolve() {
        return this.f40529b;
    }
}
