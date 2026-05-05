package c50;

import a50.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: JvmExtensionNodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f12311c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a50.f f12312d = new a50.f(o0.c(g.class));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f12313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<y40.d> f12314b = new ArrayList();

    /* JADX INFO: compiled from: JvmExtensionNodes.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final List<y40.d> a() {
        return this.f12314b;
    }

    public final void b(boolean z11) {
        this.f12313a = z11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!s.e(g.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        s.g(obj, "null cannot be cast to non-null type kotlin.metadata.jvm.internal.JvmTypeExtension");
        g gVar = (g) obj;
        return this.f12313a == gVar.f12313a && s.e(this.f12314b, gVar.f12314b);
    }

    @Override // a50.e
    public a50.f getType() {
        return f12312d;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f12313a) * 31) + this.f12314b.hashCode();
    }
}
