package com.google.protobuf;

import com.google.protobuf.u0;
import com.google.protobuf.y;
import com.google.protobuf.z1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionSchemaLite.java */
/* JADX INFO: loaded from: classes4.dex */
final class r extends q<y.d> {

    /* JADX INFO: compiled from: ExtensionSchemaLite.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20478a;

        static {
            int[] iArr = new int[z1.b.values().length];
            f20478a = iArr;
            try {
                iArr[z1.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20478a[z1.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20478a[z1.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20478a[z1.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20478a[z1.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20478a[z1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20478a[z1.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20478a[z1.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20478a[z1.b.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20478a[z1.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20478a[z1.b.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f20478a[z1.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f20478a[z1.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f20478a[z1.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f20478a[z1.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f20478a[z1.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f20478a[z1.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f20478a[z1.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    r() {
    }

    @Override // com.google.protobuf.q
    int a(Map.Entry<?, ?> entry) {
        return ((y.d) entry.getKey()).getNumber();
    }

    @Override // com.google.protobuf.q
    Object b(p pVar, u0 u0Var, int i11) {
        return pVar.a(u0Var, i11);
    }

    @Override // com.google.protobuf.q
    u<y.d> c(Object obj) {
        return ((y.c) obj).extensions;
    }

    @Override // com.google.protobuf.q
    u<y.d> d(Object obj) {
        return ((y.c) obj).X();
    }

    @Override // com.google.protobuf.q
    boolean e(u0 u0Var) {
        return u0Var instanceof y.c;
    }

    @Override // com.google.protobuf.q
    void f(Object obj) {
        c(obj).u();
    }

    @Override // com.google.protobuf.q
    <UT, UB> UB g(Object obj, k1 k1Var, Object obj2, p pVar, u<y.d> uVar, UB ub2, t1<UT, UB> t1Var) throws IOException {
        Object objValueOf;
        Object objI;
        ArrayList arrayList;
        y.e eVar = (y.e) obj2;
        int iC = eVar.c();
        if (eVar.f20565b.isRepeated() && eVar.f20565b.isPacked()) {
            switch (a.f20478a[eVar.a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    k1Var.readDoubleList(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    k1Var.readFloatList(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    k1Var.readInt64List(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    k1Var.readUInt64List(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    k1Var.readInt32List(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    k1Var.readFixed64List(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    k1Var.readFixed32List(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    k1Var.readBoolList(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    k1Var.readUInt32List(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    k1Var.readSFixed32List(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    k1Var.readSFixed64List(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    k1Var.readSInt32List(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    k1Var.readSInt64List(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    k1Var.readEnumList(arrayList);
                    ub2 = (UB) o1.z(obj, iC, arrayList, eVar.f20565b.b(), ub2, t1Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f20565b.getLiteType());
            }
            uVar.y(eVar.f20565b, arrayList);
            return ub2;
        }
        if (eVar.a() != z1.b.ENUM) {
            switch (a.f20478a[eVar.a().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(k1Var.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(k1Var.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(k1Var.readInt64());
                    break;
                case 4:
                    objValueOf = Long.valueOf(k1Var.readUInt64());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(k1Var.readInt32());
                    break;
                case 6:
                    objValueOf = Long.valueOf(k1Var.readFixed64());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(k1Var.readFixed32());
                    break;
                case 8:
                    objValueOf = Boolean.valueOf(k1Var.readBool());
                    break;
                case 9:
                    objValueOf = Integer.valueOf(k1Var.readUInt32());
                    break;
                case 10:
                    objValueOf = Integer.valueOf(k1Var.readSFixed32());
                    break;
                case 11:
                    objValueOf = Long.valueOf(k1Var.readSFixed64());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(k1Var.readSInt32());
                    break;
                case 13:
                    objValueOf = Long.valueOf(k1Var.readSInt64());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    objValueOf = k1Var.readBytes();
                    break;
                case 16:
                    objValueOf = k1Var.readString();
                    break;
                case 17:
                    if (!eVar.d()) {
                        Object objI2 = uVar.i(eVar.f20565b);
                        if (objI2 instanceof y) {
                            m1 m1VarD = h1.a().d(objI2);
                            if (!((y) objI2).G()) {
                                Object objNewInstance = m1VarD.newInstance();
                                m1VarD.mergeFrom(objNewInstance, objI2);
                                uVar.y(eVar.f20565b, objNewInstance);
                                objI2 = objNewInstance;
                            }
                            k1Var.f(objI2, m1VarD, pVar);
                            return ub2;
                        }
                    }
                    objValueOf = k1Var.c(eVar.b().getClass(), pVar);
                    break;
                case 18:
                    if (!eVar.d()) {
                        Object objI3 = uVar.i(eVar.f20565b);
                        if (objI3 instanceof y) {
                            m1 m1VarD2 = h1.a().d(objI3);
                            if (!((y) objI3).G()) {
                                Object objNewInstance2 = m1VarD2.newInstance();
                                m1VarD2.mergeFrom(objNewInstance2, objI3);
                                uVar.y(eVar.f20565b, objNewInstance2);
                                objI3 = objNewInstance2;
                            }
                            k1Var.g(objI3, m1VarD2, pVar);
                            return ub2;
                        }
                    }
                    objValueOf = k1Var.e(eVar.b().getClass(), pVar);
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int int32 = k1Var.readInt32();
            if (eVar.f20565b.b().findValueByNumber(int32) == null) {
                return (UB) o1.J(obj, iC, int32, ub2, t1Var);
            }
            objValueOf = Integer.valueOf(int32);
        }
        if (eVar.d()) {
            uVar.a(eVar.f20565b, objValueOf);
            return ub2;
        }
        int i11 = a.f20478a[eVar.a().ordinal()];
        if ((i11 == 17 || i11 == 18) && (objI = uVar.i(eVar.f20565b)) != null) {
            objValueOf = b0.h(objI, objValueOf);
        }
        uVar.y(eVar.f20565b, objValueOf);
        return ub2;
    }

    @Override // com.google.protobuf.q
    void h(k1 k1Var, Object obj, p pVar, u<y.d> uVar) throws IOException {
        y.e eVar = (y.e) obj;
        uVar.y(eVar.f20565b, k1Var.e(eVar.b().getClass(), pVar));
    }

    @Override // com.google.protobuf.q
    void i(i iVar, Object obj, p pVar, u<y.d> uVar) throws IOException {
        y.e eVar = (y.e) obj;
        u0.a aVarNewBuilderForType = eVar.b().newBuilderForType();
        j jVarY = iVar.y();
        aVarNewBuilderForType.b0(jVarY, pVar);
        uVar.y(eVar.f20565b, aVarNewBuilderForType.buildPartial());
        jVarY.a(0);
    }

    @Override // com.google.protobuf.q
    void j(a2 a2Var, Map.Entry<?, ?> entry) throws IOException {
        y.d dVar = (y.d) entry.getKey();
        if (!dVar.isRepeated()) {
            switch (a.f20478a[dVar.getLiteType().ordinal()]) {
                case 1:
                    a2Var.writeDouble(dVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    a2Var.writeFloat(dVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    a2Var.writeInt64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    a2Var.writeUInt64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    a2Var.writeInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    a2Var.writeFixed64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    a2Var.writeFixed32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    a2Var.writeBool(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    a2Var.writeUInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    a2Var.writeSFixed32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    a2Var.writeSFixed64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    a2Var.writeSInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    a2Var.writeSInt64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    a2Var.writeInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    a2Var.c(dVar.getNumber(), (i) entry.getValue());
                    break;
                case 16:
                    a2Var.writeString(dVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    a2Var.b(dVar.getNumber(), entry.getValue(), h1.a().c(entry.getValue().getClass()));
                    break;
                case 18:
                    a2Var.e(dVar.getNumber(), entry.getValue(), h1.a().c(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f20478a[dVar.getLiteType().ordinal()]) {
            case 1:
                o1.O(dVar.getNumber(), (List) entry.getValue(), a2Var, dVar.isPacked());
                break;
            case 2:
                o1.S(dVar.getNumber(), (List) entry.getValue(), a2Var, dVar.isPacked());
                break;
            case 3:
                o1.V(dVar.getNumber(), (List) entry.getValue(), a2Var, dVar.isPacked());
                break;
            case 4:
                o1.d0(dVar.getNumber(), (List) entry.getValue(), a2Var, dVar.isPacked());
                break;
            case 5:
                o1.U(dVar.getNumber(), (List) entry.getValue(), a2Var, dVar.isPacked());
                break;
            case 6:
                o1.R(dVar.getNumber(), (List) entry.getValue(), a2Var, dVar.isPacked());
                break;
            case 7:
                o1.Q(dVar.getNumber(), (List) entry.getValue(), a2Var, dVar.isPacked());
                break;
            case 8:
                o1.M(dVar.getNumber(), (List) entry.getValue(), a2Var, dVar.isPacked());
                break;
            case 9:
                o1.c0(dVar.getNumber(), (List) entry.getValue(), a2Var, dVar.isPacked());
                break;
            case 10:
                o1.X(dVar.getNumber(), (List) entry.getValue(), a2Var, dVar.isPacked());
                break;
            case 11:
                o1.Y(dVar.getNumber(), (List) entry.getValue(), a2Var, dVar.isPacked());
                break;
            case 12:
                o1.Z(dVar.getNumber(), (List) entry.getValue(), a2Var, dVar.isPacked());
                break;
            case 13:
                o1.a0(dVar.getNumber(), (List) entry.getValue(), a2Var, dVar.isPacked());
                break;
            case 14:
                o1.U(dVar.getNumber(), (List) entry.getValue(), a2Var, dVar.isPacked());
                break;
            case 15:
                o1.N(dVar.getNumber(), (List) entry.getValue(), a2Var);
                break;
            case 16:
                o1.b0(dVar.getNumber(), (List) entry.getValue(), a2Var);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    o1.T(dVar.getNumber(), (List) entry.getValue(), a2Var, h1.a().c(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    o1.W(dVar.getNumber(), (List) entry.getValue(), a2Var, h1.a().c(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
