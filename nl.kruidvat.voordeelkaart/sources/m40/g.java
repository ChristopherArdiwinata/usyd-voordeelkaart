package m40;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DefaultBuiltIns.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f49200h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final l30.m<g> f49201i = l30.n.b(f.f49199a);

    /* JADX INFO: compiled from: DefaultBuiltIns.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g a() {
            return (g) g.f49201i.getValue();
        }

        private a() {
        }
    }

    public g() {
        this(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g G0() {
        return new g(false, 1, null);
    }

    public g(boolean z11) {
        super(new j60.f("DefaultBuiltIns"));
        if (z11) {
            f(false);
        }
    }

    public /* synthetic */ g(boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? true : z11);
    }
}
