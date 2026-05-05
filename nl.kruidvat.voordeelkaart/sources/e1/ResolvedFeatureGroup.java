package e1;

import b1.m1;
import b1.y0;
import com.adyen.threeds2.R;
import g1.b;
import i1.d0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: e1.b, reason: from toString */
/* JADX INFO: compiled from: ResolvedFeatureGroup.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\nB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, d2 = {"Le1/b;", "", "", "Ld1/b;", "features", "<init>", "(Ljava/util/Set;)V", "", "toString", "()Ljava/lang/String;", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "b", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ResolvedFeatureGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Set<d1.b> features;

    /* JADX INFO: renamed from: e1.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ResolvedFeatureGroup.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Le1/b$a;", "", "<init>", "()V", "Lb1/m1;", "Li1/d0;", "cameraInfoInternal", "Lg1/c;", "resolver", "Le1/b;", "b", "(Lb1/m1;Li1/d0;Lg1/c;)Le1/b;", "", "TAG", "Ljava/lang/String;", "camera-core_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ResolvedFeatureGroup c(Companion companion, m1 m1Var, d0 d0Var, g1.c cVar, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                cVar = new g1.a(d0Var);
            }
            return companion.b(m1Var, d0Var, cVar);
        }

        public final ResolvedFeatureGroup a(m1 m1Var, d0 cameraInfoInternal) {
            s.i(m1Var, "<this>");
            s.i(cameraInfoInternal, "cameraInfoInternal");
            return c(this, m1Var, cameraInfoInternal, null, 2, null);
        }

        public final ResolvedFeatureGroup b(m1 m1Var, d0 cameraInfoInternal, g1.c resolver) {
            s.i(m1Var, "<this>");
            s.i(cameraInfoInternal, "cameraInfoInternal");
            s.i(resolver, "resolver");
            y0.a("ResolvedFeatureGroup", "resolveFeatureGroup: sessionConfig = " + m1Var + ", lensFacing = " + cameraInfoInternal.h());
            if (m1Var.h().isEmpty() && m1Var.g().isEmpty()) {
                return null;
            }
            g1.b bVarA = resolver.a(m1Var);
            if (bVarA instanceof b.Supported) {
                ResolvedFeatureGroup resolvedFeatureGroupA = ((b.Supported) bVarA).getResolvedFeatureGroup();
                y0.a("ResolvedFeatureGroup", "resolvedFeatureGroup = " + resolvedFeatureGroupA);
                return resolvedFeatureGroupA;
            }
            if (bVarA instanceof b.C0429b) {
                throw new IllegalArgumentException("Feature group is not supported");
            }
            if (bVarA instanceof b.UnsupportedUseCase) {
                throw new IllegalArgumentException(((b.UnsupportedUseCase) bVarA).getUnsupportedUseCase() + " is not supported");
            }
            if (!(bVarA instanceof b.UseCaseMissing)) {
                throw new NoWhenBranchMatchedException();
            }
            StringBuilder sb2 = new StringBuilder();
            b.UseCaseMissing dVar = (b.UseCaseMissing) bVarA;
            sb2.append(dVar.getRequiredUseCases());
            sb2.append(" must be added for ");
            sb2.append(dVar.getFeatureRequiring());
            throw new IllegalArgumentException(sb2.toString());
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ResolvedFeatureGroup(Set<? extends d1.b> features) {
        s.i(features, "features");
        this.features = features;
    }

    public static final ResolvedFeatureGroup b(m1 m1Var, d0 d0Var) {
        return INSTANCE.a(m1Var, d0Var);
    }

    public final Set<d1.b> a() {
        return this.features;
    }

    public String toString() {
        return "ResolvedFeatureGroup(features=" + this.features + ')';
    }
}
