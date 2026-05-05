package v50;

import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class x {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ x[] $VALUES;
    public static final Set<x> ALL;
    public static final Set<x> ALL_EXCEPT_ANNOTATIONS;
    public static final a Companion;
    private final boolean includeByDefault;
    public static final x VISIBILITY = new x("VISIBILITY", 0, true);
    public static final x MODALITY = new x("MODALITY", 1, true);
    public static final x OVERRIDE = new x("OVERRIDE", 2, true);
    public static final x ANNOTATIONS = new x("ANNOTATIONS", 3, false);
    public static final x INNER = new x("INNER", 4, true);
    public static final x MEMBER_KIND = new x("MEMBER_KIND", 5, true);
    public static final x DATA = new x("DATA", 6, true);
    public static final x INLINE = new x("INLINE", 7, true);
    public static final x EXPECT = new x("EXPECT", 8, true);
    public static final x ACTUAL = new x("ACTUAL", 9, true);
    public static final x CONST = new x("CONST", 10, true);
    public static final x LATEINIT = new x("LATEINIT", 11, true);
    public static final x FUN = new x("FUN", 12, true);
    public static final x VALUE = new x("VALUE", 13, true);

    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        x[] xVarArrA = a();
        $VALUES = xVarArrA;
        $ENTRIES = r30.b.a(xVarArrA);
        Companion = new a(null);
        x[] xVarArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (x xVar : xVarArrValues) {
            if (xVar.includeByDefault) {
                arrayList.add(xVar);
            }
        }
        ALL_EXCEPT_ANNOTATIONS = kotlin.collections.u.p1(arrayList);
        ALL = kotlin.collections.n.u1(values());
    }

    private x(String str, int i11, boolean z11) {
        this.includeByDefault = z11;
    }

    private static final /* synthetic */ x[] a() {
        return new x[]{VISIBILITY, MODALITY, OVERRIDE, ANNOTATIONS, INNER, MEMBER_KIND, DATA, INLINE, EXPECT, ACTUAL, CONST, LATEINIT, FUN, VALUE};
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) $VALUES.clone();
    }
}
