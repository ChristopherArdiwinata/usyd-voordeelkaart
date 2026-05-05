package u0;

import androidx.view.AbstractC1396f0;
import b1.t;
import i1.e0;
import java.util.Objects;

/* JADX INFO: compiled from: CameraStateMachine.java */
/* JADX INFO: loaded from: classes.dex */
class y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1.t0 f74859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.view.k0<b1.t> f74860b;

    /* JADX INFO: compiled from: CameraStateMachine.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f74861a;

        static {
            int[] iArr = new int[e0.a.values().length];
            f74861a = iArr;
            try {
                iArr[e0.a.PENDING_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f74861a[e0.a.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f74861a[e0.a.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f74861a[e0.a.CONFIGURED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f74861a[e0.a.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f74861a[e0.a.RELEASING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f74861a[e0.a.CLOSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f74861a[e0.a.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    y2(i1.t0 t0Var) {
        this.f74859a = t0Var;
        androidx.view.k0<b1.t> k0Var = new androidx.view.k0<>();
        this.f74860b = k0Var;
        k0Var.l(b1.t.a(t.b.CLOSED));
    }

    private b1.t b() {
        return this.f74859a.c() ? b1.t.a(t.b.OPENING) : b1.t.a(t.b.PENDING_OPEN);
    }

    public AbstractC1396f0<b1.t> a() {
        return this.f74860b;
    }

    public void c(e0.a aVar, t.a aVar2) {
        b1.t tVarB;
        if (aVar2 == null || aVar2.d() != 8) {
            switch (a.f74861a[aVar.ordinal()]) {
                case 1:
                    tVarB = b();
                    break;
                case 2:
                    tVarB = b1.t.b(t.b.OPENING, aVar2);
                    break;
                case 3:
                case 4:
                    tVarB = b1.t.b(t.b.OPEN, aVar2);
                    break;
                case 5:
                case 6:
                    tVarB = b1.t.b(t.b.CLOSING, aVar2);
                    break;
                case 7:
                case 8:
                    tVarB = b1.t.b(t.b.CLOSED, aVar2);
                    break;
                default:
                    throw new IllegalStateException("Unknown internal camera state: " + aVar);
            }
        } else {
            tVarB = b1.t.b(t.b.CLOSED, aVar2);
        }
        b1.y0.a("CameraStateMachine", "New public camera state " + tVarB + " from " + aVar + " and " + aVar2);
        if (Objects.equals(this.f74860b.e(), tVarB)) {
            return;
        }
        b1.y0.a("CameraStateMachine", "Publishing new public camera state " + tVarB);
        this.f74860b.l(tVarB);
    }
}
