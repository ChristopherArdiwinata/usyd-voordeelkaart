package n40;

import com.modiface.mfecommon.utils.h;
import kotlin.jvm.internal.s;
import m40.p;

/* JADX INFO: compiled from: FunctionTypeKind.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t50.c f51080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f51081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f51082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t50.b f51083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f51084e;

    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class a extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f51085f = new a();

        private a() {
            super(p.B, "Function", false, null, true);
        }
    }

    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class b extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f51086f = new b();

        private b() {
            super(p.f49257y, "KFunction", true, null, false);
        }
    }

    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class c extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f51087f = new c();

        private c() {
            super(p.f49257y, "KSuspendFunction", true, null, false);
        }
    }

    /* JADX INFO: compiled from: FunctionTypeKind.kt */
    public static final class d extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final d f51088f = new d();

        private d() {
            super(p.f49251s, "SuspendFunction", false, null, true);
        }
    }

    public f(t50.c packageFqName, String classNamePrefix, boolean z11, t50.b bVar, boolean z12) {
        s.i(packageFqName, "packageFqName");
        s.i(classNamePrefix, "classNamePrefix");
        this.f51080a = packageFqName;
        this.f51081b = classNamePrefix;
        this.f51082c = z11;
        this.f51083d = bVar;
        this.f51084e = z12;
    }

    public final String a() {
        return this.f51081b;
    }

    public final t50.c b() {
        return this.f51080a;
    }

    public final t50.f c(int i11) {
        t50.f fVarI = t50.f.i(this.f51081b + i11);
        s.h(fVarI, "identifier(...)");
        return fVarI;
    }

    public String toString() {
        return this.f51080a + h.f20778d + this.f51081b + 'N';
    }
}
