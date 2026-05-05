package t50;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: FqName.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f71092c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f71093d = new c("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f71094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient c f71095b;

    /* JADX INFO: compiled from: FqName.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(f shortName) {
            s.i(shortName, "shortName");
            return new c(d.f71096e.a(shortName));
        }

        private a() {
        }
    }

    public c(String fqName) {
        s.i(fqName, "fqName");
        this.f71094a = new d(fqName, this);
    }

    public final String a() {
        return this.f71094a.a();
    }

    public final c b(f name) {
        s.i(name, "name");
        return new c(this.f71094a.b(name), this);
    }

    public final boolean c() {
        return this.f71094a.e();
    }

    public final c d() {
        c cVar = this.f71095b;
        if (cVar != null) {
            return cVar;
        }
        if (c()) {
            throw new IllegalStateException("root");
        }
        c cVar2 = new c(this.f71094a.g());
        this.f71095b = cVar2;
        return cVar2;
    }

    public final List<f> e() {
        return this.f71094a.h();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && s.e(this.f71094a, ((c) obj).f71094a);
    }

    public final f f() {
        return this.f71094a.j();
    }

    public final f g() {
        return this.f71094a.k();
    }

    public final boolean h(f segment) {
        s.i(segment, "segment");
        return this.f71094a.l(segment);
    }

    public int hashCode() {
        return this.f71094a.hashCode();
    }

    public final d i() {
        return this.f71094a;
    }

    public String toString() {
        return this.f71094a.toString();
    }

    public c(d fqName) {
        s.i(fqName, "fqName");
        this.f71094a = fqName;
    }

    private c(d dVar, c cVar) {
        this.f71094a = dVar;
        this.f71095b = cVar;
    }
}
