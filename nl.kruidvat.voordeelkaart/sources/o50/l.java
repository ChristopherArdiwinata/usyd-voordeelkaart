package o50;

import kotlin.reflect.jvm.internal.impl.protobuf.i;

/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes5.dex */
public enum l implements i.a {
    FINAL(0, 0),
    OPEN(1, 1),
    ABSTRACT(2, 2),
    SEALED(3, 3);

    private static i.b<l> internalValueMap = new i.b<l>() { // from class: o50.l.a
        @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l findValueByNumber(int i11) {
            return l.a(i11);
        }
    };
    private final int value;

    l(int i11, int i12) {
        this.value = i12;
    }

    public static l a(int i11) {
        if (i11 == 0) {
            return FINAL;
        }
        if (i11 == 1) {
            return OPEN;
        }
        if (i11 == 2) {
            return ABSTRACT;
        }
        if (i11 != 3) {
            return null;
        }
        return SEALED;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.i.a
    public final int getNumber() {
        return this.value;
    }
}
