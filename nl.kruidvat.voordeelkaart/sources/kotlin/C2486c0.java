package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l6.d;
import l6.e;
import l6.i;
import l6.u;
import t6.c;
import t6.g;

/* JADX INFO: renamed from: o6.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR(\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010!\u001a\u00020\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, d2 = {"Lo6/c0;", "Lt6/g;", "Landroidx/constraintlayout/compose/SolverState;", "Ll6/e;", "density", "<init>", "(Ll6/e;)V", "", "value", "", "e", "(Ljava/lang/Object;)I", "l", "Ll6/e;", "getDensity", "()Ll6/e;", "Ll6/c;", "m", "J", "F", "()J", "G", "(J)V", "rootIncomingConstraints", "Ll6/u;", "n", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "setLayoutDirection", "(Ll6/u;)V", "getLayoutDirection$annotations", "()V", "layoutDirection", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2486c0 extends g {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final e density;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private long rootIncomingConstraints = d.b(0, 0, 0, 0, 15, null);

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private u layoutDirection = u.Ltr;

    public C2486c0(e eVar) {
        this.density = eVar;
        v(new c() { // from class: o6.b0
            @Override // t6.c
            public final float a(float f11) {
                return C2486c0.E(this.f56690a, f11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float E(C2486c0 c2486c0, float f11) {
        return c2486c0.density.getDensity() * f11;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final long getRootIncomingConstraints() {
        return this.rootIncomingConstraints;
    }

    public final void G(long j11) {
        this.rootIncomingConstraints = j11;
    }

    @Override // t6.g
    public int e(Object value) {
        return value instanceof i ? this.density.O0(((i) value).getValue()) : super.e(value);
    }
}
