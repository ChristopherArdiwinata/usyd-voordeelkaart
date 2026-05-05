package m40;

import java.util.Set;
import kotlin.collections.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PrimitiveType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class m {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ m[] $VALUES;
    public static final m BOOLEAN = new m("BOOLEAN", 0, "Boolean");
    public static final m BYTE;
    public static final m CHAR;
    public static final a Companion;
    public static final m DOUBLE;
    public static final m FLOAT;
    public static final m INT;
    public static final m LONG;
    public static final Set<m> NUMBER_TYPES;
    public static final m SHORT;
    private final l30.m arrayTypeFqName$delegate;
    private final t50.f arrayTypeName;
    private final l30.m typeFqName$delegate;
    private final t50.f typeName;

    /* JADX INFO: compiled from: PrimitiveType.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        m mVar = new m("CHAR", 1, "Char");
        CHAR = mVar;
        m mVar2 = new m("BYTE", 2, "Byte");
        BYTE = mVar2;
        m mVar3 = new m("SHORT", 3, "Short");
        SHORT = mVar3;
        m mVar4 = new m("INT", 4, "Int");
        INT = mVar4;
        m mVar5 = new m("FLOAT", 5, "Float");
        FLOAT = mVar5;
        m mVar6 = new m("LONG", 6, "Long");
        LONG = mVar6;
        m mVar7 = new m("DOUBLE", 7, com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.f21674h2);
        DOUBLE = mVar7;
        m[] mVarArrA = a();
        $VALUES = mVarArrA;
        $ENTRIES = r30.b.a(mVarArrA);
        Companion = new a(null);
        NUMBER_TYPES = a1.i(mVar, mVar2, mVar3, mVar4, mVar5, mVar6, mVar7);
    }

    private m(String str, int i11, String str2) {
        t50.f fVarI = t50.f.i(str2);
        kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
        this.typeName = fVarI;
        t50.f fVarI2 = t50.f.i(str2 + "Array");
        kotlin.jvm.internal.s.h(fVarI2, "identifier(...)");
        this.arrayTypeName = fVarI2;
        l30.q qVar = l30.q.PUBLICATION;
        this.typeFqName$delegate = l30.n.a(qVar, new k(this));
        this.arrayTypeFqName$delegate = l30.n.a(qVar, new l(this));
    }

    private static final /* synthetic */ m[] a() {
        return new m[]{BOOLEAN, CHAR, BYTE, SHORT, INT, FLOAT, LONG, DOUBLE};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t50.c d(m mVar) {
        return p.B.b(mVar.arrayTypeName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t50.c l(m mVar) {
        return p.B.b(mVar.typeName);
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) $VALUES.clone();
    }

    public final t50.c h() {
        return (t50.c) this.arrayTypeFqName$delegate.getValue();
    }

    public final t50.f i() {
        return this.arrayTypeName;
    }

    public final t50.c j() {
        return (t50.c) this.typeFqName$delegate.getValue();
    }

    public final t50.f k() {
        return this.typeName;
    }
}
