package kotlin;

import b3.b;
import b3.g;
import com.adyen.threeds2.R;
import kotlin.AbstractC3870l3;
import kotlin.C3804c0;
import kotlin.C3881n0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import v4.e4;
import v4.x3;
import y3.e0;

/* JADX INFO: renamed from: v3.h7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Shapes.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001d\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001d\u0010\b\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a\u001b\u0010\r\u001a\u00020\f*\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\" \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0018\u0010\u000b\u001a\u00020\f*\u00020\n8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lb3/a;", "Lb3/b;", "bottomSize", "j", "(Lb3/a;Lb3/b;)Lb3/a;", "endSize", "h", "startSize", "c", "Lv3/f7;", "Ly3/e0;", "value", "Lv4/e4;", "e", "(Lv3/f7;Ly3/e0;)Lv4/e4;", "Lz3/l3;", "a", "Lz3/l3;", "f", "()Lz3/l3;", "LocalShapes", "g", "(Ly3/e0;Lz3/q;I)Lv4/e4;", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3328h7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<Shapes> f78173a = C3881n0.j(new z30.a() { // from class: v3.g7
        @Override // z30.a
        public final Object invoke() {
            return C3328h7.b();
        }
    });

    /* JADX INFO: renamed from: v3.h7$a */
    /* JADX INFO: compiled from: Shapes.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78174a;

        static {
            int[] iArr = new int[e0.values().length];
            try {
                iArr[e0.CornerExtraLarge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e0.CornerExtraLargeIncreased.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e0.CornerExtraExtraLarge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e0.CornerExtraLargeTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[e0.CornerExtraSmall.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[e0.CornerExtraSmallTop.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[e0.CornerFull.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[e0.CornerLarge.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[e0.CornerLargeIncreased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[e0.CornerLargeEnd.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[e0.CornerLargeTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[e0.CornerMedium.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[e0.CornerNone.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[e0.CornerSmall.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[e0.CornerLargeStart.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f78174a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Shapes b() {
        return new Shapes(null, null, null, null, null, 31, null);
    }

    public static final b3.a c(b3.a aVar, b bVar) {
        return b3.a.d(aVar, bVar, null, null, bVar, 6, null);
    }

    public static /* synthetic */ b3.a d(b3.a aVar, b bVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bVar = C3283e7.f77781a.a();
        }
        return c(aVar, bVar);
    }

    public static final e4 e(Shapes shapes, e0 e0Var) {
        switch (a.f78174a[e0Var.ordinal()]) {
            case 1:
                return shapes.getExtraLarge();
            case 2:
                return shapes.getExtralargeIncreased();
            case 3:
                return shapes.getExtraExtraLarge();
            case 4:
                return k(shapes.getExtraLarge(), null, 1, null);
            case 5:
                return shapes.getExtraSmall();
            case 6:
                return k(shapes.getExtraSmall(), null, 1, null);
            case 7:
                return g.f();
            case 8:
                return shapes.getLarge();
            case 9:
                return shapes.getLargeIncreased();
            case 10:
                return d(shapes.getLarge(), null, 1, null);
            case 11:
                return k(shapes.getLarge(), null, 1, null);
            case 12:
                return shapes.getMedium();
            case 13:
                return x3.a();
            case 14:
                return shapes.getSmall();
            case 15:
                return i(shapes.getLarge(), null, 1, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final AbstractC3870l3<Shapes> f() {
        return f78173a;
    }

    public static final e4 g(e0 e0Var, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1629172543, i11, -1, "androidx.compose.material3.<get-value> (Shapes.kt:358)");
        }
        e4 e4VarE = e(C3294f3.f77854a.d(interfaceC3901q, 6), e0Var);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return e4VarE;
    }

    public static final b3.a h(b3.a aVar, b bVar) {
        return b3.a.d(aVar, null, bVar, bVar, null, 9, null);
    }

    public static /* synthetic */ b3.a i(b3.a aVar, b bVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bVar = C3283e7.f77781a.a();
        }
        return h(aVar, bVar);
    }

    public static final b3.a j(b3.a aVar, b bVar) {
        return b3.a.d(aVar, null, null, bVar, bVar, 3, null);
    }

    public static /* synthetic */ b3.a k(b3.a aVar, b bVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bVar = C3283e7.f77781a.a();
        }
        return j(aVar, bVar);
    }
}
