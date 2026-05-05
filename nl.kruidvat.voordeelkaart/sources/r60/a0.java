package r60;

import kotlin.jvm.internal.DefaultConstructorMarker;
import r60.f;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a0 implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64727a;

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends a0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f64728b;

        public a(int i11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("must have at least ");
            sb2.append(i11);
            sb2.append(" value parameter");
            sb2.append(i11 > 1 ? "s" : "");
            super(sb2.toString(), null);
            this.f64728b = i11;
        }

        @Override // r60.f
        public boolean b(p40.z functionDescriptor) {
            kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
            return functionDescriptor.i().size() >= this.f64728b;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends a0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f64729b;

        public b(int i11) {
            super("must have exactly " + i11 + " value parameters", null);
            this.f64729b = i11;
        }

        @Override // r60.f
        public boolean b(p40.z functionDescriptor) {
            kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
            return functionDescriptor.i().size() == this.f64729b;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends a0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f64730b = new c();

        private c() {
            super("must have no value parameters", null);
        }

        @Override // r60.f
        public boolean b(p40.z functionDescriptor) {
            kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
            return functionDescriptor.i().isEmpty();
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class d extends a0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f64731b = new d();

        private d() {
            super("must have a single value parameter", null);
        }

        @Override // r60.f
        public boolean b(p40.z functionDescriptor) {
            kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
            return functionDescriptor.i().size() == 1;
        }
    }

    public /* synthetic */ a0(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // r60.f
    public String a() {
        return this.f64727a;
    }

    @Override // r60.f
    public /* bridge */ String c(p40.z zVar) {
        return f.a.a(this, zVar);
    }

    private a0(String str) {
        this.f64727a = str;
    }
}
