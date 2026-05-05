package v50;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h0 {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ h0[] $VALUES;
    public static final h0 PLAIN = new h0("PLAIN", 0) { // from class: v50.h0.b
        {
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // v50.h0
        public String b(String string) {
            kotlin.jvm.internal.s.i(string, "string");
            return string;
        }
    };
    public static final h0 HTML = new h0("HTML", 1) { // from class: v50.h0.a
        {
            DefaultConstructorMarker defaultConstructorMarker = null;
        }

        @Override // v50.h0
        public String b(String string) {
            kotlin.jvm.internal.s.i(string, "string");
            return x60.r.P(x60.r.P(string, "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null);
        }
    };

    static {
        h0[] h0VarArrA = a();
        $VALUES = h0VarArrA;
        $ENTRIES = r30.b.a(h0VarArrA);
    }

    public /* synthetic */ h0(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i11);
    }

    private static final /* synthetic */ h0[] a() {
        return new h0[]{PLAIN, HTML};
    }

    public static h0 valueOf(String str) {
        return (h0) Enum.valueOf(h0.class, str);
    }

    public static h0[] values() {
        return (h0[]) $VALUES.clone();
    }

    public abstract String b(String str);

    private h0(String str, int i11) {
    }
}
