package r60;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: modifierChecks.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f64738a;

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class a extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f64739b = new a();

        private a() {
            super(false, null);
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class b extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f64740b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String error) {
            super(false, null);
            kotlin.jvm.internal.s.i(error, "error");
            this.f64740b = error;
        }
    }

    /* JADX INFO: compiled from: modifierChecks.kt */
    public static final class c extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f64741b = new c();

        private c() {
            super(true, null);
        }
    }

    public /* synthetic */ g(boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11);
    }

    public final boolean a() {
        return this.f64738a;
    }

    private g(boolean z11) {
        this.f64738a = z11;
    }
}
