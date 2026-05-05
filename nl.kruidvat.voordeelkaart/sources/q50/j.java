package q50;

import java.util.List;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import o50.w;
import o50.x;

/* JADX INFO: compiled from: VersionRequirement.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f62522b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final j f62523c = new j(u.n());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<w> f62524a;

    /* JADX INFO: compiled from: VersionRequirement.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a(x table) {
            s.i(table, "table");
            if (table.p() == 0) {
                return b();
            }
            List<w> listQ = table.q();
            s.h(listQ, "getRequirementList(...)");
            return new j(listQ, null);
        }

        public final j b() {
            return j.f62523c;
        }

        private a() {
        }
    }

    public /* synthetic */ j(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    public final w b(int i11) {
        return (w) u.v0(this.f62524a, i11);
    }

    private j(List<w> list) {
        this.f62524a = list;
    }
}
