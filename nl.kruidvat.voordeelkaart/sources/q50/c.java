package q50;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: MetadataVersion.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends q50.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f62501h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f62502i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f62503j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f62504k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f62505g;

    /* JADX INFO: compiled from: MetadataVersion.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        c cVar = new c(2, 2, 0);
        f62502i = cVar;
        f62503j = cVar.m();
        f62504k = new c(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int[] versionArray, boolean z11) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        s.i(versionArray, "versionArray");
        this.f62505g = z11;
    }

    private final boolean i(c cVar) {
        if ((a() == 1 && b() == 0) || a() == 0) {
            return false;
        }
        return !l(cVar);
    }

    private final boolean l(c cVar) {
        if (a() > cVar.a()) {
            return true;
        }
        return a() >= cVar.a() && b() > cVar.b();
    }

    public final boolean h(c metadataVersionFromLanguageVersion) {
        s.i(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        return i(metadataVersionFromLanguageVersion.k(this.f62505g));
    }

    public final boolean j() {
        return this.f62505g;
    }

    public final c k(boolean z11) {
        c cVar = z11 ? f62502i : f62503j;
        return cVar.l(this) ? cVar : this;
    }

    public final c m() {
        return (a() == 1 && b() == 9) ? new c(2, 0, 0) : new c(a(), b() + 1, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(int... numbers) {
        this(numbers, false);
        s.i(numbers, "numbers");
    }
}
