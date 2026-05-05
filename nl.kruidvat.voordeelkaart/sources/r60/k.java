package r60;

import kotlin.jvm.internal.DefaultConstructorMarker;
import r60.f;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64753a;

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f64754b = new a();

        private a() {
            super("must be a member function", null);
        }

        @Override // r60.f
        public boolean b(p40.z functionDescriptor) {
            kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
            return functionDescriptor.I() != null;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f64755b = new b();

        private b() {
            super("must be a member or an extension function", null);
        }

        @Override // r60.f
        public boolean b(p40.z functionDescriptor) {
            kotlin.jvm.internal.s.i(functionDescriptor, "functionDescriptor");
            return (functionDescriptor.I() == null && functionDescriptor.M() == null) ? false : true;
        }
    }

    public /* synthetic */ k(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // r60.f
    public String a() {
        return this.f64753a;
    }

    @Override // r60.f
    public /* bridge */ String c(p40.z zVar) {
        return f.a.a(this, zVar);
    }

    private k(String str) {
        this.f64753a = str;
    }
}
