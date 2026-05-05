package t50;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: CallableId.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1083a f71080f = new C1083a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f f71081g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f71082h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f71083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f71084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f71085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f71086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f71087e;

    /* JADX INFO: renamed from: t50.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallableId.kt */
    public static final class C1083a {
        public /* synthetic */ C1083a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C1083a() {
        }
    }

    static {
        f fVar = h.f71122n;
        f71081g = fVar;
        f71082h = c.f71092c.a(fVar);
    }

    private a(c cVar, c cVar2, f fVar, b bVar, c cVar3) {
        this.f71083a = cVar;
        this.f71084b = cVar2;
        this.f71085c = fVar;
        this.f71086d = bVar;
        this.f71087e = cVar3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return s.e(this.f71083a, aVar.f71083a) && s.e(this.f71084b, aVar.f71084b) && s.e(this.f71085c, aVar.f71085c);
    }

    public int hashCode() {
        int iHashCode = (527 + this.f71083a.hashCode()) * 31;
        c cVar = this.f71084b;
        return ((iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31) + this.f71085c.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(r.O(this.f71083a.a(), com.modiface.mfecommon.utils.h.f20778d, '/', false, 4, null));
        sb2.append("/");
        c cVar = this.f71084b;
        if (cVar != null) {
            sb2.append(cVar);
            sb2.append(".");
        }
        sb2.append(this.f71085c);
        return sb2.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(c packageName, f callableName) {
        this(packageName, null, callableName, null, null);
        s.i(packageName, "packageName");
        s.i(callableName, "callableName");
    }
}
