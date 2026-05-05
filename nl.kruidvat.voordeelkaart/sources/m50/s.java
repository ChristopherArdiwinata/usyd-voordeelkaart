package m50;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: methodSignatureMapping.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f49431a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f49432b = new d(b60.e.BOOLEAN);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f49433c = new d(b60.e.CHAR);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final d f49434d = new d(b60.e.BYTE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final d f49435e = new d(b60.e.SHORT);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final d f49436f = new d(b60.e.INT);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final d f49437g = new d(b60.e.FLOAT);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final d f49438h = new d(b60.e.LONG);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final d f49439i = new d(b60.e.DOUBLE);

    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class a extends s {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final s f49440j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(s elementType) {
            super(null);
            kotlin.jvm.internal.s.i(elementType, "elementType");
            this.f49440j = elementType;
        }

        public final s i() {
            return this.f49440j;
        }
    }

    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a() {
            return s.f49432b;
        }

        public final d b() {
            return s.f49434d;
        }

        public final d c() {
            return s.f49433c;
        }

        public final d d() {
            return s.f49439i;
        }

        public final d e() {
            return s.f49437g;
        }

        public final d f() {
            return s.f49436f;
        }

        public final d g() {
            return s.f49438h;
        }

        public final d h() {
            return s.f49435e;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class c extends s {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f49441j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String internalName) {
            super(null);
            kotlin.jvm.internal.s.i(internalName, "internalName");
            this.f49441j = internalName;
        }

        public final String i() {
            return this.f49441j;
        }
    }

    /* JADX INFO: compiled from: methodSignatureMapping.kt */
    public static final class d extends s {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final b60.e f49442j;

        public d(b60.e eVar) {
            super(null);
            this.f49442j = eVar;
        }

        public final b60.e i() {
            return this.f49442j;
        }
    }

    public /* synthetic */ s(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public String toString() {
        return u.f49443a.d(this);
    }

    private s() {
    }
}
