package com.google.protobuf;

import com.google.protobuf.n0;
import java.util.Map;

/* JADX INFO: compiled from: MapFieldSchemaLite.java */
/* JADX INFO: loaded from: classes4.dex */
class q0 implements p0 {
    q0() {
    }

    private static <K, V> int a(int i11, Object obj, Object obj2) {
        o0 o0Var = (o0) obj;
        n0 n0Var = (n0) obj2;
        int iA = 0;
        if (o0Var.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : o0Var.entrySet()) {
            iA += n0Var.a(i11, entry.getKey(), entry.getValue());
        }
        return iA;
    }

    private static <K, V> o0<K, V> b(Object obj, Object obj2) {
        o0<K, V> o0VarP = (o0) obj;
        o0<K, V> o0Var = (o0) obj2;
        if (!o0Var.isEmpty()) {
            if (!o0VarP.m()) {
                o0VarP = o0VarP.p();
            }
            o0VarP.o(o0Var);
        }
        return o0VarP;
    }

    @Override // com.google.protobuf.p0
    public Map<?, ?> forMapData(Object obj) {
        return (o0) obj;
    }

    @Override // com.google.protobuf.p0
    public n0.a<?, ?> forMapMetadata(Object obj) {
        return ((n0) obj).c();
    }

    @Override // com.google.protobuf.p0
    public Map<?, ?> forMutableMapData(Object obj) {
        return (o0) obj;
    }

    @Override // com.google.protobuf.p0
    public int getSerializedSize(int i11, Object obj, Object obj2) {
        return a(i11, obj, obj2);
    }

    @Override // com.google.protobuf.p0
    public boolean isImmutable(Object obj) {
        return !((o0) obj).m();
    }

    @Override // com.google.protobuf.p0
    public Object mergeFrom(Object obj, Object obj2) {
        return b(obj, obj2);
    }

    @Override // com.google.protobuf.p0
    public Object newMapField(Object obj) {
        return o0.e().p();
    }

    @Override // com.google.protobuf.p0
    public Object toImmutable(Object obj) {
        ((o0) obj).n();
        return obj;
    }
}
