package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.p0;
import com.google.crypto.tink.shaded.protobuf.q1;
import com.google.crypto.tink.shaded.protobuf.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionSchemaLite.java */
/* JADX INFO: loaded from: classes4.dex */
final class q extends p<x.d> {

    /* JADX INFO: compiled from: ExtensionSchemaLite.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18878a;

        static {
            int[] iArr = new int[q1.b.values().length];
            f18878a = iArr;
            try {
                iArr[q1.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18878a[q1.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18878a[q1.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18878a[q1.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18878a[q1.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18878a[q1.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18878a[q1.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18878a[q1.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f18878a[q1.b.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f18878a[q1.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f18878a[q1.b.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f18878a[q1.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f18878a[q1.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f18878a[q1.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f18878a[q1.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f18878a[q1.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f18878a[q1.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f18878a[q1.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    q() {
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p
    int a(Map.Entry<?, ?> entry) {
        return ((x.d) entry.getKey()).getNumber();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p
    Object b(o oVar, p0 p0Var, int i11) {
        return oVar.a(p0Var, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p
    t<x.d> c(Object obj) {
        return ((x.c) obj).extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p
    t<x.d> d(Object obj) {
        return ((x.c) obj).N();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p
    boolean e(p0 p0Var) {
        return p0Var instanceof x.c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p
    void f(Object obj) {
        c(obj).t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p
    <UT, UB> UB g(Object obj, d1 d1Var, Object obj2, o oVar, t<x.d> tVar, UB ub2, k1<UT, UB> k1Var) throws IOException {
        Object objValueOf;
        Object objI;
        ArrayList arrayList;
        x.e eVar = (x.e) obj2;
        int iC = eVar.c();
        if (eVar.f18933b.isRepeated() && eVar.f18933b.isPacked()) {
            switch (a.f18878a[eVar.a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    d1Var.readDoubleList(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    d1Var.readFloatList(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    d1Var.readInt64List(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    d1Var.readUInt64List(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    d1Var.readInt32List(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    d1Var.readFixed64List(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    d1Var.readFixed32List(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    d1Var.readBoolList(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    d1Var.readUInt32List(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    d1Var.readSFixed32List(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    d1Var.readSFixed64List(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    d1Var.readSInt32List(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    d1Var.readSInt64List(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    d1Var.readEnumList(arrayList);
                    ub2 = (UB) g1.z(obj, iC, arrayList, eVar.f18933b.b(), ub2, k1Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f18933b.getLiteType());
            }
            tVar.x(eVar.f18933b, arrayList);
            return ub2;
        }
        if (eVar.a() != q1.b.ENUM) {
            switch (a.f18878a[eVar.a().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(d1Var.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(d1Var.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(d1Var.readInt64());
                    break;
                case 4:
                    objValueOf = Long.valueOf(d1Var.readUInt64());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(d1Var.readInt32());
                    break;
                case 6:
                    objValueOf = Long.valueOf(d1Var.readFixed64());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(d1Var.readFixed32());
                    break;
                case 8:
                    objValueOf = Boolean.valueOf(d1Var.readBool());
                    break;
                case 9:
                    objValueOf = Integer.valueOf(d1Var.readUInt32());
                    break;
                case 10:
                    objValueOf = Integer.valueOf(d1Var.readSFixed32());
                    break;
                case 11:
                    objValueOf = Long.valueOf(d1Var.readSFixed64());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(d1Var.readSInt32());
                    break;
                case 13:
                    objValueOf = Long.valueOf(d1Var.readSInt64());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    objValueOf = d1Var.readBytes();
                    break;
                case 16:
                    objValueOf = d1Var.readString();
                    break;
                case 17:
                    if (!eVar.d()) {
                        Object objI2 = tVar.i(eVar.f18933b);
                        if (objI2 instanceof x) {
                            e1 e1VarD = a1.a().d(objI2);
                            if (!((x) objI2).x()) {
                                Object objNewInstance = e1VarD.newInstance();
                                e1VarD.mergeFrom(objNewInstance, objI2);
                                tVar.x(eVar.f18933b, objNewInstance);
                                objI2 = objNewInstance;
                            }
                            d1Var.a(objI2, e1VarD, oVar);
                            return ub2;
                        }
                    }
                    objValueOf = d1Var.b(eVar.b().getClass(), oVar);
                    break;
                case 18:
                    if (!eVar.d()) {
                        Object objI3 = tVar.i(eVar.f18933b);
                        if (objI3 instanceof x) {
                            e1 e1VarD2 = a1.a().d(objI3);
                            if (!((x) objI3).x()) {
                                Object objNewInstance2 = e1VarD2.newInstance();
                                e1VarD2.mergeFrom(objNewInstance2, objI3);
                                tVar.x(eVar.f18933b, objNewInstance2);
                                objI3 = objNewInstance2;
                            }
                            d1Var.d(objI3, e1VarD2, oVar);
                            return ub2;
                        }
                    }
                    objValueOf = d1Var.f(eVar.b().getClass(), oVar);
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int int32 = d1Var.readInt32();
            if (eVar.f18933b.b().findValueByNumber(int32) == null) {
                return (UB) g1.L(obj, iC, int32, ub2, k1Var);
            }
            objValueOf = Integer.valueOf(int32);
        }
        if (eVar.d()) {
            tVar.a(eVar.f18933b, objValueOf);
            return ub2;
        }
        int i11 = a.f18878a[eVar.a().ordinal()];
        if ((i11 == 17 || i11 == 18) && (objI = tVar.i(eVar.f18933b)) != null) {
            objValueOf = z.h(objI, objValueOf);
        }
        tVar.x(eVar.f18933b, objValueOf);
        return ub2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p
    void h(d1 d1Var, Object obj, o oVar, t<x.d> tVar) throws IOException {
        x.e eVar = (x.e) obj;
        tVar.x(eVar.f18933b, d1Var.f(eVar.b().getClass(), oVar));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p
    void i(h hVar, Object obj, o oVar, t<x.d> tVar) throws IOException {
        x.e eVar = (x.e) obj;
        p0.a aVarNewBuilderForType = eVar.b().newBuilderForType();
        i iVarO = hVar.o();
        aVarNewBuilderForType.o0(iVarO, oVar);
        tVar.x(eVar.f18933b, aVarNewBuilderForType.buildPartial());
        iVarO.a(0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.p
    void j(r1 r1Var, Map.Entry<?, ?> entry) throws IOException {
        x.d dVar = (x.d) entry.getKey();
        if (!dVar.isRepeated()) {
            switch (a.f18878a[dVar.getLiteType().ordinal()]) {
                case 1:
                    r1Var.writeDouble(dVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    r1Var.writeFloat(dVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    r1Var.writeInt64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    r1Var.writeUInt64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    r1Var.writeInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    r1Var.writeFixed64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    r1Var.writeFixed32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    r1Var.writeBool(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    r1Var.writeUInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    r1Var.writeSFixed32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    r1Var.writeSFixed64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    r1Var.writeSInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    r1Var.writeSInt64(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    r1Var.writeInt32(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    r1Var.d(dVar.getNumber(), (h) entry.getValue());
                    break;
                case 16:
                    r1Var.writeString(dVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    r1Var.b(dVar.getNumber(), entry.getValue(), a1.a().c(entry.getValue().getClass()));
                    break;
                case 18:
                    r1Var.e(dVar.getNumber(), entry.getValue(), a1.a().c(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f18878a[dVar.getLiteType().ordinal()]) {
            case 1:
                g1.P(dVar.getNumber(), (List) entry.getValue(), r1Var, dVar.isPacked());
                break;
            case 2:
                g1.T(dVar.getNumber(), (List) entry.getValue(), r1Var, dVar.isPacked());
                break;
            case 3:
                g1.W(dVar.getNumber(), (List) entry.getValue(), r1Var, dVar.isPacked());
                break;
            case 4:
                g1.e0(dVar.getNumber(), (List) entry.getValue(), r1Var, dVar.isPacked());
                break;
            case 5:
                g1.V(dVar.getNumber(), (List) entry.getValue(), r1Var, dVar.isPacked());
                break;
            case 6:
                g1.S(dVar.getNumber(), (List) entry.getValue(), r1Var, dVar.isPacked());
                break;
            case 7:
                g1.R(dVar.getNumber(), (List) entry.getValue(), r1Var, dVar.isPacked());
                break;
            case 8:
                g1.N(dVar.getNumber(), (List) entry.getValue(), r1Var, dVar.isPacked());
                break;
            case 9:
                g1.d0(dVar.getNumber(), (List) entry.getValue(), r1Var, dVar.isPacked());
                break;
            case 10:
                g1.Y(dVar.getNumber(), (List) entry.getValue(), r1Var, dVar.isPacked());
                break;
            case 11:
                g1.Z(dVar.getNumber(), (List) entry.getValue(), r1Var, dVar.isPacked());
                break;
            case 12:
                g1.a0(dVar.getNumber(), (List) entry.getValue(), r1Var, dVar.isPacked());
                break;
            case 13:
                g1.b0(dVar.getNumber(), (List) entry.getValue(), r1Var, dVar.isPacked());
                break;
            case 14:
                g1.V(dVar.getNumber(), (List) entry.getValue(), r1Var, dVar.isPacked());
                break;
            case 15:
                g1.O(dVar.getNumber(), (List) entry.getValue(), r1Var);
                break;
            case 16:
                g1.c0(dVar.getNumber(), (List) entry.getValue(), r1Var);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    g1.U(dVar.getNumber(), (List) entry.getValue(), r1Var, a1.a().c(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    g1.X(dVar.getNumber(), (List) entry.getValue(), r1Var, a1.a().c(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}
